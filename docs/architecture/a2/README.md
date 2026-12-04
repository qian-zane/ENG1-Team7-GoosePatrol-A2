# Assessment 2 Architecture

Project: Goose Patrol
Team: Team 7 (Nuketown)
Version: 3.1 development snapshot
Date: 4 December 2026

## Inherited architecture

The original Team 2 architecture is retained without
modification in [Arch1.pdf](../../assessment1/Arch1.pdf).

## Architecture documentation

| Document | Purpose |
|---|---|
| [Design decisions](design-decisions.md) | Architecture changes and rationale |
| [Module map](module-map.csv) | System responsibilities and implementation status |
| [Module interfaces](module-interfaces.md) | Implemented and proposed interfaces |
| [Architecture traceability](architecture-traceability.csv) | Requirements and verification evidence |
| [Version history](version-history.md) | Architecture evolution |
| [Map design](map-design.md) | Boundaries, collision and spawn infrastructure |
| [Leaderboard handover](leaderboard-handover.md) | Leaderboard integration contract |

## Diagram sources

- [Component diagram](diagrams/component.mmd)
- [Class diagram](diagrams/class.mmd)
- [Activity diagram](diagrams/activity.mmd)
- [Scoring sequence diagram](diagrams/scoring-sequence.mmd)

The diagrams describe the current implementation.
They must be reviewed and rendered before the final
architecture document is produced.

## Design approach

The A2 architecture extends the inherited implementation
rather than replacing it.

New scoring and map validation responsibilities are
separated from rendering to improve testability,
maintainability and integration.

## Outstanding work

- Collectible and expanded inventory integration.
- Additional item and hidden event implementations.
- Leaderboard user interface and privacy decisions.
- Architecture review following feature integration.
- Diagram rendering and final Arch2.pdf production.
- Team review and approval.

This directory contains development evidence rather than
the final assessment submission.
