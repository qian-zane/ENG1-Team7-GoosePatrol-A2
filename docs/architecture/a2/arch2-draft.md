# Assessment 2 Software Architecture

Project: Goose Patrol
Team: Team 7 (Nuketown)
Version: 3.3
Status: Draft for team review

## 1. Architectural context

The Assessment 2 implementation extends the inherited
Team N architecture while retaining the Java and libGDX
technology stack.

The original architecture is preserved in Arch1.pdf.

The extended design separates gameplay rules, world
management, scoring, player feedback and application
navigation where practical.

## 2. System decomposition

The main architectural responsibilities are:

- Application and screen management.
- Player movement and composure state.
- World boundaries and collision detection.
- Goose behaviour and wave management.
- Inventory and collectible management.
- Temporary effects and hidden events.
- Round outcomes, scoring and achievements.
- Difficulty-specific leaderboard management.
- User interface and audio feedback.

The module map records implementation references
and the current development status.

## 3. Structural design

See the class and component diagrams in the rendered architecture evidence.

The structural view identifies the principal classes,
their responsibilities and relevant dependencies.

Independent gameplay components support deterministic
testing without requiring the complete graphical game.

## 4. Behavioural design

See diagrams/activity.mmd and rendered/activity.svg.

A round begins in a paused state.

During active gameplay, player movement, inventory
actions, effects, goose behaviour and the timer are
updated.

Round outcome evaluation determines whether gameplay
continues or transitions to the end screen.

## 5. Scoring and result processing

See diagrams/scoring-sequence.mmd and
rendered/scoring-sequence.svg.

Round statistics provide the inputs for score
calculation and achievement evaluation.

The result is presented through the end screen.

Qualifying scores may be submitted to the leaderboard
associated with the selected difficulty.

## 6. Architectural decisions

The design decision register records the rationale
for retaining inherited components and introducing
additional modules.

Key considerations include testability, separation
of responsibilities, compatibility, privacy and
implementation complexity.

## 7. Requirements traceability

The architecture traceability matrix links the
principal design components to relevant requirements.

Implementation and verification evidence is recorded
separately in the requirements traceability matrix.

## 8. Known limitations

GameScreen remains a substantial integration component.

Further decomposition may improve maintainability,
but changes must be balanced against regression risk.

Difficulty-specific top-five leaderboards and nickname submission are implemented. Rankings are stored in memory for the current application session. Privacy and persistence requirements remain subject to client clarification.

Architecture diagrams require final source-level
validation before submission.

## Supporting evidence

- module-map.csv
- module-interfaces.md
- architecture-traceability.csv
- design-decisions.md
- version-history.md
- diagrams/
- rendered/


### 2026-12-07 gameplay update

Geese and GooseWaveManager support boss configuration. GoosePressure and GooseCharge support independent attack behaviour. TacticalOverlay renders feeding progress.

Implementation commit: `1ebaab6e11d83c0e94d860d4fe45877e2de9907b`.

See `docs/planning/development-history/2026-12-07-boss-goose.md`.

## Evaluation baseline architecture

GameTimer tracks active elapsed time separately from the
remaining round duration. RoundResult carries the elapsed
duration to EndScreen.

GooseWaveManager configures a boss for the final wave.
Geese supports configurable feeding requirements and boss state.
GoosePressure and GooseCharge apply boss-specific pressure.
PlayerVitals accepts independently timed goose pressure.
TacticalOverlay renders feeding progress and boss identification.
GameScreen maintains camera aspect ratio during resizing.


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

Integration tests exercise screen transitions, gameplay state, inventory interaction and resource lifecycle. No architectural changes were introduced by PR #52.


## 2026-12-08 — Leaderboard update

LeaderboardStorage uses libGDX Preferences. Persistent local storage supersedes the session-only design.


### 2026-12-08 gameplay balance update

GameplayBalance centralises resource and targeting configuration. TacticalOverlay, InventoryView and StatusPanel provide revised visual feedback.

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
