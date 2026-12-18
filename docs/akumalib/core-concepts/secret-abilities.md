# Secret abilities

!!! note "AkumaLib 7.3.0, on 1.21.1 only"
    New in AkumaLib 7.3.0, published for Minecraft 1.21.1 (NeoForge) only. The 1.20.1 line stays on 7.1.0, without it.

A secret ability is a bonus technique of a Devil Fruit that the fruit does not announce: one unlocked by Rokushiki or by Haki, say. Mark yours, and hovering the fruit in the inventory lists its base kit only:

- **no line for it**, and no hint that something is hidden;
- **always**, even once the player has unlocked it: the tooltip shows the fruit's kit, not the player's.

```java
// your mod's common setup, on both sides
SecretAbilities.mark(MyAbilities.MY_ROKUSHIKI_TECHNIQUE, MyAbilities.MY_HAKI_TECHNIQUE);
```

Nothing else changes: the ability keeps its category, its own tooltip, its place in the abilities screen and its unlock check. An [awakening ability](awakenings.md) is already left out of the fruit's tooltip: it needs no second mark.

!!! tip "What to mark"
    A technique whose unlock **needs** Rokushiki or Haki. One that works without them and only grows stronger with them stays in the fruit's tooltip.

To check it in a game test, read the tooltip as the base mod writes it, on the server:

```java
List<Component> lines = new ArrayList<>();
fruit.appendHoverText(new ItemStack(fruit), Item.TooltipContext.EMPTY, lines, TooltipFlag.Default.NORMAL);
```
