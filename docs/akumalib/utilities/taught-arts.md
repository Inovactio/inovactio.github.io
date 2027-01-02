---
title: Arts taught by a master
description: Make a fighting art that a master teaches after a trial, that players teach each other, and that opens techniques in the ability tree.
classes: [Arts, Art, ArtTrialQuest, ArtTeacherEntity, ArtTeachers]
---

# Arts taught by a master

Fish-Man Karate, Rokushiki: some know the art by birth, the others learn it from a master, after a trial. Once a player knows it, its techniques open in the ability tree.

| You need | Use |
|---|---|
| the art | [`Art`](#declaring-an-art) |
| its trial | [`ArtTrialQuest`](#the-teacher-and-the-trial) |
| its master | [`ArtTeacherEntity`](#a-master) |

## The art { #declaring-an-art }

<!-- code: MyArts#main title="MyArts.java, loaded in your mod's constructor" -->

Its name is the text `art.mymod.karate`.

| Call | What it does |
|---|---|
| `born(test)` | who knows it by birth |
| `teachable(techniques)` | what it opens in the tree. Their price and their Doriki stay |
| `reserved(techniques)` | for those born to it only |
| `accepts(test)` | whom a master agrees to teach |
| `minDoriki(amount)`, `belly(amount)` | what the trial asks. `belly(() -> …)` reads a setting of the server, *since 7.5.0, on 1.21.1* |
| `counted(techniques)` | their uses are counted |
| `mastery(technique, times, others)` | opens once each of the others was used that many times |

Nobody loses a technique they already have. In a world that existed before the art, whoever has one of its techniques knows the art.

## The trial { #the-teacher-and-the-trial }

A quest of Mine Mine no Mi:

<!-- code: KarateTrial#main title="KarateTrial.java" -->

Put `MyContent.REGISTRY.QUESTS` on the bus. The fee is taken when the trial begins, once.

## The master { #a-master }

<!-- code: KarateMaster#main title="KarateMaster.java" -->

He is one of Mine Mine no Mi's trainers, with the same window. [Register him](../entities/index.md), and give `TYPE` its value there. Then say where he comes:

<!-- code: MyArts#visit title="common setup" -->

On 1.21.1, he takes the place of one of Mine Mine no Mi's trainers, one time in two, where the rule holds. On 1.20.1, he comes by himself. `ArtTeachers.inStructure(id)` is another rule, and `a.or(b)` puts two together.

## Between players { #a-player-who-teaches }

A player who knows the art crouches and clicks another one with an empty hand. The other accepts the same way, or in the chat, and takes the same trial, without the fee. Nothing to write.

```text
/akumalib art teach <student> <art>     the same, by command
/akumalib art grant <player> <art>      for an operator: without a trial
/akumalib art revoke <player> <art>
```

## Ask and give { #the-mark-and-the-counts }

<!-- code: MyArts#ask title="on the server" -->

`isBorn` and `isTaught` tell which. For a node of your own in the tree, `Arts.taught(art)`, `Arts.born(art)` and `Arts.usedEach(times, techniques)` are its conditions.

## See also

- [Doriki, Cola, Belly](doriki.md)
- [Register a race](races.md)
