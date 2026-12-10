# Implementation report

## Implemented product

The v1.7 development candidate extends the inherited Java/libGDX game with five starting item types, five additional collectible types, five hidden events, timed effects, scoring, achievements and persistent difficulty-specific top-five leaderboards. Additional features include stamina, non-injurious composure pressure, boss geese, tactical radar and audio controls.

The inherited game structure was retained where practical. Dedicated scoring, round outcome, leaderboard storage and gameplay balance components support maintainability and deterministic testing.

The candidate also provides optional onboarding, tactical
resupply, obstacle-aware goose navigation, player animation
and expanded radar feedback. Hard mode was completed during
developer testing.

## Outstanding requirements

- FR_TOKENS: optional token-based purchasing (Could priority) is not implemented. It remains a documented scope limitation.
- FR_PICKUP_ITEMS: final acceptance of random placement remains pending.
- QR_EXTENSIBLE: adding an item still requires catalogue registration.
- QR_NEWBIE and QR_WINNABLE: independent user evaluation is outstanding.
- QR_PLATFORM: automated builds pass on three operating systems; full graphical verification remains incomplete.
- FR_LEADERBOARD: Automated tests and developer macOS relaunch checks pass; independent acceptance remains outstanding.
- QR_LICENSING: outstanding redistribution obligations are recorded in issue #22.

## Third-party software and assets

The game uses libGDX, LWJGL, FreeType, OpenAL, JLayer and JOrbis. Inherited artwork, fonts and audio are documented alongside newly generated item icons and background music. AI assistance was used during development and asset generation.

Licence notices and provenance records are maintained in the repository. Remaining font, asset and native-library distribution obligations prevent a claim of complete licensing compliance.

## Deliverables and evidence

- [Versioned candidate source](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/2f2f103)
- [Source code](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2)
- [Published evaluation baseline v1.7.0](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/GoosePatrol-1.7.0.jar)
- [Asset and dependency records](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/main/docs/licensing)
- [Development history](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/main/docs/planning/development-history)

The separate v1.7.1 candidate adds seven-stage training, shared feeding previews, a 53.6% larger campus, spatial events and an optional secret garden. All 723 local tests passed; candidate CI passed at `857ee81`; independent retesting remains pending.

## v1.7.2 implementation refinement

Implemented intermittent dynamic weather using PersistentWeather,
procedural cloud rendering and active-round timing.
The original spatial rain hazard remains separate from ambient
weather. Nine dedicated regression tests were added.
Initial candidate verification recorded 732 passing core tests.

## Consolidated v1.7.2 verification

Executable: GoosePatrol-1.7.2.jar

SHA-256:
2457ab5fdb2761614e17e67b3bb6bcee0e67658fe92cb0422a689bd17984210f

Archive integrity and local website download checks passed.
v1.7.2 is published as a preview release; final acceptance remains outstanding.
