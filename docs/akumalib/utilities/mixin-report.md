---
title: Mixins and new versions of the base mod
description: Write mixins that a new Mine Mine no Mi does not turn into a crash, and be told in the log when one no longer applies. MixinReport and Protection.
classes: [MixinReport, Protection]
---

# Mixins and new versions of the base mod

A mixin aims at a precise spot in Mine Mine no Mi. When a new version moves it, a required injection stops the game, and an optional one disappears without a word. AkumaLib gives you a third way: the game starts, and the log says what is missing.

## Optional, and never silent { #optional-injections-and-the-report }

In your mixin's config file:

```json title="src/main/resources/mymod.mixins.json"
"plugin": "com.inovactio.akumalib.api.mixins.MixinReport"
```

Then `require = 0` on the injections the game can live without:

<!-- code: OneMoreFruit#main title="in your mixin" -->

On 1.20.1, a mixin on a class of Mine Mine no Mi says `remap = false`, as here.

When the game has loaded, the log has:

- a warning for each injection that did not apply;
- an **error** for one marked `@Protection`, with your words: what is open without it;
- `all N optional mixin injections applied` when nothing is missing.

Keep the others required: a crash at the start is better than a mod that does half of its work.

## Aim at what does not move { #stable-targets-first }

- A method with a name, rather than a lambda: `lambda$handle$5` changes its number with the code around it.
- When only a lambda will do, write its whole descriptor, and make the injection optional.
- `@WrapOperation` and `@ModifyReturnValue` rather than `@Redirect`: several mods can use them on the same call. Forge 1.20.1 does not have them: AkumaLib brings MixinExtras.

## A clash with another mod { #other-mods-on-the-same-calls }

The crash report or the log names the mixin, and that is what to send us. It has no switch: take one of the two mods out meanwhile. On AkumaLib's side, these meet other mods most often:

| Mixin | With | Without it |
|---|---|---|
| `SoundEngineHearingMixin` | sound mods | a giant hears from the camera |
| `ProjectileDrawSizeMixin` | render mods | on 1.20.1, what a giant throws is drawn at a man's size. On 1.21.1, the game stops |
| `DeferredRegisterMixin` | mods that change the loader's registers | two mods that register at once can lose an entry |
| <span id="a-mod-that-replaces-a-whole-method"></span>`CEquipAbilityPacketMixin` | Mine Mine Extra Slots, which it steps aside for | a passive can be put in a slot of the bar |

## See also

- [Mods that may clash](../development.md#known-mixin-incompatibilities)
- [Fixes to the base mod](base-mod-fixes.md)
