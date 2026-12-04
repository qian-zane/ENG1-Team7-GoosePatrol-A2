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
| ADR002 | Spawn infrastructure implemented; collectible integration pending | PR #36 |
| ADR003 | Further inventory extension pending | Issues #8–10 |
| ADR004 | Scoring implemented independently of rendering | PR #30, #32 |
| ADR005 | Achievement evaluation implemented | PR #30, #32 |
| ADR006 | In-memory leaderboard backend implemented; UI and privacy pending | PR #30, #34 |
| ADR007 | Gameplay-time event redesign pending | Issues #11–12 |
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
