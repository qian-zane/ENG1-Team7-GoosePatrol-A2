# Assessment 2 Architecture Design Decisions

Project: Goose Patrol
Team: Team 7 (Nuketown)
Version: 3.0-draft
Date: 2026-12-01
Status: Proposed for team review

## Inherited Architecture

The Assessment 1 architecture v2.2 defines four main areas:
Player Control, Game World, Game Logic and User Feedback,
coordinated by the Game Manager.

The existing architectural structure will be retained where
practical to minimise unnecessary changes and regression risks.

## Proposed Design Decisions

| ID | Decision | Rationale | Status |
|---|---|---|---|
| ADR001 | Retain the inherited architectural structure | Reduce unnecessary redesign and preserve working functionality | Proposed |
| ADR002 | Introduce a dedicated collectible system | Separate map item spawning and collection from inventory management | Proposed |
| ADR003 | Extend the existing inventory system | Support additional items while retaining existing feeding behaviour | Proposed |
| ADR004 | Separate scoring from rendering and input | Enable deterministic automated testing | Proposed |
| ADR005 | Introduce an achievement system | Keep achievement rules independent of presentation | Proposed |
| ADR006 | Separate leaderboard data from its user interface | Improve maintainability and testability | Pending privacy clarification |
| ADR007 | Manage timed event effects using gameplay time | Ensure consistent pause behaviour and deterministic testing | Proposed |
| ADR008 | Keep GameScreen focused on coordination | Avoid concentrating all new gameplay logic in one class | Proposed |
| ADR009 | Preserve existing Feedable abstraction | Minimise coupling between items and geese | Proposed |

## Constraints

- Java 17, Gradle and libGDX.
- Preserve non-violent gameplay.
- Maintain compatibility with the executable JAR.
- Preserve inherited functionality unless changes are justified.
- Keep scoring and achievement logic independently testable.
- Do not introduce unnecessary external dependencies.
- Resolve leaderboard privacy requirements before finalising storage.

## Review

These decisions describe the proposed architecture.
They do not establish that the corresponding features have
already been implemented or approved by the client.

## Implementation review: 4 December 2026

Baseline: d7f3241

| Decision | Current implementation status | Evidence |
|---|---|---|
| ADR001 | Inherited structure retained | Current source tree |
| ADR002 | Collectible placement and collection integrated in PR #39 | PR #36 |
| ADR003 | Expanded inventory and ten item types integrated | Issues #8–10 |
| ADR004 | Scoring implemented independently of rendering | PR #30, #32 |
| ADR005 | Achievement evaluation implemented | PR #30, #32 |
| ADR006 | Backend and UI integrated; client privacy acceptance pending | PR #30, #34 |
| ADR007 | Gameplay-time effects integrated; final acceptance pending | Issues #11–12 |
| ADR008 | Scoring and map rules extracted from GameScreen; further review required | PR #30, #36 |
| ADR009 | Existing Feedable abstraction retained | Inventory regression tests |
| ADR010 | Dynamic map dimensions centralised in WorldBounds | PR #36 |
| ADR011 | Spawn selection separated from rendering with bounded attempts | PR #36 |
| ADR012 | Missing collision layer rejected explicitly | PR #36 |

Implementation status does not imply final client approval.

## Additional design rationale

ADR010 removes duplicated world dimensions and supports
different map sizes without changing movement constants.

ADR011 separates geometric spawn validation from rendering,
allows deterministic testing through injected randomness,
and prevents unbounded search loops.

ADR012 prevents a missing collision layer from silently
disabling obstacle collision detection.

## Integrated implementation review

Date: 4 December 2026
Evidence: PR #39

