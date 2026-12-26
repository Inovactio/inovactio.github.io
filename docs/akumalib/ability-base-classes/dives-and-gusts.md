# Dives and gusts

*Since 4.3.0.* The gestures of a flying or leaping body, each written once.

## `DiveStrikeAbility`

A dive that ends in one blow: a bird of prey on its quarry, a beast that leaps on a body.

At the press the server takes the enemy in sight within `diveReach()` - or, with none, the point aimed at - and the user flies at it, `diveSpeed()` blocks a tick for at most `diveTicks()`. The first body `mayStrike` lets it take, within `strikeReach()` of him, is hit `diveDamage()` real HP; then he pulls out of the dive and it is over. It also ends on the ground, or at the point: on a block he comes to rest there (a step is never longer than what is left of the way), in the open air he keeps the heading he left with, then flies on with the dive's momentum. He never turns back. The cooldown starts when it ends, and the fall it leaves is forgotten.

```java
public class SwoopAbility extends DiveStrikeAbility {

    public SwoopAbility(AbilityCore<SwoopAbility> core) {
        super(core);
        this.addCanUseCheck((entity, ability) -> entity.onGround() ? Result.fail(NEEDS_AIR) : Result.success());
    }

    @Override protected float diveReach() { return 24.0F; }
    @Override protected double diveSpeed() { return 1.8D; }
    @Override protected int diveTicks() { return 30; }
    @Override protected double strikeReach() { return 1.6D; }
    @Override protected float diveDamage() { return 12.0F; }
    @Override protected float diveCooldown() { return 160.0F; }

    @Override
    protected boolean mayStrike(LivingEntity user, LivingEntity other) {
        return !user.hasPassenger(other) && AkumaTargeting.isEnemy(user, other);
    }
}
```

| Hook | For |
|---|---|
| `mayStrike(user, other)` | who the blow may land on: every fruit has somebody to spare - a rider, a pet, a crew |
| `findQuarry(user)` | whom the dive goes for at the press; by default the first body in sight that `mayStrike` takes |
| `onDiveStart(user)`, `onStrike(level, user, hit)` | sounds and particles, server side |
| `pullOut(user, hit)` | what he does after the blow; up and away by default |
| `isDiving()` | either side: a model draws its dive pose by it |

!!! warning "The dive is driven where the body is simulated"
    A player's own client moves the player. Steered from the server, the dive was a velocity packet every tick and stuttered under latency. The target and the point are the server's, told to the player's client before the dive starts ([`ServerAim`](#serveraim)); the client flies him there, and the strike and the end stay the server's. The server hears of the flight late: it waits a second for the first step (room for a connection half a second late, there and back), and the dive's time counts from there, by the steps it reads. A server that stops, then runs its late ticks at once, loses nothing of it: the waits are counted in the ticks his client has had the time to play (`PlayedTicks`). A dive that never starts (against a wall) ends when that second is over.

## `RushThroughAbility`

*Since 7.4.0, on 1.21.1 only.* A rush that goes through everybody in its way and stops for nobody: a bird that dives beak first through a crowd, a horse that cuts its way at a gallop. `DiveStrikeAbility` ends in its first blow; `MoveAbility` is a dash held along the look, with no wall to stop it.

After `windUpTicks()` the user goes where he looks, `rushSpeed()` blocks a tick over `rushReach(user)` blocks. Whoever `mayStrike` takes within `rushWidth()` of his way, with no wall between, is hit `rushDamage(user)` real HP, **once a rush**, and the rush goes on. A wall ends it, and so does the ground for a rush that comes down on it; neither hurts him. The cooldown starts when it ends, and the fall it leaves is forgotten.

```java
public class SkewerAbility extends RushThroughAbility {

    public SkewerAbility(AbilityCore<SkewerAbility> core) {
        super(core);
    }

    @Override protected int windUpTicks() { return 6; }
    @Override protected double rushReach(LivingEntity user) { return 16.0D; }
    @Override protected double rushSpeed() { return 2.0D; }
    @Override protected double rushWidth() { return 3.0D; }
    @Override protected float rushDamage(LivingEntity user) { return 20.0F; }
    @Override protected float rushCooldown() { return 240.0F; }

    @Override
    protected boolean mayStrike(LivingEntity user, LivingEntity other) {
        return !user.hasPassenger(other) && AkumaTargeting.isEnemy(user, other);
    }
}
```

