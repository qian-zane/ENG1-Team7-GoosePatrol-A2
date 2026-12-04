# Leaderboard Integration Handover

Date: 4 December 2026
Status: Backend implemented; UI integration pending

## Implemented components

- Leaderboard
- LeaderboardEntry
- CoreMain leaderboard instance
- Automated leaderboard tests

## Backend behaviour

- Retains up to five highest scores.
- Sorts entries in descending score order.
- Validates player display names and scores.
- Preserves existing entries when a new score ties
  with the fifth-place score.
- Protects internal entries from external modification.

## UI integration requirements

1. Obtain the final score from RoundResult.
2. Check whether the score qualifies.
3. Request a player-chosen display name if appropriate.
4. Validate and submit the entry once.
5. Display the ranked entries.
6. Prevent duplicate submission of the same round.
7. Preserve leaderboard entries when restarting a round.

## Outstanding decisions

The current leaderboard is held in memory.

Persistent storage and the final name-entry policy
remain subject to client privacy clarification.

The UI must not be marked complete until integrated
and tested.

## Related issues

- #6: Privacy requirements
- #15: Leaderboard data model
- #17: End screen and leaderboard UI

## Implementation evidence

https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/30

https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/32
