# Client Decisions and Open Questions

Project: Goose Patrol
Team: Team 7 (Nuketown)
Date: 2026-12-01
Status: Draft for team review

## Open Questions

| ID | Related Requirements | Question | Proposed Resolution | Status |
|---|---|---|---|---|
| CD01 | UR_NO_DATA, QR_NO_DATA, FR_LEADERBOARD | How should the leaderboard comply with inherited privacy requirements? | Store player-chosen nicknames and scores locally, without collecting other personal information | Pending |
| CD02 | FR_START_INVENTORY | Must the five initial items be distinct item types? | Provide five distinct item types | Pending |
| CD03 | FR_PICKUP_ITEMS | Must the five additional collectible items be distinct from the initial items? | Provide five additional distinct item types | Pending |
| CD04 | FR_SCORE | How should time, item use and event management affect the score? | Define a transparent scoring formula with measurable inputs | Pending |
| CD05 | FR_ACHIEVEMENTS | Which achievements should affect the final score? | Use measurable achievements based on gameplay outcomes | Pending |
| CD06 | UR_WIN_CONDITION | How many geese must be dispersed to win? | Retain the inherited wave-based objective unless agreed otherwise | Pending |

## Confirmed Decisions

No new Assessment 2 client decisions have been recorded yet.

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
| CD07 | UR_NONVIOLENT, QR_NO_HARM | Is non-contact composure pressure acceptable? | Retain family-friendly interactions without injury | Pending |
| CD08 | FR_JUDGEMENT | May composure exhaustion end a round early? | Review early defeat against the inherited outcome rules | Pending |
| CD09 | UR_DIFFICULTY, FR_LEVELS | Must higher difficulty levels be unlocked? | Retain selectable levels pending confirmation | Pending |
| CD10 | FR_PICKUP_ITEMS | Must all collectible positions be randomised? | Use valid random positions within the playable area | Pending |
| CD11 | QR_EXTENSIBLE | Does adding a production item require zero changes to existing classes? | Review catalogue registration and metadata design | Pending |
