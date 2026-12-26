---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - "awakening"
  - "awakened"
---

# Gocha Gocha no Mi

![](../fruit-icons/gocha-gocha-no-mi.png){ .mod-icon }

| | |
|---|---|
| **Type** | Paramecia |
| **Theme** | Merging |
| **Box** | ![Wooden box](../../../assets/mineminenomi/wooden_box.png "Wooden box: texture from Mine Mine no Mi"){ .box-icon } Wooden |
| **Chance per opening** | wooden **1.37%** ([how it works](index.md#box-odds)) |
| **Abilities** | 3: 3 active, 0 passive |
| **Effects applied** | ![](../effect-icons/merged.png){ .effect-mini }[Merged](../effects.md#effect-merged) |

Found in the base mod's **wooden Devil Fruit box**. Eat it and its abilities appear in the ability menu, grouped under the fruit.

!!! note "About the values"
    The values are those of the ability's tooltip in game, with the base mod's default settings. Damage is shown on the base mod's scale, as in the ability screen.
    **Awakened** shows the fruit once awakened (the base mod's "Enable Awakenings" server option, off by default): its awakening techniques, and in gold the values the awakening changes. A damage written `18 (+9)` deals 18, plus 9 for the awakened fruit.

## Gattai { #gocha-gattai }

![](../abilities/gocha-gattai.png){ .ability-icon } *Active*

Applies ![](../effect-icons/merged.png){ .effect-mini }[Merged](../effects.md#effect-merged)

The user merges with their own creatures nearby and stays open for a moment. A player who right clicks the user merges too if they are an ally or if neither of them has a faction. Up to 4 members, each one makes the giant bigger and stronger and adds their health to it

A merged player sees from the giant and uses their own abilities from it, they get down to leave. Using it again ends the merge and everyone comes out with the same share of health as the giant

When the giant falls nobody dies, everyone comes out with one heart

| Stat | Value |
|---|---|
| Cooldown | 30–120 s |
| Members | 4 |
| Damage per Member | +3 |
| Armor per Member | +2 |

**Stats while active**

| Stat | Value |
|---|---|
| Knockback Resistance | +0.5 |
| Step Height | +1 |
| Entity Reach | +1.5 |
| Block Reach | +1.5 |
| Fall Resistance | +6 |

- The user's creatures within 6 blocks merge at once, the nearest first. With nobody merged the user stays open for 10 seconds, then it ends.
- The bonuses above only count while somebody is merged.
- With one member the giant is 1.5 times the size of a normal player, with two 1.9 times, with three 2.3 times, with four 2.7 times. It needs the room to grow.
- When a member leaves, the giant keeps the same share of its health, and the member comes out with that share too.
- The cooldown is 30 seconds, 120 seconds if the giant falls. The user and the merged players then can't move for 2 seconds.
- An NPC merges with its own creatures and with its crew near it, 3 at most.

## Great Weapon { #gocha-great-weapon }

![](../abilities/gocha-great-weapon.png){ .ability-icon } *Active*

The giant takes the strongest weapon held in it with both hands and sweeps everything in front, with no weapon it uses its fists. The weapon gets longer with each weapon merged. Each weapon held by a member and the blow of each merged creature adds to the damage. Only the merged giant can use it

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Physical |
| Haki | Imbuing |
| Cooldown | 8 s |
| Damage | 10 |
| Range | 5 blocks (area) |
| Most Damage from Merged Weapons | 30 |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Physical |
| Haki | Imbuing |
| Cooldown | 8 s |
| Damage | <span class="awk-v">10 (+5)</span> |
| Range | 5 blocks (area) |
| Most Damage from Merged Weapons | <span class="awk-v">30 (+15)</span> |

</div>

- The blow falls half a second after the user presses. If the giant comes apart before that, nothing is hit and there is no cooldown.
- Nobody loses their weapon: the one the giant holds is only a look. It counts up to four weapons for its length.
- The giant's own width is added to the range. The range and the damage grow with the giant's size.

## Bunri { #gocha-bunri }

![](../abilities/gocha-bunri.png){ .ability-icon } *Active*

The giant pulls out the last creature merged and throws it in front. The creature hurts what it hits then fights it. The giant loses what this member gave, and throwing the last member ends the merge. Players are never thrown.

<div class="awk-n" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt, Indirect |
| Haki | Hardening |
| Cooldown | 10 s |
| Damage | 8 |
| Range | 12 blocks (line) |

</div>

<div class="awk-a" markdown>

| Stat | Value |
|---|---|
| Damage type | Blunt, Indirect |
| Haki | Hardening |
| Cooldown | 10 s |
| Damage | <span class="awk-v">8 (+4)</span> |
| Range | 12 blocks (line) |

</div>

- The creature leaves the giant's hand half a second after the user presses. It flies straight, hurts the first enemy it meets, throws them back and falls beside them.
- Neither the flight nor the fall hurts the creature. It comes out with the same share of health as the giant, and the giant keeps its own share.
- Only the merged giant can use it, with at least one creature merged.
- The damage and the range grow with the giant's size, counted before the creature leaves it.
- An NPC throws at an enemy 6 to 16 blocks away.
