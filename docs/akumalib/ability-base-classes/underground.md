# Under the ground

!!! note "AkumaLib 7.3.0, on 1.21.1 only"
    New in AkumaLib 7.3.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

*Since 7.3.0 (#1361).* One module for every technique that travels under the ground: the user dives in, moves through it, then bursts out. `BurrowAbility` is a [`BlockPassageAbility`](movement.md#blockpassageability) that passes the **ground** only, in one of two ways:

- `Mode.PASS`, through the ground and nothing broken. From the ground he stands on he sinks until all of him is under its surface, and stays there. All under, he is **hidden** (invisible to everybody; no client draws anything of him, armour, held item and name tag included: `BurrowAbility.buried`), **takes no blow** (only what pierces any protection lands, the void or `/kill`, and it ends the dive), clods stir at the surface over him, and his camera sits just over the surface, so he sees what he will strike. A hit that lands before he is all under ends it. When it ends he **bursts out**: clods, the block's break sound, a small hop, then `onBurst`.
- `Mode.DIG`, a real tunnel. A straight run where he looked at the start, any way, down too. The ground in his way and round him is broken and drops as if mined. He is seen and hit as anybody.

<figure markdown>
![A burrow in game, frame by frame](../../assets/akumalib/underground/burrow-pass-and-dig.png){ loading="lazy" }
<figcaption>In game, top to bottom: a <code>PASS</code> burrow sinks, goes all under (only clods show), bursts out under a stand; first person under the ground, the camera at the surface; stopped by stone, out on top; a SIZE 2 body stays seen in two blocks of dirt and is hidden in deep dirt; an NPC (a husk with a helmet, a sword and a name) under, then bursting out under the player; a <code>DIG</code> tunnel down and ahead, and the dirt it dropped.</figcaption>
</figure>

```java
public class MoleDiveAbility extends BurrowAbility {

    public MoleDiveAbility(AbilityCore<MoleDiveAbility> core) {
        super(core, Mode.PASS);
        this.addUseEvent(this::onUse);
    }

    private void onUse(LivingEntity entity, IAbility ability) {
        if (this.isPassing()) {
            this.endBurrow(entity);              // a second press: up where he is
        } else if (!this.startBurrow(entity, 200.0F)) {
            // not on his ground: tell him, no cooldown
        }
    }

    @Override protected double pace(LivingEntity user) { return 0.25D; }
    @Override protected int perception(LivingEntity user) { return 8; }

    @Override
    protected void onBurst(ServerLevel level, LivingEntity user, @Nullable LivingEntity under) {
        // the strike and the knock-up, through the usual size-aware paths (DealDamageComponent, AkumaMotion)
    }

    @Override
    protected void onBurrowEnd(LivingEntity user) {
        this.cooldownComponent.startCooldown(user, 120.0F);
    }
}
```

## What the subclass gives

| Hook | Default | What it is |
| --- | --- | --- |
| `pace(user)` | (required) | Blocks a tick, a man's. Grown with his movement factor. A sprint is about 0.22. |
| `ground()` | `akumalib:underground/soft` | The ground it always passes or digs: dirt, sand, gravel, clay and their kin. |
| `hardGround(user)`, `hardGroundTag()` | false, `akumalib:underground/hard` | A second tag while a condition holds: Armament on, the awakening. Asked on both sides, every tick: read only what both know. |
| `perception(user)` | 0 | `PASS`: how far over a player under, in blocks, creatures are outlined for him alone ([`EntityHighlights`](../utilities/blocks.md#entityhighlights)). |
| `tunnel(user)` | 1 | `DIG`: blocks across the tunnel, a man's. Grown with his reach, never less than his box. |
| `tool(user)` | a netherite pickaxe | `DIG`: what the blocks are broken with, for their drops. |
| `endsAgainstWall()` | true | Whether it ends against what it may not pass, or only stops there. |
| `npcSurfacesUnderTarget()` | true | `PASS`: an NPC comes up by itself under its target once it is there. |
| `onBurrowTick(level, user)` | nothing | Every tick, server side: a hit along a dig, a sound. |
| `onBurst(level, user, under)` | nothing | `PASS`: he has just come out, after going all under. `under` is the body he came up under, or null. |
| `onBurrowEnd(user)` | (required) | The burrow is over, on both sides, the body out: the cooldown. |

`startBurrow(user, ticks)` starts it, server side, and returns whether it started: a `PASS` needs its user on the ground, on his ground. `endBurrow(user)` ends it where he is.

## What the ground is

`BurrowAbility.isGround(state, ground, hard)`:

- never a liquid or a waterlogged block, a block with a block entity, a block of `akumalib:underground/never` (bedrock, obsidian, reinforced deepslate, the end portal frame, barriers), nor one of the base mod's restricted blocks;
- otherwise a block of the ability's ground tag, or of its hard tag while `hardGround` holds.

Air and what has no collision (grass, flowers) are no wall. A datapack adds blocks to the three tags.

## How it ends

It ends:

- when its time runs out (the time is the ability's: no cap here);
- when the subclass ends it (`endBurrow`, `surfaceUnder`);
- against what he may not pass, when `endsAgainstWall()`: a block that is no ground, a liquid in the way or over it, a protected area that forbids the ability, the edge of the world or of what is loaded;
- `PASS`: when he falls out of the ground (a cave, a cliff) for half a second;
- on a hit that lands (above);
- on his death, his logout, a change of world (`events/BurrowEvents`).

He is then put where he fits: the first room above him, never in a liquid nor in a protected area (from the last place he was let be instead, then the nearest room round it). A body found somewhere it may not be is first set back to the last place it was let be. A dead body stays where it fell.

A body left marked under the ground with no burrow running (a save mid-dive, a crash, a creature whose chunk unloaded) is put out at its next tick. The mark (`AkumaAttachments.BURROWED`) is saved with the body for that.

## Size

All of it follows the body's box:

- a bigger body needs ground as deep as it is tall to go under: in a thin layer it stays seen;
- it digs a tunnel as wide and as tall as it is;
- its pace grows with its movement factor (`SizeMoves.velocity`). **Do not** list the ability in `akumalib:size_moves` as well: it would grow twice.

## Players and NPCs

The body is moved where it is simulated, as any `BlockPassageAbility`: a player by his own walking keys on his own client, an NPC by the server, toward its target. In `PASS` an NPC that went under comes up under its target by itself. What others see goes through the game's own synced state (the invisible flag, the continuity), and every rule that matters is checked on the server: protection, griefing, the box.

While a `PASS` burrow runs, a player breaks, places and strikes nothing by hand.

!!! note "What a client does not draw"
    A client draws nothing of an **invisible** body whose feet are in a solid block and whose head is under the top of the ground over it (`BurrowAbility.buried`), burrow or not: the game would draw its held item and armour, which stick out of the ground. It reads the blocks alone, so it also holds for an NPC whose burrow that client never heard of. A body of no height standing on the ground (an invisible marker) is still drawn.

## Digging and the rules on blocks

`BurrowAbility.dig(user, pos, tool)` breaks one block for a user, and is open to any technique:

- it goes through the base mod's own placer (`NuWorld.setBlockState`), so the griefing rule, protected areas, the restricted blocks, other mods' claims (`ClaimEvents`, when on) and an NPC's ban on breaking (`npcAbilityGriefing`) all have their word;
- the block drops what `tool` would get from it, on the ground, never into an inventory;
- no drop for a block a protected area will put back, nor for a [temporary block](../utilities/blocks.md#temporaryblocks): both would be had twice.

!!! note "Passing through a claim"
    A `PASS` burrow breaks nothing, so other mods' claims (`ClaimEvents`) are not asked. Protected areas are: a body never goes, nor comes up, where an area forbids the ability (`AkumaProtection.canUseAbilityAt`).

## From the fruit's other techniques

| Call | What it does |
| --- | --- |
| `BurrowAbility.running(entity)` | The burrow running on that body, on its side, or null. |
| `BurrowAbility.isUnder(entity)` | In a `PASS` burrow and all under. Server side. |
| `aimedFromBelow(user, reach, accepts)` | The body his look meets from the surface over him, blocks not counted: a strike from under the ground. `AkumaTargeting.firstInSight` would meet the first block at once. |
| `surfaceUnder(user, body)` | Ends it now and brings him up under `body`, which `onBurst` then gets: the classic attack from under the feet. How far it may be is the caller's to check. |
| `carryOver(user, held)` | Drags a held body along the surface over him, a tick (`Holds.carry`, [ability helpers](../utilities/ability-helpers.md)): a grab from under the ground. |
| `surfaceTop(level, body)`, `surfacePoint(body)` | The top of the ground over a body, the point right over it. |

A pit that opens under somebody and closes again is a [`TemporaryBlocks`](../utilities/blocks.md#taking-blocks-out-for-a-while) group's `cut`: no need for a burrow.
