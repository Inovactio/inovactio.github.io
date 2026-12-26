# First-person limbs

Package `com.inovactio.akumalib.client.firstperson` (client only).

A partial morph draws the first-person hand through the base mod's `HumanoidMorphModel.renderFirstPersonArm`. Left alone, that path has three faults, and each one shows on screen:

- **the pose**: a morph model is one instance shared by every player in the form, and its parts keep the pose of the last third-person frame. Crouching leaves the arm 3.2 px lower and a swing leaves it turned aside, so fur or claws come out shifted from the hand;
- **the Black Leg leg**: with a morph, the base mod asks the model for the first-person limb. If the model answers `false`, vanilla draws the bare **arm**, not the leg of a Black Leg user;
- **the aura**: the base mod gives an overlay (armament Haki, Diable Jambe) to the player's own limb only when no morph replaces the hand.

These classes fix all three. Before this, the code lived twice, once in InoFruits and once in Missing Missing no Mi.

## Drawing a morph limb: `FirstPersonLimbs`

Each method puts every part back to its rest pose before drawing, and restores the third-person pose afterwards.

| Method | For |
| --- | --- |
| `render(limb, adjust, stack, vertex, ...)` | a limb the form replaces entirely (a hybrid's arm) |
| `keptArm(graft, adjust, side, stack, vertex, ...)` | a form that keeps the player's arm and puts something on it; with an aura it draws the arm itself and lays the aura over it |
| `leg(graft, playerLeg, side, stack, vertex, ...)` | the first-person limb of a Black Leg user: the player's leg (unless `playerLeg` is `false`, when the form replaces the legs), with the form's part at its rest pose |
| `graftedLeg(stack, vertex, ..., side, graftLeg)` | the same leg, for a part that sits on the player's leg and must take the leg's pose (toe claws) |

| `restingLeg(side, girth, length, stack, light)` | the same leg for a body with thicker or longer legs than a man's and no part of the form on them: in the skin the whole player is drawn in, its coating laid over it |
| `ownLeg(player, side, xRot, yRot, zRot, girth, length, kick, stack, buffers, light)` | the player's leg raised by a gesture (a kick), for `drawMore`. *Since 7.4.0*, in a body of matter (`MatterMorphRenderer`) it is that body's leg, with the whole body's coating alone, and so is a Black Leg user's leg at rest: the form has nothing to do |

A leg longer than a man's keeps its foot where his is, and goes back towards the hip. A shorter one keeps its hip at rest and its foot in a kick. `legAtRest(stack, side)` puts the stack where the base mod places a Black Leg's leg, for a gesture that brings it back.

`adjust` runs after the rest pose, for what a model changes per player (the slim-arm sleeve). `keptArm`, `leg` and `graftedLeg` return what `renderFirstPersonArm` should return; after `render`, return `true`.

```java
@Override
public boolean renderFirstPersonArm(PoseStack stack, VertexConsumer vertex, int packedLight, int overlay,
                                    float red, float green, float blue, float alpha, HumanoidArm side,
                                    boolean isLeg) {
    if (isLeg) {
        return FirstPersonLimbs.leg(this.getLeg(side), true, side, stack, vertex, packedLight, overlay,
                red, green, blue, alpha);
    }
    return FirstPersonLimbs.keptArm(this.getArm(side), null, side, stack, vertex, packedLight, overlay,
            red, green, blue, alpha);
}
```

!!! note "Two calls per hand"
    With an overlay showing, the base mod calls the model twice in the same hand render: the second call carries the overlay's buffer and colour. The library tells the two calls apart by itself, so answer both the same way.

## A part glued to the hand: `HandGraft`

Some parts must follow the arm exactly as vanilla has just drawn it: nails, scissors, a rotor. For these, the model implements `HandGraft` and draws nothing for the arm in `renderFirstPersonArm`, answering `false`. The library listens to `RenderArmEvent`, lets vanilla draw the arm, lays the base mod's coating over it (scaled like the base mod's), and then calls:

```java
public class ScissorsModel<T extends LivingEntity> extends HumanoidMorphModel<T> implements HandGraft {

    @Override
    public boolean graftOnHands(LivingEntity entity) {
        return true;                                  // false while the graft sits elsewhere
    }

    @Override
    public void renderGraftOn(LivingEntity entity, ModelPart playerArm, HumanoidArm side, PoseStack stack,
                              MultiBufferSource buffers, int packedLight, @Nullable AbilityOverlay coating) {
        // draw the part in playerArm's pose; lay `coating` over it too when it is not null
    }
}
```

`ArmCoating` answers which overlay the base mod shows on a limb: `onMainArm(entity)`, `onNailedLimb(entity)` (the main arm, or the main leg of a Black Leg user), `onFirstPersonLeg(entity)` (that leg's, else the whole body's) and `isCoated(entity, side)`. `paint` draws one on a part, with or without a texture.

