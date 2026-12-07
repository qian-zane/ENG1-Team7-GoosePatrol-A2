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


Cozy World Kit permits game use, but public redistribution of raw assets remains unresolved. 
Ranitaya uses CC BY 4.0, which permits redistribution with attribution. 
Applicable LGPL obligations still require verification.

The asset register records inherited and newly generated
assets, provenance and outstanding licence checks.

Supporting evidence:
https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/main/docs/licensing
Original asset sources:
Cozy World Kit: https://vibeforge.itch.io/cozy-world-kit-free
Ranitaya: https://ranitaya-studios.itch.io/ranitayas-city-essential