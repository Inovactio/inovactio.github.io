# A blow going through a Logia

!!! note "AkumaLib 7.4.0, on 1.21.1 only"
    New in AkumaLib 7.4.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

When a blow goes through a Logia's body, the body opens where it passes, shows its element, and closes. What goes through, what hurts, Haki and seastone are the base mod's rules, untouched. One thing follows from it: an arrow let through goes on its way (below).

| Blow | What is seen |
|---|---|
| a fist, an arrow, a shot | a hole, through and through, half a second |
| a blade (a sword, a polearm or an axe in hand, a technique that slashes) | a cut, tilted, with a lip on each side |
| a technique worth a quarter of the body's whole life (5 of 20, 63 of 250, 625 of 2500) | the whole body turns to matter, is carried off with the blow, and comes back; its feet stay. Once a second at most, a wide hole otherwise |
| no direction (a fall, a cactus, a fire it stands in) | no opening: the fruit's own particles, as before |

Four openings on a body at most; one more takes the oldest one's place. Many Logias struck at once lose the chips, then the edges; the holes stay. In first person, a few tongues beside the hotbar, on the side the blow came from. Armour, cape and skin layers open with the body; what a hand holds never does.

The server option `logiaDodge` (section `[logiaDodge]` of `serverconfig/akumalib-server.toml`, on by default) set to `false` turns it all off: the particles alone, and arrows that bounce off, as before.

## An arrow goes on its way

The game throws an arrow back when its hit did nothing. One that a Logia lets through goes on instead, and may strike who stands behind (`LogiaPasses`). So do all that bounce the same way: the trident, the base mod's spear and chakram, any `AbstractArrow`.

- It strikes the same Logia once, and keeps its speed, its owner and its Haki. Several Logias in a line, or a wall right behind one, are met in the same tick.
- Only if the body really dodged. Haki, seastone or a shield: as before.
- One that strikes only once (a trident) may strike again after a Logia; with Loyalty it comes back as usual.
- The shots of the fruits, which stop or burst where they strike, are no arrows: nothing changes.
- A piercing arrow counts the Logia among those it pierces, as before.

A body that swallows says so: `LogiaBodyAbility.arrowsGoOn(entity)` returns false, and the arrow bounces off as in the base game.

## A Logia of yours

Extend `LogiaBodyAbility` instead of `LogiaInvulnerabilityAbility`, with one more argument: the id of its matter. The effect given to the constructor is still played for what has no direction.

```java
public class FireBodyAbility extends LogiaBodyAbility {
    public static final ResourceLocation MATTER = ResourceLocation.fromNamespaceAndPath("mymod", "fire");

    public FireBodyAbility(AbilityCore<FireBodyAbility> core) {
        super(core, IMMUNITY, MyParticles.FIRE_LOGIA, MATTER);
    }
}
```

`matter(entity)` can be overridden: another one for an awakened body.

In the client setup, what that matter is:

```java
DodgeMatters.register(FireBodyAbility.MATTER, DodgeMatter.of(DodgeMatter.Family.BURNS, 0x781A0C, 0xCE2C0E, 0xF26412, 0xFF9C1E, 0xFFD446, 0xFFF4B2)
        .shining()                                              // lit by itself
        .withChip((motion, size, random) -> anEmber(motion)));  // five particles that fly off with the blow
```

The family says how it opens, moves and closes:

| Family | What is seen | For |
|---|---|---|
| `BURNS` | tongues that climb | fire, lightning, light, magma |
| `FLOWS` | scrolls carried off with the blow | smoke, gas, snow, soot |
| `GRAINS` | lumps that run down | sand |
| `CRYSTALS`, `SPLINTERS` | breaks at once, shards fall, grows back in three steps; a crossed body is cut in stiff slices. The fifth of six colours of `SPLINTERS` is its leaves | ice, wood |
| `DRIPS` | thick drops and threads | syrup, mochi, a liquid |
| `SWALLOWS` | a pit, no way out on the other side | mud |
| `SHEETS` | sheets that flutter down | paper |

- **Colours**: from the outline, the darkest, to the brightest; two or more. The family's drawings are in greys and painted with them.
- **An edge of your own**: `withEdge((frame, opening, detail) -> ...)`, called each frame for each opening instead of the family's. `Opening` gives, in the world, where the blow comes in and goes out, its way, the surface it meets (`inFace`, `outFace`), the lips of a cut, the radius, how open it is and its age. The library still opens the body and draws its inside.

A Logia that stays on `LogiaInvulnerabilityAbility` keeps its particles, unless its mod says what it is made of, in its constructor: `LogiaDodge.declare(MyLogiaAbility.class, id)`, with the same `DodgeMatters.register` on the client. Its particles are then still played as well.

## A whole form with several layers

A whole form opens too, whoever draws it. A model that draws a second layer from its own `renderToBuffer` (a bark, a foliage) asks `ClientPieces.layer(RenderType, body)` for its buffer, not `Minecraft.renderBuffers()`: the layer is then opened with the body. `body` is true for what is flesh of that body and turns to matter with it, false for a second skin laid on it.

## The base mod's own

Mera, Goro, Pika, Magu, Moku, Gasu, Yuki, Suna and Hie are declared by the library (`BaseLogiaDodges`), in the colours of the particles they already had. No mixin: `LogiaDodgeProbes` puts two listeners round the body's own rule with the base mod's public `DamageTakenComponent.addOnAttackEvent`, one just before it, one just after. Damage before and none after: that body let the blow through. Both give back the damage they are given.

- Put once on each body, at its first blow; they leave with it (another fruit, a reload).
- With the option off none is put, and those already there say nothing: the base mod has no way to take one off.
- If a base mod update changes that method, one line in the log says so and no dodge is seen; nothing else changes.
