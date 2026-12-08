# Client Decisions and Open Questions

Project: Goose Patrol
Team: Team 7 (Nuketown)
Date: 2026-12-01
Status: Draft for team review

## Open Questions

| ID | Related Requirements | Question | Proposed Resolution | Status |
|---|---|---|---|---|
| CD01 | UR_NO_DATA, QR_NO_DATA, FR_LEADERBOARD | How should the leaderboard comply with inherited privacy requirements? | Store player-chosen nicknames and scores locally, without collecting other personal information | Confirmed — 2026-12-08 |
| CD02 | FR_START_INVENTORY | Must the five initial items be distinct item types? | Provide five distinct item types | Pending |
| CD03 | FR_PICKUP_ITEMS | Must the five additional collectible items be distinct from the initial items? | Provide five additional distinct item types | Pending |
| CD04 | FR_SCORE | How should time, item use and event management affect the score? | Define a transparent scoring formula with measurable inputs | Pending |
| CD05 | FR_ACHIEVEMENTS | Which achievements should affect the final score? | Use measurable achievements based on gameplay outcomes | Pending |
| CD06 | UR_WIN_CONDITION | How many geese must be dispersed to win? | Retain the inherited wave-based objective unless agreed otherwise | Pending |

## Confirmed Decisions

Customer clarification received on 8 December 2026:

- CD01: Leaderboards must persist across sessions.
- CD07: Composure is an acceptable gameplay mechanic.
- CD08: Victory or defeat may occur before five minutes, including defeat through composure depletion.

All other proposed resolutions remain pending unless separately supported by customer evidence.

## Decision Recording Procedure

For each confirmed decision, record:

- Decision ID
- Date
- Source and supporting evidence
- Agreed outcome
- Affected requirements
- Required implementation and testing changes

Proposed resolutions must not be represented as confirmed
client decisions until supporting evidence is available.

## Additional acceptance questions

| ID | Related requirements | Question | Proposed resolution | Status |
|---|---|---|---|---|
| CD07 | UR_NONVIOLENT, QR_NO_HARM | Is non-contact composure pressure acceptable? | Retain family-friendly interactions without injury | Confirmed — 2026-12-08 |
| CD08 | FR_JUDGEMENT | May composure exhaustion end a round early? | Review early defeat against the inherited outcome rules | Confirmed — 2026-12-08 |
| CD09 | UR_DIFFICULTY, FR_LEVELS | Must higher difficulty levels be unlocked? | Retain selectable levels pending confirmation | Pending |
| CD10 | FR_PICKUP_ITEMS | Must all collectible positions be randomised? | Use valid random positions within the playable area | Pending |
| CD11 | QR_EXTENSIBLE | Does adding a production item require zero changes to existing classes? | Review catalogue registration and metadata design | Pending |

## 2026-12-08 — Persistent leaderboards

### Customer clarification
- CD01: Leaderboards must persist across game sessions.
  This supersedes the inherited prohibition on storing data
  specifically for leaderboard functionality.
- CD07: Composure is an acceptable gameplay mechanic.
- CD08: Rounds may end before five minutes through victory
  or defeat, including composure depletion.

### Implementation
- Local persistent top-five rankings for each difficulty.
- Only player-selected nicknames and scores are stored.
- No network transmission or online account required.
- Rankings are restored when the application starts.
- Invalid stored entries are skipped.
- Failed saves restore the previous in-memory ranking.
- Updated player-facing storage information.

### Verification
- Java 17: 541 automated tests passed.
- Zero failures, errors or skipped tests.
- Nine additional persistence and failure-handling tests.
- Developer reported successful manual gameplay verification.
- Independent user evaluation and cross-platform graphical
  verification remain outstanding.
- Save failure handling is not a guarantee of atomic disk writes.

### Contribution
Qian Cao implemented and tested the changes with AI assistance.
