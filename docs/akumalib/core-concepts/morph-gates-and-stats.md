---
title: "Forms: stats and locks"
description: Describe a form, give it health, speed and strength, lock an ability to it, grey its slot, and make the kit stronger while the form is on.
classes: [DataMorphInfo, MorphStats, MorphGates, GreyedSlots, AkumaUseChecks, TechniqueClouds, IAmplifiableAbility, AmplifiedPresentation, AmplificationBus, MatterBodyMorphInfo, MorphEyes, LoweredForms, AnswersWhileChanging]
---

# Forms: stats and locks

A form is two things in Mine Mine no Mi: a `MorphInfo`, what it looks like, and a `MorphAbility`, the technique that puts it on.

| You want | Use |
|---|---|
| to describe the form: texture, box, eyes | [`DataMorphInfo`](#datamorphinfo) |
| to give it health, speed, strength | [`MorphStats`](#morphstats) |
| an ability for this form only | [`MorphGates`](#morphgates) |
| a grey slot while an ability cannot be used | [`GreyedSlots`](#greyedslots) |
| other abilities that get stronger in the form | [`AmplificationBus`](#amplification) |
| players carried on the back of the form | `ZoanMounts.register(test, ability)` |
| a creature that counts as wearing the form, with its own body | `FormMarks.add(test)` |

## What it looks like: `DataMorphInfo` { #datamorphinfo }

<!-- code: MyMorphs#info title="MyMorphs.java" -->

The form takes the name of its ability. Whatever you leave out stays as Mine Mine no Mi has it.

Two things to do once. Add `MyContent.REGISTRY.MORPHS.register(modEventBus)` beside your [other registers](../getting-started.md#3-attach-the-deferred-registers-to-the-event-bus), and touch `MyMorphs` from `MyContent.init()`. Then give each form its model, on the client:

<!-- code: FormClient#models -->

| Setter | What it does |
|---|---|
| `box(standing, crouching)` | the size of the body, in blocks |
| `eyes(standing, crouching)` | where its eyes are |
| `scale(times)` | the model drawn bigger. The box does not follow |
| `shadow(radius)`, `zoom(blocks)` | its shadow, and how far the camera goes back |
| `partial()` | a hybrid: drawn over the player instead of replacing them |
| `hidesArm(side)`, `hidesArms()`, `hidesLeg(side)`, `hidesLegs()` | the player's limbs that the hybrid replaces |
| `noMount()` | cannot sit on a horse or in a boat |

*1.21.1 only:*

| Setter | What it does |
|---|---|
| `keepsBody()` | a hybrid that only adds wings, ears or a tail: it keeps the long legs or the neck of its user's race |
| `covers(spots…)` | the places this hybrid takes, a back or a head: what a race wears there is not drawn under it |
| `raisesTail(degrees)` | with `keepsBody()`, the race's tail passes over the form's back. *Since 7.4.0* |
| [`cameraRise(blocks)`](#camera) | the camera above a wide back |
| `keepsLegLength()` | with `keepsBody()` and `hidesLegs()`, a race's long legs count: the model makes its own `LongBodies.legLength(entity)` pixels long. *Since 7.5.0* |
| [`lowersUnderRoofs()`](#lowersunderroofs) | a tall form that bends under a low roof. *Since 7.5.0* |

A form with rules of its own, a rider's seat for example, extends `DataMorphInfo` and gives the same data in its constructor.

!!! warning "A box that changes with its user"
    Override `getSize(LivingEntity, Pose)`. Changed in an event only, the game keeps the old box when it asks whether the body fits, and the player crawls against every wall.

## Its strength: `MorphStats` { #morphstats }

<!-- code: BeastPointAbility#main title="BeastPointAbility.java" -->

`health(0.5)` is half of the whole health more, `movementSpeed(0.5)` half of the base speed more. Everything else is a plain number to add. A second argument changes the operation, as for `health` here.

There are also `armorToughness`, `attackSpeed`, `blockReach`, `entityReach`, `stepHeight`, `knockbackResistance`, `toughness`, `regenRate`, `swimSpeed`, `miningSpeed`, `friction`, `gravity`, and `custom(...)` for any attribute.

**More health, twice:** `healthPercent(0.5)` adds half of the whole on top of `health`.

**Only some of the time:**

<!-- code: DiggerPointAbility#while -->

!!! warning "Ask that the form is on"
    The condition is read at every tick, form or not. Without `isContinuous()`, a player digging as a man gets the bonus too.

!!! warning "One number for each attribute"
    Two calls on the same attribute do not add up: the last one stays.

## Only in this form: `MorphGates` { #morphgates }

<!-- code: MyGates#main title="MyGates.java" -->

<!-- code: BiteAbility#gate title="in the ability" -->

The slot is grey while the form is off: nothing to write. *Since 7.5.0, on 1.21.1*, every slot is grey too while the user [changes form](../size/forms.md#transformations). A gate can be joined to another check with `and`, `or` and `not`.

!!! warning "Both lines"
    Without the second one, a player who leaves the form keeps the hold or the bonus of a body they no longer have.

## A grey slot for another reason: `GreyedSlots` { #greyedslots }

A technique that needs the rain, or a storm cloud within 24 blocks:

<!-- code: StormBoltAbility#grey -->

- The check runs on the player's own game, at every frame: read only what it knows, such as a form, an effect, a synced ability.
- A gate joined with `and` or `or` is a new check: give it to `GreyedSlots.unless` too.
- `silentlyUnless` greys the slot **and** refuses the press, without a message. Do not add the check a second time.

    <!-- code: StormBoltAbility#silent -->

**Feet on the ground:** `AkumaUseChecks.ON_GROUND` is a check ready to use, with its message. *1.21.1 only.*

**Storm clouds:** `TechniqueClouds` counts the clouds of Mine Mine no Mi. List yours in the entity type tag `akumalib:technique_clouds`, with `"required": false`.

## Stronger in the form { #amplification }

While the form is on, *Throw* becomes *Great Throw*: another name, another icon, more damage.

<!-- code: ThrowAbility#main title="ThrowAbility.java" -->

Give it its own `INSTANCE`: the name comes back from there. The form tells the others:

<!-- code: GreatFormAbility#push title="in the form's ability" -->

Read the numbers when the blow lands, not at the press: the form may be gone in between. An ability of the list that is not on the player's bar is left alone.

## A body of stone or gold { #matterbodymorphinfo }

The user's own body, bigger, in another skin:

<!-- code: StoneGiantForm#matter -->

`2.5F` is its size: the box, the eyes, the shadow and the camera follow. In `MORPH_RENDERERS`, give it a `MatterMorphRenderer(context, morph, model, slim, overlay)`: the first-person arm is then in the same skin. To make the skin: [Bodies: pieces and matter](../utilities/body-pieces.md#bare-skin).

Keep the skin as a lambda, `entity -> …`. With `MySkins::of`, a dedicated server loads a class it does not have, and stops.

## A camera above a wide back { #camera }

*Since 7.4.0, on 1.21.1 only.* From behind, a beast's back hides what it aims at. `cameraRise(d)` puts the camera `d` blocks above the eyes, and turns it down to what they look at, so the middle of the screen stays right. It comes down under a ceiling and never enters a wall. It goes up by 0.8 times its distance behind the body at most: for more, `zoom` further.

Mine Mine no Mi's own `getCameraHeight` does nothing.

## A tall form under a low roof { #lowersunderroofs }

*Since 7.5.0, on 1.21.1 only.* By default a form is refused where its standing box does not fit. With `lowersUnderRoofs()`, it is taken bent, in the crouching box you gave to `box(...)`, and stands up as soon as there is room.

- Held down by the roof alone, a player walks at their own pace. To go in from outside, they sneak.
- On uneven ground or beside a wall, the body is moved a little. It never goes through a block.
- NPCs follow the same rule.
- It needs `fixMorphPoseSize`, [on by default](../reference/settings.md#server-basemodfixes).
- `LoweredForms.find(body, form)` asks the same question from your code: `null` when there is no room.

## See also

- [Forms that grow](../size/forms.md): a form bigger than a man
- [Awakenings](awakenings.md): the same form, awakened
- [Poses on forms](../animations/morphs.md)
