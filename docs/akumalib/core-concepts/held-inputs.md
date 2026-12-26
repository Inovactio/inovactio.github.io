# Held inputs

## A right click in the open air never reaches the server

The game tells the server about a right click only when it lands on something: a block, an entity, or an
item that has a use. **A right click with an empty hand in the open air sends nothing.** An ability
that is fired with the use key - a cannon grafted on the arm, a held beam - therefore cannot be written
on the server alone, and an addon should not open a network channel of its own for one key.

`HeldInputs` carries it:

```java
// Client, once (client set-up or a client-only class): when this addon wants the key reported.
HeldInputs.watch(HeldInputs.Input.USE,
        player -> MyMorphs.CANNON.get().isActive(player) && player.getMainHandItem().isEmpty());

// Server, in the ability's continuity tick.
if (HeldInputs.isHeld(player, HeldInputs.Input.USE)) {
    fire(player);
}
```

For an ability that **one press** sets off, compare `HeldInputs.presses(player, input)` (*since 7.4.0*) with its value of the tick before
rather than `isHeld`: a click let go before the server's next tick (a late server, an uneven line) is never seen held.

Three keys can be watched: `Input.USE` (right click by default), `Input.ATTACK` (left click) and, since protocol 22, `Input.JUMP` (space: a glide held in the air).

## An ability held by its own slot key

*Since 7.4.0, on 1.21.1 only.* The base mod tells the server of a slot's key presses only, never that the key came up. An ability that goes on while its
key is down (a charge drawn, a guard raised) implements `HeldKey`, with no client class of its own:

```java
public class MyChargeAbility extends Ability implements HeldKey {

    @Override
    public boolean isHeldByKey() {
        return this.chargeComponent.isCharging();   // asked on the player's client: synced state only
    }
}
```

As the key comes up, the client presses the slot once more, and again every few ticks (`releaseResendTicks()`, 5 by
default) until the ability has stopped. The ability ends on that second press, in its own use event.

A quick release is heard at once: a player has no global cooldown (his `GCD` attribute is 0). If something gives him one,
the second press waits for its end, unless the ability calls `setOGCD()`. An NPC holds no key: end its use yourself.

## What is sent, and when

| | |
|---|---|
| nothing is watched | nothing is sent, ever |
| a watch says yes, the key goes down | one packet: held |
| the key goes up, a screen opens, or every watch says no | one packet: released |
| the key stays down | nothing more |

The predicate handed to `watch` is asked **every client tick**. It can therefore also say "not now" -
the crosshair is on a chest, an item came into the hand - and the key then counts as released until it
says yes again. That is how an addon lets a normal interaction win over its ability.

On the server the state is forgotten when the player logs out, respawns or changes dimension; the
client starts again from nothing at the same moments.

## ⚠️ It is a wish, not a fact

What `isHeld` answers is what the client said. Treat it as a key press: check on the server whatever
the ability needs - the form still active, the hand still empty, the delay between two shots, the
ammunition. A modified client can claim the key is held; it must not be able to claim more than that.

## ⚠️ It changed the network protocol

`HeldInputPacket` was added in protocol version 6: a client and a server must both carry a version of
the library that has it, as for every packet added to `AkumaNetwork`.
