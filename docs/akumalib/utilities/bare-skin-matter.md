# A matter on the bare skin

!!! note "AkumaLib 7.2.0, on 1.21.1 only"
    New in AkumaLib 7.2.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

A player's own skin with a matter of the addon's own laid **on the bare skin only**: bark, stone, scales, any pattern.
Clothes, hair, eyes and mouth keep their pixels. The skin is found the way a race's skin colour finds it
(`SkinTones`, the `skinOnly` rule of `RecolouredSkins.tinted`): from the face and the hands, whatever the
complexion. No new detector.

```java
// client setup: drawn while the form lasts, the whole body and the first-person arm (SkinSwaps)
SkinSwaps.register(SkinSwaps.FORM, player -> MyForms.inBarkForm(player)
        ? RecolouredSkins.onBareSkin(player, "mymod/bark", (x, y, light) -> bark(x, y, light))
        : null);

// the matter: the colour each bare-skin pixel takes, 0xRRGGBB
static int bark(int x, int y, float light) {
    int base = ((x * 31 + y * 17) & 3) == 0 ? 0x5A3E22 : 0x7A5634; // a fixed pattern, chosen by position
    float shade = Math.min(1.2F, 0.6F + 0.4F * light);           // the skin's own shading kept
    return RecolouredSkins.rgb((base >> 16 & 0xFF) * shade, (base >> 8 & 0xFF) * shade, (base & 0xFF) * shade);
}
```

| | |
|---|---|
| `x`, `y` | the pixel on the 64 px skin layout; the pixels of a finer skin (128, 256 px) share their 64 px texel, so a pattern looks the same on every skin |
| `light` | the pixel's own light against the skin's tone: 1 on the tone, less in its shadows, up to 4 |
| returns | the pixel's new colour, `0xRRGGBB`; **-1** leaves the pixel as it is |

A pixel half skin (an edge, a blush) takes half the matter.

## A matter that spreads

The copy is made once per skin and per **name**, kept, and released at logout and on a resource reload. A matter that
changes over time, such as one spreading over the skin in a second, takes one name per step. Quantise the step, and
return -1 for the pixels it has not reached yet:

```java
int step = Math.round(progress * 8);   // 0 to 8: nine copies at most per skin
if (step == 0) return null;            // its own skin
return RecolouredSkins.onBareSkin(player, "mymod/bark/" + step,
        (x, y, light) -> hash(x, y) * 8 < step ? bark(x, y, light) : -1);
```

Keep `hash(x, y)` a fixed function of the position, never a random draw: every client builds the same copy.

## Skins with no skin to find

A mask, a helmet, gloves: when fewer than 24 texels of the 64 px layout are bare skin, the matter goes on the places
every skin has a face and hands instead (the lower face and jaw, the bottom of each arm). The rest of the skin is left
alone.

## A whole skin painted over

When the matter is not only for bare skin (a hybrid's fur over the arms, the face and the clothes), paint the whole
skin yourself:

```java
ResourceLocation fur = RecolouredSkins.painted(player, "mymod/fur", (pixels, width) -> furOver(pixels, width));
```

`pixels` are the skin's texels (0xAARRGGBB, row after row, `width` square); return as many. The copy is made on first
ask and kept per name and skin, drawn through `SkinSwaps` like the matter, the first-person arm with it. Render thread;
null while the skin cannot be read yet, and for one that is not square. `onBareSkin` is this with the matter as painter.

## What it does not do

- **Draw over the model.** The copy replaces the player's skin through `SkinSwaps`. A layer drawing the same faces a
  second time flickers.
- **Scale the body.** A taller or thinner body is the addon's render code.
- **Pick the hair only.** Not offered yet.

The pure sum is `SkinTones.onBareSkin(int[] skin, int width, SkinMatter matter)`: plain pixels, no graphics card, so a
game test can check a matter on a server (`SkinToneGameTests`).