## A skin on the arm: `SkinSwaps`

A race's skin colour or a hybrid's scales would stop at the first-person arm: no layer draws it. The skin given through `SkinSwaps` (see [Decoys](../entities/decoys.md)) is the one the whole player is drawn in, and the first-person arm too: vanilla draws that arm and its sleeve in it instead of the player's skin, with or without a morph's graft (under the graft, under Armament Haki). *Since 6.1.0;* `ArmSkins` is deprecated and still works, what it registers counting as a race's skin.

```java
// client setup: the skin the player is drawn in, or null for none
SkinSwaps.register(SkinSwaps.FORM, player -> MySkinTint.texture(player));
```

The texture is a whole player skin: the arm and the sleeve are read at their usual places in it. It REPLACES the skin, never goes over it: the same faces drawn twice flicker (z-fighting).

### A skin that shows its own coating: `OwnCoatings`

*Since 7.4.0, on 1.21.1 only.* The base mod lays Armament Haki over the skin, and draws the coated first-person arm itself. A skin that blackens by its own means (a hide, a metal) would stay hidden under that coat. Say so, and the coat is left out, on the body, the first-person arm and the leg:

```java
// client setup: true while the skin SkinSwaps gives is the hardened one
OwnCoatings.register((entity, ability) -> ability instanceof BusoshokuHakiHardeningAbility && MyForms.isHardened(entity));
```

Drawing only: the ability, its damage and its cost do not change. `ArmCoating` then answers "no coating" for it.

## Gestures in first person: `ArmGestures`

Vanilla draws the first-person arm at rest, whatever the body's pose: a technique's pose never shows there. `ArmGestures` draws the local player's arms posed by a table of keys while a technique plays, the gesture starting the same tick as the body's animation. One engine for every fruit.

A fruit's gestures are an enum that implements `ArmGesture`: its length, and each arm's keys `{tick, xRot, yRot, zRot, pushX, pushY, pushZ, ...}`, eased between (smoothstep). A `null` arm is not drawn. `loops()` plays it again and again, `held()` keeps it at its last key; both stop when the animation that started them ends.

```java
public enum Gesture implements ArmGesture {
    PUNCH(8, new float[][] {{0F, 0F, 0F, 0F, 0F, 0F, 0F}, {3F, -1.5F, 0.2F, 0F, 0F, 0.1F, 0F}, {8F, 0F, 0F, 0F, 0F, 0F, 0F}}, null);
    // ticks(), right(), left() return the fields
}

// each gesture with the body's animation that starts it
public static final ArmGestures<Gesture> ARMS = new ArmGestures<>(Map.of(MyAnimations.PUNCH, Gesture.PUNCH));

// client setup, once
ArmGestures.register(MyFirstPerson.ARMS);
```

The arm is vanilla's, in vanilla's empty-hand frame (`ArmGestures.emptyArm`), in the skin the whole player is drawn in (`SkinSwaps`: a race's colour stays on during a gesture). *Since 7.4.0*, in a body of matter (`MatterMorphRenderer`: stone, gold, wood) it is that body's arm, its texture and its overlay, whatever the hand holds. Left-handed players get it mirrored; mirror the body's pose too with `PoseAnimation.Pose.handed(pose)`, or it strikes with the right arm while the view shows the left. Two stages of a technique that start the same held gesture keep the arms where they are. `play`, `hold` and `stop` start and end a gesture by hand, for one that no animation starts.

What differs from fruit to fruit is a hook, overridden in an anonymous subclass:

| Hook | For |
| --- | --- |
| `gestureFor(animation)` | a condition (only in a hybrid form), a gesture picked by the animation's length, something started with it |
| `endsWithAnimation(gesture)` | every gesture cut with its pose, not only the held and looping ones |
| `time(player, gesture, t)` | a key held while something lasts (a fist kept clenched on a pouch) |
| `pose(gesture, mainHand, t)` | keys moved by code (a recoil) |
| `model`, `skin`, `armLength`, `armGirth` | another arm, another skin, a child's short arm, a form's thick arm. A body of matter needs none of them; a `skin` that answers for one itself lays its overlay in `dress` |
| `afterimages(player, gesture)` | the arms drawn again behind themselves, translucent, in a tint |
| `dress(arm)` | something laid on the arm just drawn. By default, *since 7.4.0*, what the body wears there: its Haki (the main arm in a limb's or the whole body's, the other in the whole body's alone, as both arms of a body of stone or of gold, `MatterMorphRenderer`) and the active graft. An override calls `super.dress(arm)` first, or the arm goes bare during the gesture. `ArmGestures.heldItem(arm)` draws what that hand holds, which the gesture hides otherwise (not a shield: it covers half the view) |
| `drawMore(gesture, view)` | something drawn after the arms (a raised leg, a cannon) |
