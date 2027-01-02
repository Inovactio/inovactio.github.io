---
title: Work beside the library
description: Build an addon on AkumaLib, run some of its game tests, choose its version range, and live with other mods.
---

# Work beside the library

For an addon that already runs: which AkumaLib to ask for, how to run a few game tests, and which mods may clash.

## Ask for the lowest version you need { #versioning }

In your mod file, name the lowest AkumaLib you need and leave the end open: `[7.5.0,)` on 1.21.1, `[7.1.0,)` on 1.20.1.

A range that stops at the next number (`[7.5.0,8)`) forces you to publish again at each big AkumaLib release, and stops your players until you do.

What an addon uses changes only at a **major** version (7 to 8). What is about to go is marked `@Deprecated` first.

!!! warning "The server and every player need the same AkumaLib"
    A new version may change what the game sends over the network. Tell your players to update everywhere at once.

## Run some of your game tests { #running-some-of-an-addons-game-tests }

*On 1.21.1 only.* AkumaLib picks and times the game tests of every mod beside it. In `build.gradle`, on your `gameTestServer` run:

```groovy
systemProperty 'akumalib.tests', (project.findProperty('tests') ?: '').toString()
```

Then name the tests you want:

```bash
./gradlew runGameTestServer -Ptests=MyGameTests,MyGameTests#oneTest,frost*
```

- A class, a `Class#method`, or the name of a test or a batch. `*` stands for anything.
- Without `-Ptests`, every test runs. A name that matches nothing stops the server.
- Each test writes its own time in the log: `[test-timing] <test> <ms> ms`.

*Since 7.5.0*, a mod may also have a filter of its own: call `GameTestFilter.apply(event, "mymod")` in a listener of `ServerStartingEvent`. It reads the system property `mymod.gameTests`, set on the run in the same way.

For players in your tests: [Test your addon](utilities/test-players.md).

## Have the code beside yours { #developing-an-addon-alongside-the-library }

*Only for those who have AkumaLib's sources, which are not public yet.* Put the two folders side by side, and let your addon build the library itself:

```groovy title="YourAddon/settings.gradle"
if (!gradle.startParameter.projectProperties.containsKey('akumalibFromMaven')) {
    includeBuild('../AkumaLib')
}
```

`implementation "com.inovactio:akumalib:<version>"` then points to that folder: change the library, build your addon, and that is all.

!!! danger "Build once against the published jar before a release"
    With the folder beside yours, a file missing from the jar (a texture, a lang file) does not show. Publish the library on your computer (`gradlew publishToMavenLocal`), then build your addon once with `-PakumalibFromMaven`.

??? note "Two traps on 1.20.1"
    - The folder's project must be called `akumalib`, or Gradle looks for a published jar instead, without a word.
    - `gradlew build` makes a jar for development only: in a real game it fails at its first call. `gradlew releaseJar` makes the real one, in `build/release/`.

## Mods that may clash { #known-mixin-incompatibilities }

AkumaLib changes a few methods of Minecraft that other mods may change too: the distance between two points (`Vec3.distanceTo`), the distance between two bodies (`Entity.distanceTo`), bodies pushing each other (`Entity.push`), and knockback (`LivingEntity.knockback`). It does it in a way that lets other mods in. A mod that **replaces** one of them whole may still clash: think of physics and combat mods. The crash report then names the mixin.

## See also

- [Mixins and new versions of the base mod](utilities/mixin-report.md): what happens when Mine Mine no Mi moves on
- [Changelog](changelog.md)
