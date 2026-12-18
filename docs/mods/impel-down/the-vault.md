---
# Hidden search keywords: the search weighs them heavily; the page does not show them.
tags:
  - vault
  - devil fruit vault
  - vault key
  - vault door
  - fruit box
  - golden box
  - iron box
  - level 6
---

# The Devil Fruit vault

Since 0.2.0, every tower keeps its seized Devil Fruits in **a vault under level 6**, right behind [the warden's post](staff.md#the-warden). Only the warden's key opens it.

## Where it is

At the back of the warden's post in the hall of level 6, **a stair three blocks wide** goes down through the hall's floor, a parapet of polished stone round its mouth on three sides, open toward the warden. It leads down to a short passage and **the Vault Door**, then **the vault**: a room 9 blocks wide, 8 deep and 4 high, flagged, with pilasters, a cornice and two soul lanterns. In its back wall, three niches, **a chest in each**.

## The door

![](items/vault_key.png){ .item-icon } The **Vault Door** is a door of seastone: unbreakable, and neither a hand nor redstone opens it (*"Only the warden's Vault Key opens it"*). Use the **Vault Key** on it and it opens, but **level 6's alarm goes off**: *"The vault is open: the alarm rings on level 6"*. The jailers of the level come to the vault.

**The Vault Key** drops from [the warden](staff.md#the-warden), always. Like every key of the prison it works only in the tower it was taken in, until that tower [mends](the-tower.md#the-tower-mends-itself) (*"The locks were changed since this key was taken"*), and it falls where you die ([keys](keys.md#losing-your-keys)). The one from the creative tab opens nothing.

## Nothing else gets in

No hand (outside creative), no explosion and **no Devil Fruit ability** breaks or changes a block of the vault: its walls, its floor, its door, its chests, nor the hall's floor over it. And **its chests stay shut until the door is open** (*"The vault is shut: its chests open once its door is open"*): someone who came through the walls some other way finds them locked.

## What it holds

| Chest | Holds |
|---|---|
| the middle one | a **Golden Box** and a **Key** |
| each of the two others | an **Iron Box** and a **Key** |

Three Devil Fruit boxes of the base mod, each with the base mod's key that opens it: **the fruits in them follow the base mod's rules**, one fruit per world included. These boxes are the vault's own: they come on top of [the boxes of the tower's chests](blocks-and-items.md#loot).

## Filled again

The vault is filled again at **one mending of its tower in three**, at random: its three chests together, or none of them. At the other mendings what is left in them stays, and the door shuts. With [Lootr](blocks-and-items.md#lootr) (since 0.3.0), each player finds his own boxes and keys, renewed for everyone at a refill; the chests still stay shut while the door is. The server can change it: `vaultRefillEvery` (`1` = at every mending), and `fruitBoxes = 0` leaves the vault **empty** ([configuration](configuration.md#tower)).
