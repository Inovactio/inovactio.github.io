# Form transformations

Taking or leaving a form is a short transformation (#1102): the box, the eyes and the model go from the old size to
the new one, with particles of the form's colour and a burst at the start, and meanwhile the body can neither use an
ability nor strike. It still moves. Every form of every mod gets it, whole or partial, with no line in the form's class:
an addon has nothing to do.

The form itself is never delayed. The base mod puts it on in the same tick, as always: `isMorphed()`, the form's
stats and its parts are there at once. The transformation is a layer on top:

| Part | Where |
|---|---|
| Start | the end of `MorphComponent.startMorph` and `stopMorph` (`MorphComponentTransitionMixin`), and `ExternalMorphs.set` |
| Box and eyes | Forge's `EntityEvent.Size`, last: the old box eased linearly to the box the game gives now, after the base mod, `SIZE` and `FormSizes`, refreshed each tick of it |
| Lock | `AbilityCanUseEvent` (a player's key), `AbilityUseEvent.Pre` (every use, NPCs included), `AttackEntityEvent` and melee `LivingAttackEvent` |
| Picture | the model drawn at the eased box over the final one (`MorphTransitionsClient.renderScale`), particles |

Because the box eases from the box the body really had, a giant in a form, a form declared by `FormSizes` and two forms
chained in one tick (a second form pressed while in the first) all ease from where the body was.

## Durations

`data/<namespace>/akumalib/morph_transitions/*.json`, read in order of their ids (a later file wins):

```json
{ "full": 15, "partial": 5,
  "forms": { "mineminenomi:venom_demon": 40, "mymod:instant_form": 0 },
  "colours": { "mineminenomi:venom_demon": "#7a2aa8" } }
```

`full` and `partial` are the defaults (15 ticks, 0.75 s, for a whole form; 5 for a partial one). A form named in
`forms` takes its own; 0 makes it instant. `colours` names the particles' colour; otherwise it is the colour of the
user's fruit type, else white. Server side only: the ticks travel to the clients in the packet.

## Switches

- `morphTransitions` in `akumalib-server.toml` (`[morphTransitions]`, on by default): off, forms change in one tick, as
  in the base mod. No lock, no packet.
- On a GameTest server it is off, so a kit's tests that take a form then strike keep passing. A test of it turns
  `MorphTransitions.onGameTestServers` on for its own batch (never the config).

Not saved: a reload, a death or a change of dimension simply ends it. The parts of a multipart form appear at once.
