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
