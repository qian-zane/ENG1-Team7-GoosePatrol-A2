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

The PR 48 evaluation candidate passed 398 automated tests.
Its executable JAR was built and archive integrity verified.
Detailed verification evidence is provided in Test2.

## Incomplete requirements

- FR_PICKUP_ITEMS: random placement remains unverified.
- FR_TOKENS: dedicated implementation outstanding.
- FR_BOSS: implemented in PR 48; formal acceptance pending.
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


### Latest verified development baseline (8 December 2026)

- Integrated baseline: `48b084d` (PR #52).
- Java 17 regression: 531 tests passed, with zero failures,
  errors or skipped tests.
- JaCoCo line coverage: 88.42%.
- Instruction coverage: 87.90%.
- Branch coverage: 76.22%.
- Five PR CI checks passed, including automated verification
  on Windows, macOS and Linux.
- Executable JAR integrity checks passed.
- Post-merge deployment and independent graphical runtime
  verification remain subject to confirmation.
- Asset licensing and independent user evaluation remain open.

These results supersede earlier verification snapshots for
the current development baseline. Historical results remain
valid for their respective versions.

The latest verification covers boss geese, feeding progress, active round playtime, item extensibility and independent goose pressure mechanics.


## 2026-12-08 — Leaderboard update

Implemented local storage, restoration and save failure handling.


### 2026-12-08 gameplay balance update

Implemented difficulty-specific stock, casting validation, effect refresh safeguards, feeding limits and improved gameplay feedback.

Evidence: `docs/planning/development-history/2026-12-08-gameplay-balance.md`.


### 2026-12-08 version management

The intended current evaluation baseline is v1.6.0.
Earlier version references describe historical builds.
Release-specific verification and independent evaluation
must be recorded against the actual version tested.

Evidence: `docs/planning/development-history/2026-12-08-version-management.md`.


### 2026-12-08 maintenance reconciliation

Current game baseline: v1.6.0.
PR55 implements persistent local rankings under CD01.
PR56 provides balancing and interface improvements.
CI configuration and requirement/architecture traceability
have been updated. Licensing, independent evaluation and
final acceptance remain open.

Evidence: `docs/planning/development-history/2026-12-08-ci-traceability.md`.


### 2026-12-08 licensing evidence update

Asset provenance and runtime dependency metadata were
reviewed against Git history, local licences and Maven POMs.
The actual bundled font is VCR OSD Mono.
Website attribution and the asset register were updated.

QR_LICENSING remains partially verified. Outstanding
distribution obligations are recorded under issue #22.

Evidence: `docs/licensing/` and
`docs/planning/development-history/2026-12-08-licensing-review.md`.