| Hook | For |
|---|---|
| `turn()` | how much it may turn with the user's look, in degrees a tick; 0 by default, a straight line |
| `flies()` | true by default: through the air, up or down as he looks (from the ground, a look downward goes level); false: along the ground, falling as he would |
| `aim(user)` | where he wants to go: his look, an NPC's target as long as it is ahead |
| `onWindUp(user)`, `onRush(level, user)`, `onWay(level, user, from)`, `onStrike(level, user, hit)` | sounds and particles, server side; `onStrike` only for a blow that landed |
| `strike(level, user, other)` | the blow itself, `rushDamage` by default: true when it landed. For one that depends on whom it lands on, that does not push him, or that is dealt through [`BareHand`](../utilities/ability-helpers.md) |
| `leaveWith(user, heading)` | the motion he is left with at the end: a little of its own by default; up, for a bird that opens its wings. A player in the base mod's flight glides on from it, and keeps nearly all of what he rises with: a very small rise is enough for him |
| `onRushEnd(user)` | either side, however it ended |
| `isWindingUp()`, `isRushing()` | either side: a model draws its poses by them |
| `rushSpeed(user)` | the speed for that user, when a form is faster than another; `rushSpeed()` by default |
| `leap()`, `mostDrop()`, `swims()` | along the ground only: how wide a hole it goes over, level, when there is ground as high beyond; how deep a drop stops it at its edge; false to stop it at the edge of deep water and in water it runs into. At an edge it stands: `leaveWith` is not asked. By default it falls as he would and goes on |

**A big beast**, each off by default:

