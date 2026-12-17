# Taught arts

`Arts`, `Art`, `ArtTrialQuest`, `ArtTeacherEntity`, `ArtTeachers` (package `api.arts`, #235 Fish-Man Karate, #236 Rokushiki).

An art is a fighting style that is taught. A player knows it by birth (a fishman and karate), or a teacher teaches it
after a trial, and that sets **one mark for the whole art**. The mark opens every technique the art lists as teachable
in the ability tree. The art may also count how many times some of its techniques were used, for a mastery node.

## Declaring an art

Do it once, at mod construction:

```java
public static final Art KARATE = Arts.register(Art.builder(new ResourceLocation("racenomi", "fishman_karate"))
        .born(FishmanSubRaces::isFishman)          // known by birth; leave it out if everyone must learn the art
        .teachable(UchimizuAbility.INSTANCE, KachiageHaisokuAbility.INSTANCE)
        .reserved(PackOfSharksAbility.INSTANCE)    // only for those born to the art, never for a taught student
        .accepts(player -> true)                   // who a teacher takes at all (Marines only, say)
        .minDoriki(1000).belly(5000)               // what it costs to begin the trial
        .trial(KarateTrialQuest.INSTANCE)          // an ArtTrialQuest, registered by the addon
        .counted(SoruAbility.INSTANCE)             // techniques whose uses are counted
        .mastery(RokuoganAbility.INSTANCE, 100, SoruAbility.INSTANCE, TekkaiAbility.INSTANCE) // opens once each was used 100 times
        .build());
```

The art's name is the lang key `art.<namespace>.<path>`.

## The tree

A teachable technique's node keeps its own rule: its price, its Doriki, and the base mod's dearer price for another race.
AkumaLib adds "and knows the art" to that rule, once, when the node is built for a player. This happens on the server
and on the client, because the tree screen checks the rule too.

A reserved technique gets "and born to the art" instead: a taught student never buys it.

The art's line is added to the node's tooltip. Nothing is taken from a player who already holds the technique; only
buying it is closed. If two arts teach the same technique, knowing either one opens it.

Node conditions for an addon's own nodes:

- `Arts.taught(art)`: knows the art (born to it or taught).
- `Arts.born(art)`: born to the art.
- `Arts.usedEach(n, cores...)`: used each of these techniques at least `n` times (Rokuogan: `usedEach(100, the six)`).

For a node that is not the addon's own (a base mod technique), declare the same condition on the art with
`.mastery(core, n, cores...)`: it is added to the node's rule and tooltip once, next to the art's own gate, and the
`cores` are counted without a separate `.counted(...)`. An art can have several masteries; a technique asks all of them.

## The mark and the counts

- `Arts.isBorn(e, art)`, `Arts.isTaught(e, art)`, `Arts.knows(e, art)`: they are kept apart, so an addon can treat a born
  student differently from a taught one (Race halves the water bonus of a taught karateka).
- `Arts.teach(player, art)` and `Arts.forget(player, art)`. The mark is saved in the player's data, which is kept through
  death, and sent to their client.
- `Arts.uses(e, core)`. A use counts only when the technique starts: when the base mod lets the press through and the
  technique was neither on nor charging. None of these count: the press that turns Tekkai off, the release of a charge,
  a press the base mod refuses. Only players are counted, on the server.

**Worlds that existed.** The first time a player logs in with an art registered, AkumaLib checks what they already hold.
If they hold one of the art's teachable techniques without knowing the art by birth, they get the mark. This happens
once per player and art: a technique given later by command, or an art forgotten, is left as it is.

## The teacher and the trial

- `ArtTeacherEntity` is the base mod's trainer, with its window and its trials. A subclass returns its `art()`.
  - It offers the art's trial to a player who may begin it (`Arts.canStart`): one who does not know the art, is
    accepted, has the Doriki, and can pay.
  - It keeps the trial in its list while the trial is under way, so any teacher of the art can take it back.
  - Like the base mod's trainers, it is not kept when far.
- `ArtTeacherEntity.trials(player, art)` gives the same list, for any other kind of teacher.
- `ArtTrialQuest` is the base of a trial. Its subclass adds the objectives.
  - When the trial begins, the fee is taken (`Arts.pay`), once per art: a trial dropped and taken again is not paid
    twice. A player who cannot pay is not started.
  - When the trial is turned in, the mark is set.
- `AkumaRegistry.registerQuest(id, name, supplier)` registers a quest and its title. Register `REGISTRY.QUESTS` on the
  mod bus.

## A player who teaches

Any player who knows the art (born to it or taught) can teach it to another player, with the student's consent. No
operator rights are needed, and a player can only teach an art they know.

- **The gesture**: the teacher crouches and right-clicks the student with an empty hand (`Arts.onInteract`, then
  `Arts.offer`). If the teacher knows several arts the student does not, the first one the student can take now is
  offered. A crouching click on a player who already knows every art the teacher knows, or by a player who knows none, is
  left alone.
- **The command**, as a fallback: `/akumalib art teach <student> <art>`. A Race giant must use it: his empty-handed
  click on a player lifts that player onto his shoulder first (Shoulder Carry).
- Either way, the student must be within 8 blocks, must not know the art, must be accepted, and must have the Doriki.
- **Operators** (level 2) skip the trial: `/akumalib art grant <player> <art>` sets the art's mark, no trial and no belly, and
  `/akumalib art revoke <player> <art>` takes it back (`Arts.teach` / `Arts.forget`, so the client is told at once). `teach` and
  `accept` stay open to everyone. Both refuse with a message if the player already bears the mark, or does not. An art
  known by birth has no mark to take.
- The student accepts by crouching and right-clicking the teacher back, or with the **[Accept]** link in their chat
  (`/akumalib art accept`, `Arts.accept`). The offer lasts one minute, and everything is checked again when they accept.
- The student then takes **the same trial** as with an NPC teacher, **with no fee**: belly is paid only to an NPC teacher.
- The trial turns itself in as soon as its objectives are done (`Arts.selfValidate`, every second). There is no need to
  go back to a teacher.

## Where teachers are met

```java
ArtTeachers.visit(KARATE_MASTER, ArtTeachers.inBiome(BiomeTags.IS_BEACH)
        .or(ArtTeachers.inStructure(new ResourceLocation("inocruise", "village"))));
```

Teachers come out of the base mod's trainer spawner: same timer, same chance, same config options, same limit of 2
trainers within 100 blocks (a teacher counts). When the spawner is about to place a trainer near a player for whom the
rule holds, the teacher takes the trainer's place one time in two; if several teachers fit, one of them at random.
A teacher is never placed in or on water, and is kept while a player is within 200 blocks. Use an `ArtTeacherEntity`:
another type would not count in the limit.

The older `visit(type, where, chance, radius)` still works but is deprecated: its chance and radius are ignored.

`inStructure` takes a structure by id, so an addon needs no dependency on the mod that adds the structure. It is never
true if that structure is not loaded. You can also write your own rule.

The test is `ArtsGameTests` (batch `akumalib_arts`).
