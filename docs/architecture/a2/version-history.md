# Architecture Version History

| Version | Assessment | Description | Status |
|---|---|---|---|
| 1.0 | A1 | Original architecture including player damage | Inherited |
| 2.0 | A1 | Removed damage and clarified pause and counters | Inherited |
| 2.2 | A1 | Added requirements traceability | Inherited baseline |
| 3.0-draft | A2 | Proposed collectible, scoring, achievement and leaderboard systems | Draft |

Original Assessment 1 architecture documents remain unchanged.

The final A2 architecture must reflect the actual implemented
classes, relationships and gameplay behaviour.

## Version 3.1 development snapshot

Date: 4 December 2026

Source baseline: d7f3241

- Implemented scoring and achievement systems.
- Implemented in-memory leaderboard data management.
- Integrated round result calculation with EndScreen.
- Introduced WorldBounds and SpawnPositionFinder.
- Updated map and collision validation.
- Retained proposed status for unimplemented features.

Status: Development snapshot; final team review pending.

## v1.7.2 development candidate

Added the round-owned PersistentWeather component and coordinated
its lifecycle with GameScreen and CampusEventZones.
