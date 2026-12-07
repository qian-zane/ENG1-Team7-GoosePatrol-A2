# Assessment 2 Implementation Report

Project: Goose Patrol
Team: Team 7 (Nuketown)
Status: Draft for team review

## Implementation

The inherited Java/libGDX application has been extended
with five starting item types, five collectible item types,
five hidden event types, temporary effects, composure,
stamina, goose pressure behaviours, three difficulty
settings, scoring, achievements and session-only top-five
leaderboards.

Additional changes include collision-aware movement,
expanded inventory, menus, tactical radar and audio controls.

PR39 integrates these changes, including the corrective
non-violence design from PR40.

The evaluation candidate passed 381 automated tests.
Its executable JAR was built and archive integrity verified.
Detailed verification evidence is provided in Test2.

## Incomplete requirements

- FR_PICKUP_ITEMS: random placement remains unverified.
- FR_BOSS and FR_TOKENS: dedicated implementation outstanding.
- QR_EXTENSIBLE: catalogue registration requires existing code changes.
- QR_NEWBIE and QR_WINNABLE: independent evaluation pending.
- QR_NO_DATA: leaderboard privacy interpretation pending.
- QR_LICENSING: final redistribution obligations unresolved.

## Third-party software and assets

Inherited dependencies include libGDX, LWJGL, JLayer
and JOrbis. Existing attribution and licence notices
are retained.

The executable contains nine licence files. This does
not establish complete redistribution compliance.

Cozy World Kit redistribution permissions, Ranitaya
asset terms and applicable LGPL obligations require
final verification.

The asset register records inherited and newly generated
assets, provenance and outstanding licence checks.

Supporting evidence:
https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/main/docs/licensing


### 2026-12-07 gameplay update

Boss implementation, attack behaviour and rendering changes are recorded in the development history.

Implementation commit: `1ebaab6e11d83c0e94d860d4fe45877e2de9907b`.

See `docs/planning/development-history/2026-12-07-boss-goose.md`.

## Final-wave boss and gameplay refinement

PR 47 introduces active round playtime.
PR 48 introduces configurable boss geese, feeding indicators,
independent pressure timing, stronger boss pressure,
movement balancing and camera aspect-ratio correction.

Existing movement, feeding and wave systems are reused.
The implementation includes automated regression tests.
Detailed changes and development iterations are retained
in the development-history directory.

Golden Corn retains its existing three-feed behaviour.
Boss-specific item interactions require targeted verification.
