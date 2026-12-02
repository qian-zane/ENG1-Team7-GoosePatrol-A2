# A2 Module Interface Specification

Status: Proposed for team review
Version: 0.1

## Shared conventions

- Java 17 and existing libGDX dependencies.
- Preserve existing package structure where practical.
- Use gameplay delta time for temporary effects.
- Keep scoring and achievement logic independent of rendering.
- Avoid introducing unnecessary global state.
- Reset all round-specific state when restarting.

## Module contracts

| Producer | Consumer | Shared information |
|---|---|---|
| Inventory | Score System | Successful item uses |
| Goose System | Score System | Satisfied geese and completed waves |
| Hidden Event System | Score System | Triggered events and outcomes |
| GameTimer | Score System | Remaining gameplay time |
| Collectible System | Inventory | Collected item and quantity |
| Game Environment | Collectible System | Valid spawn positions |
| RoundStats | Achievement System | Final round statistics |
| Score System | EndScreen | Final score and score breakdown |
| Achievement System | EndScreen | Unlocked achievements |
| Leaderboard | EndScreen | Ranked top-five entries |

## Round lifecycle

1. Initialise inventory, timer, waves and round statistics.
2. Start in the paused state.
3. Update gameplay only while running.
4. Record successful gameplay actions.
5. Determine victory or defeat.
6. Evaluate achievements and calculate the final score once.
7. Display the final result.
8. Update the leaderboard according to the agreed privacy policy.
9. Reset round-specific state when restarting.

## Integration rules

- Existing successful item-use behaviour must be preserved.
- A collectible must not be collected more than once.
- A hidden event must not award repeated activation bonuses.
- Pausing must freeze gameplay and temporary effects.
- Final scoring must not execute repeatedly across render frames.
- Leaderboard storage remains subject to client clarification.

## Proposed new packages

- collectible
- score
- achievement
- leaderboard

Exact Java method signatures will be agreed after reviewing
the existing classes and their dependencies.
