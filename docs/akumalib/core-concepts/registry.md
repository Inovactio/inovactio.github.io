---
title: The registry
description: Everything AkumaRegistry registers for an addon, the id and the translation key of each thing, and what AkumaLib registers for all addons.
classes: [AkumaRegistry, AkumaAttributes, AkumaEffects]
---

# The registry

`AkumaRegistry` registers everything your addon adds. Make one, and keep it: [Your first technique](../getting-started.md#2-create-your-registry).

## A name gives an id { #names-and-ids }

Most methods take the **name** a player reads, and make the id from it: small letters, `_` for a space, `and` for `&`, and no `,` `:` `-` `'` `#` `(` `)`. "Ushi Ushi no Mi, Model: Giraffe" is `ushi_ushi_no_mi_model_giraffe`.

<!-- code: RegistryExamples#main title="MySounds.java, loaded in your mod's constructor as MyContent is" -->

The file of a sound is declared in `assets/mymod/sounds.json`, as in any mod.

!!! warning "A hyphen disappears"
    "Knock-Up Core" is `knockup_core`. To keep the two words apart, register "Knock Up Core" and write the hyphen in the lang file.

The name is not shown to anybody: the player reads your lang file, under the key below. `getLangMap()` holds the names, for a tool of yours that writes that file.

!!! danger "Never change the id of something published"
    Worlds are saved with it. A new id is a new thing, and the old one is gone from every world.

## The methods { #what-each-method-registers }

| Method | Registers | Key in the lang file |
|---|---|---|
| `registerAbility(id, name, core)` | an ability | `ability.mymod.<id>` |
| `registerAbilityName(key, name)` | only a name: another mode of an ability | `ability.mymod.<key>`, returned |
| `registerFruitItem(name, item)` | a Devil Fruit | `item.mymod.<id>` |
| `registerItem(name, item)` | an item | `item.mymod.<id>` |
| `registerSpawnEggItem(entity, egg)` | the egg `<entity>_spawn_egg` | `item.mymod.<id>` |
| `registerBlock(name, block)` | a block **and its item**. A third argument: the item's properties, or a function that makes it | `block.mymod.<id>` |
| `registerBlockOnly(name, block)` | a block that nobody can hold | `block.mymod.<id>` |
| `registerEffect(name, effect)` | an effect. `(name, id, effect)` to give its id | `effect.mymod.<id>` |
| `registerEntityType(name, type)` | an entity. `(name, id, type)` to give its id | `entity.mymod.<id>` |
| `registerProfession(name, profession)` | a [profession](../professions/index.md) | `profession.mymod.<id>` |
| `registerAttribute(name, attribute)` | an attribute, `mymod:generic.<id>` | `attribute.name.generic.mymod.<id>` |
| `registerSound(name)` | a sound | `mymod.subtitle.<id>` |
| `registerQuest(id, name, quest)` | a quest of a trainer | `quest.mymod.<id>` |
| `registerCreativeTab(name, tab)` | a creative tab | the title you give it |
| `registerMorph(id, morph)` | a form | none |
| `registerParticleType(name, type)` | a kind of particle | none |
| `registerParticleEffect(name, effect)` | an effect made of particles, `particle_effect.mymod.<id>` | none |
| `registerMenu`, `registerBlockEntityType`, `registerRecipeType`, `registerRecipeSerializer`, each with an `id` | for a [workstation](../professions/workstations.md) or a block of yours | none |

`registerName(category, key, name)` records any other name, and returns its key.

!!! warning "A fruit is never `registerItem`"
    It would load, drop and work, but the ability menu would show its abilities one by one, with no title. Nothing says so.

For the type of an entity, `createMobType`, `createProjectileType` and `createEntityType`: [Register an entity](../entities/index.md#1-the-entity-type).

## The registers { #registers }

One line for each kind of thing you add, in your mod's constructor: `MyContent.REGISTRY.BLOCKS.register(modEventBus)`. Without it, what you registered never appears.

| You add | Registers |
|---|---|
| abilities | `ABILITIES` |
| fruits, items, spawn eggs | `ITEMS` |
| blocks | `BLOCKS` and `ITEMS`, `BLOCK_ENTITY_TYPES` for a block entity |
| creatures, NPCs, projectiles | `ENTITY_TYPES` |
| effects | `EFFECTS` |
| attributes | `ATTRIBUTES` |
| sounds | `SOUNDS` |
| particles | `PARTICLE_TYPES`, `PARTICLE_EFFECTS` |
| forms | `MORPHS` |
| a creative tab | `CREATIVE_MODE_TABS` |
| a screen with slots | `MENUS` |
| recipes of a workstation | `RECIPE_TYPES`, `RECIPE_SERIALIZERS` |
| professions | `PROFESSIONS` |
| quests | `QUESTS` |
| fluids | `FLUIDS`, `FLUID_TYPES` |
| terrain and structures | `FEATURES`, `PLACEMENT_MODIFIER_TYPES`, `STRUCTURE_TYPES`, `STRUCTURE_PIECE_TYPES`, `STRUCTURE_PLACEMENT_TYPES`, `BIOME_SOURCES`, `CHUNK_GENERATORS`, `DENSITY_FUNCTION_TYPES` |

Fluids, structures and terrain have no method: register them on the register itself.

<!-- code: RegistryExamples#own title="MyFluids.java" -->

A race goes on [a register of Mine Mine no Mi's](../utilities/races.md).

## What AkumaLib registers for everybody { #shared-registrations }

One for all the addons, so that they see each other. Use these, do not make your own:

| | What for |
|---|---|
| `AkumaAttributes.SIZE` | the size of a body. A second attribute would size it twice |
| `AkumaEffects.INVULNERABLE` | a body that [`hurtBurst`](damage.md#invulnerability-frames) leaves alone. It does not stop the damage of others |
| `AkumaAnimations.RIGHT_ARM_FORWARD`, `KNEEL_PUNCH_GROUND` | two poses, ready to play |
| the registry `akumalib:professions` | every addon's professions: one screen and one command for all |
| the menu `akumalib:workstation` | the screen of every [workstation](../professions/workstations.md) |

You keep your own network channel, and your own `ForwardRollAnimation` and `BarrelRollAnimation`: each takes a speed.

## See also

- [Where the code of a page goes](index.md#where)
- [Every class](../classes.md)