| ID | Decision | Rationale |
|---|---|---|
| ADR013 | Separate timed effects from item implementations | Consistent duration, pause handling and testability |
| ADR014 | Separate player health and stamina (superseded by ADR-021) | Independent validation of player state |
| ADR015 | Separate goose attack and charge logic (superseded by ADR-021) | Explicit warning and attack states |
| ADR016 | Use difficulty-specific leaderboard instances | Avoid comparing scores across different difficulty settings |
| ADR017 | Separate round outcome evaluation | Deterministic victory and defeat precedence |
| ADR018 | Normalise simultaneous movement inputs | Consistent movement speed in all directions |
| ADR019 | Retain session-only leaderboard data (superseded by ADR-023) | Minimise persistent personal data collection |
| ADR020 | Separate audio settings and playback | Consistent volume and mute controls |

These decisions reflect implemented development changes.
Client approval, team review and final diagram validation
remain outstanding.

## ADR-021: Non-contact pressure and player composure

Date: 4 December 2026

Status: Implemented; final acceptance pending.

Context:
Review of the inherited requirements identified a conflict
between the initial A2 health and damage design and the
client's non-violence constraint.

Alternatives considered:

- Remove the additional goose interaction mechanics.
- Retain physical damage and request a requirement change.
- Replace injury-oriented feedback with non-contact pressure.

Decision:
Adopt the third alternative. Retain movement, stamina,
difficulty and avoidable goose approaches while representing
the player's state as composure rather than physical health.

Consequences:
Existing gameplay systems remain reusable. Player injury
feedback is removed and pressure-related terminology is
introduced across the implementation.

Verification:
Automated regression testing, inspection of collision
behaviour, manual gameplay checks and independent user
evaluation are required.

The design decision does not override the inherited
non-violence requirements or constitute client approval.

## ADR-022: Keyboard-accessible pause menu

Date: 4 December 2026

Status: Implemented.

Decision:
Support W/S navigation and A/D adjustment alongside
existing arrow-key and mouse controls.

Rationale:
Consistent keyboard interaction reduces unnecessary
switching between input devices during gameplay.

The status panel was also widened to prevent the CALM
label from overlapping its graphical indicator.

Verification:
Developer-reported interface checks and regression testing.

## 2026-12-07 gameplay design decisions

A configurable Geese instance was selected instead of a
separate boss subclass, reusing existing movement and feeding
behaviour.

The boss replaces an ordinary goose in the final wave rather
than increasing the wave population.

Independent pressure timing replaces shared immunity for goose
attacks. Existing general pressure handling is retained.

Active elapsed time is tracked separately from countdown time.
The world camera preserves aspect ratio when resized.

These decisions require further balancing and evaluation.


## ADR-023: Persistent local leaderboard

Date: 8 December 2026

Status: Implemented in PR #55; runtime acceptance pending.

The client clarified in CD01 that rankings must persist
between sessions, overriding the inherited no-storage rule
for leaderboard data.

LeaderboardStorage separates local persistence from ranking
logic and presentation. Each difficulty retains its own
top-five rankings using libGDX Preferences.

This supersedes ADR019. Automated persistence regression
tests passed. Manual verification across separate application
processes remains outstanding.

## ADR-024: Shared feeding target selection

Date: 9 December 2026.
Status: Implemented on the v1.7.1 development branch.

Separate preview and execution calculations were rejected
because independently maintained rules could diverge.
FeedingTargets now provides the same target selection
for Oats, Bread, Golden Corn and their previews.

The helper does not consume items or feed targets.
Existing distance limits, selection order and tie rules
are retained. Regression tests verify preview consistency.

## ADR-025: Progressive interactive onboarding

The original shorter tutorial was expanded into seven
demonstrated skills rather than adding more static text.
Training uses actual selection, movement, feeding,
collection and resupply mechanics.

Both Q and E must be demonstrated. Directional indicators
and live key feedback guide the player. The tutorial can
still be skipped.

The trade-off is additional GameScreen integration logic.
Independent evaluation of these improvements remains pending.

Implementation evidence: [69f0e9e](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/69f0e9e65411bc2ee573be65771fafb6258e555d).

## Intermittent weather decision — 10 December 2026

Five persistent clouds were rejected after developer playtesting
identified excessive visual obstruction. One intermittent,
translucent cloud was selected instead. An opening grace period
and coordinated activation protect early gameplay readability.
Independent user validation remains pending.