| Hook | For |
|---|---|
| `rushFront(user)` | how far ahead of his middle his front strikes (tusks, a muzzle, horns out of his box), in blocks as he is **drawn now**: nothing grows it, so give `user.getBbWidth()` its share. A wall higher than he steps cuts it short |
| `strikesOnOne()`, `strikeAgainTicks()` | a rush that turns meets the same body again: how many blows at most (1), and the ticks between two (20) |
| `breaks(user, state, pos)` | the blocks that give way to him, by their kind, their hardness (`state.getDestroySpeed`), his form. The server breaks them with `Smash` as far as his front and a step further, **once something there is higher than he steps**: what he can climb he climbs, and the floor stays. What `Smash` never takes (a content, a fluid) is not asked |
| `onWall(level, user)` | a wall ended the rush: not the end of its way, an edge, water, `stop` or a lost connection. Server side, before `onRushEnd` |
| `stunnedByWalls()` | true: his own client holds him at the wall until the server has seen it, so that he does not walk off before `onWall` stuns him |
| `keepsFooting()` | along the ground: off it for a moment over a step down, he still climbs what he steps over on it |
| `heading()` | to read, not to override: which way it goes, of length 1 (a player's, on the server: the way of his last step), to throw whom it strikes ahead or to the side they are on; null before its first step |

`breaks` is asked on **both sides**: a player's own client pushes on against such a block instead of ending his rush, until the server's word that it is gone comes, a second at most. Where the server refuses (the griefing setting, a protected area, a claim), the block is a wall. So answer from what the client knows too, and say no for an NPC that breaks nothing. Not with several rushes in a row: standing still there says one is over.

**Several in a row**: `rushes()` says how many, `betweenTicks()` the rest between two (6 by default). Each goes where the user looks as it starts and strikes everybody anew: count the blows in `mayStrike` for a most on one body. It stays one use, with one wind-up, one `onRushEnd` and one cooldown; `onRush` is called at the first step of each, and `rush()` says which it is, from 0. A wall, a drop or water ends the rush under way, not those that follow. `isBetweenRushes()` is true while he turns, on the server and on his own client. A second press does nothing until `onPressedAgain(user)` says so: `stop(user)` ends the whole row there.

Its way and its width grow with the user's `REACH`, its speed with his `MOVEMENT`: never list it in `size_moves`.

!!! warning "The rush is driven where the body is simulated"
    As for a dive, a player's own client flies him, and stops him at the end of the way without waiting for the server. The server follows his positions: it strikes who stood **between** two of them (two blocks a tick would step over a man), and ends the rush once the whole way is behind him, he stands against a wall, he has not moved for a second, or his client never started it (a second after the wind-up: room for a connection half a second late, there and back). A server that stops for a moment and then runs its late ticks at once, or a connection that holds his steps back, loses nothing of it: the waits are counted in the ticks his client has had the time to play (`playedTicks`), and steps read in one lump strike who stood in it, up to the end of the way. The game itself would send him back ("moved too quickly", more than ten blocks in one tick): not during a rush, for as far as it goes and as he had the time to go since it began. Sent elsewhere on the way, more than a step beside it, his rush is over: it strikes nobody between, nor farther along the way than he went.

## `LeapStrikeAbility`

*Since 7.3.0.* A leap at a quarry, then a strike. From the ground only (`AkumaUseChecks.ON_GROUND`), the server throws the user once at the press (`AkumaMotion.launch`) so that he lands where `leapTo` says, and the player's own client flies the throw. The fall is spared. After 3 ticks in the air it lands on the ground or in water; then `land` strikes, unless he died, left the game or struck already, and the cooldown starts.

A `Leap(distance, up, longest, steer, inFlight)` gives the flight: `distance` and `up` (blocks a tick upward) are a man's and grow with his `REACH`; `steer` steers the fall onto the quarry (0.9 a tick for a man, grown with `MOVEMENT`) and lands it on an enemy under it; `inFlight` strikes the first enemy met on the way (`strike`), which ends the leap with no landing blow.

```java
public class PounceAbility extends LeapStrikeAbility {

    private static final Leap LEAP = new Leap(16.0F, 1.0D, 100, false, false);

    @Override protected Leap leap() { return LEAP; }
    @Override protected float leapCooldown(LivingEntity user) { return 200.0F; }

    @Override
    protected void land(ServerLevel level, LivingEntity user) {
        for (LivingEntity target : AkumaAim.around(user, 3.0F, this.getCore())) {
            this.dealDamageComponent.hurtTarget(user, target, AkumaAbilityHelper.scaledDamage(10.0F));
        }
    }
}
```

| Hook | For |
|---|---|
| `findQuarry(user)` | whom it leaps at; by default the body in sight within `distance` |
| `leapTo(user, quarry)` | where it lands, from his feet; by default the quarry's feet, and with none the press fails |
| `mayStrike(user, other)` | whom a steered leap lands on and an in-flight one strikes; an enemy by default |
| `onLeap(user)`, `onFlight(level, user, airborne)` | pose, sound, what it shows in the air, server side |
| `strike(level, user, target, way)` | an in-flight leap's blow |
| `onLeapEnd(user)` | either side, however it ended, before the landing blows: stop a pose |

`AkumaMotion.launch(to, up)` is the throw alone: the velocity that lands a body `to` away, counted tick by tick as the game moves it.

## `GustAbility`

One great blow of air in front of its user: a beat of wings, a breath, a fan.

Every body in the cone in front - `gustRange()` blocks long, `gustHalfAngle()` degrees to each side - that he can see and that `mayStrike` lets it take is hit `gustDamage()` real HP and thrown back (`gustPush()`, `gustLift()`). **The throw goes with the blow**: a body the blow did not land on is not thrown either.

It can also turn shots back: every projectile in the cone that `turnsBack(user, projectile)` names is handed to `turnBack(projectile, user)` and leaves a little faster than it came. By default it turns none; an addon that turns shots back decides which stay their thrower's - a pearl, a hook, a thrown weapon.

`onGustHit(user, target)` and `onGust(level, user)` are where the subclass puts what else it does to a struck body, its sound and what it shows.

## `ServerAim`

`ServerAim.write` and `read` put a point in an ability's own data; `ServerAim.tell(entity, ability)` sends that data to the player who uses it, before the technique starts. For any technique that flies its user to a point the server chose.
