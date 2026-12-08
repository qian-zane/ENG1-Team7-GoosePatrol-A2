# Assessment 2 Requirements Change Log

Project: Goose Patrol
Team: Team 7 (Nuketown)
Date: 2026-12-01
Status: Draft for team review

## Baseline

- Inherited project: Team 2 (Team N)
- Baseline tag: a1-baseline
- Original specification: docs/assessment1/Req1.pdf
- Primary source: ENG1 Product Brief

## Proposed Changes

| Requirement ID | Change | Rationale | Status |
|---|---|---|---|
| FR_START_INVENTORY | Increase initial items from two to at least five | Full product brief | Proposed |
| FR_PICKUP_ITEMS | Provide at least five additional collectible items | Full product brief | Proposed |
| FR_EVENTS | Increase hidden event types from two to at least five | Full product brief | Proposed |
| FR_EVENT_EFFECT | Define beneficial and adverse event effects | Gameplay and testability | Proposed |
| FR_SCORE | Include completion time, item use and event management | Full product brief | Proposed |
| UR_SCORE | Display the final score | Full product brief | Proposed |
| FR_ACHIEVEMENTS | Introduce achievements that can affect the final score | Full product brief | Proposed |
| FR_LEADERBOARD | Display the five highest scores and associated names | Full product brief | Pending clarification |
| UR_NO_DATA | Reconcile inherited privacy requirements with the leaderboard | Conflicting requirements | Pending clarification |
| QR_NO_DATA | Review permitted data storage | Conflicting requirements | Pending clarification |
| QR_LICENSING | Verify asset and dependency licences | Distribution compliance | Pending verification |
| QR_DOCUMENTATION | Review documentation of inherited and extended code | Maintainability | Pending verification |

## Change Control

Each proposed change must be reviewed by the team.
Unresolved client requirements must remain explicitly identified.
Implementation status must be supported by code and test evidence.
Original Assessment 1 documents must remain unchanged.

## 2026-12-07 gameplay requirements update

FR_BOSS implementation is now available.
Feeding indicators and independent goose pressure improve
gameplay feedback and challenge.
Active playtime supports user evaluation.
Client approval and formal acceptance are not assumed.


## 2026-12-08 requirements reconciliation

- CD01 resolves the leaderboard storage conflict.
- CD07 confirms composure-based gameplay is acceptable.
- CD08 confirms that victory or defeat may occur before
  the five-minute limit.
- PR55 implements persistent local rankings.
- PR56 implements balancing and interface improvements.
- PR57 establishes the v1.6.0 evaluation candidate.

The original proposals above are retained as historical records.
Independent evaluation and final acceptance remain pending.
