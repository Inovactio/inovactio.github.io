---
title: Decoys and squads
description: Leave a copy of the player that monsters attack, draw a body in the skin of a player, and lead a squad of summons that comes back when it breaks.
classes: [DecoyEntity, PlayerBodyEntity, PlayerCopy, PlayerCopyRenderer, PlayerSkins, SquadAbility]
---

# Decoys and squads

![Three soldiers of biscuit rise in front of their user](../../mods/missing-missing-no-mi/animations/bisu-hei-810.webp){ .akl-film }

*Biscuit Hei, from Missing Missing no Mi: a `SquadAbility`.*

| You want | Use |
|---|---|
| a copy of the player that monsters take for them | [`DecoyEntity`](#a-copy) |
| a body of yours that wears a player's skin | [`PlayerBodyEntity`, `PlayerCopy`](#a-body-that-is-not-a-decoy) |
| summons that fight while the ability is on | [`SquadAbility`](#squads) |

## A copy: DecoyEntity { #a-copy }

<!-- code: SporeCopy#main title="SporeCopy.java" -->

<!-- code: DecoyExamples#leave title="in the ability, on the server" -->

What it does by itself:

- it stands still, under the name of its maker, and drops nothing;
- twice a second, the monsters within 16 blocks that see it and are enemies of its maker turn on it. `callRange()` changes the distance, `fools(mob)` spares a kind of monster;
- its maker cannot hurt it;
- `fade` is called when its time is over or its maker is gone, `struckDown` when it is destroyed. **Remove it yourself** in both.

A copy that moulds, melts or is still being drawn: override `keeps(level)`. While it answers false, the copy does not age and calls nobody. `onDecoyTick()` runs every tick on both sides.

### Draw it { #drawing-it }

<!-- code: SporeCopyRenderer#main title="SporeCopyRenderer.java, on the client" -->

`overlay(copy, slim)` returns a second texture to lay over the skin: mould, cracks. The other colours of a skin are in [Bodies: pieces and matter](../utilities/body-pieces.md#bare-skin).

### A body that is not a decoy { #a-body-that-is-not-a-decoy }

A body left behind, a double that stays when the player leaves. *Since 7.5.0, on 1.21.1*, extend `PlayerBodyEntity`: it knows whose body it is, wears their look and armour, does not walk, is not pushed and drops nothing. How long it lives, and what a blow does to it, are yours.

```java
public class LeftBody extends PlayerBodyEntity {

    public LeftBody(EntityType<? extends LeftBody> type, Level level) {
        super(type, level);
    }

    public void standFor(Player player) {
        this.copy(player, player.position(), player.getYRot(), player.getXRot());
    }

    /** The name it is saved under. Without it, a loaded body has no owner. */
    @Override
    protected String savedAs() {
        return "MyLeft";
    }
}
```

Its attributes start from `PlayerBodyEntity.createBodyAttributes(health)`.

On 1.20.1, or for a body with a parent of its own, any `Mob` may be drawn this way. It implements `PlayerCopy`, whose two methods tell the player's id and profile. Keep both in its synced data and in its save: `PlayerCopy.write(player.getGameProfile())` makes a tag, `PlayerCopy.read(tag)` reads it.

The skin is found even when the player is far away or out of the game, on a server that checks accounts.

## A squad: SquadAbility { #squads }

The soldiers rise with the ability, fight, and come apart when it ends. Yours are tamed animals: a class that extends `TamableAnimal`.

<!-- code: ClaySquadAbility#main title="ClaySquadAbility.java" -->

<!-- code: ClaySoldier#lost title="ClaySoldier.java" -->

- When the ability ends, the soldiers near the user go. One that is far, or read from a save, must go by itself: that is the second half of the example.
- If an NPC can use the ability, override `getOwner()` in the soldier: the game only finds a player.
- A broken soldier comes back after its time, each on its own clock, as long as the ability is on.
- The squad is counted every second: one that is lost comes back too.
- A `TamableAnimal` summoned by an ability should also implement `SummonedAlly`: on a server without animals, it is removed otherwise. See [Places and seats](../utilities/bodies-and-places.md#summonedallies).

| Override | For |
|---|---|
| `onRaised(level, soldier, foot)` | its dust and its sound as it rises |
| `counts(soldier)` | false for one that is breaking up |
| `weight(soldier)` | 3 for a giant made of three |

### More soldiers for some users { #a-squad-that-grows-with-its-user }

<!-- code: GrowingSquad#main title="1.21.1 only" -->

`returnTicks(owner)` does the same for the time of return. A squad that is already there follows within seconds.

## See also

- [Register an entity](index.md)
- [Skins and tints](../animations/first-person-limbs.md#a-skin-on-the-arm-skinswaps)
- [Friends and enemies](../utilities/sides.md)
