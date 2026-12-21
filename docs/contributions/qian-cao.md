# Assessment 2 Contribution Record

Contributor: Qian Cao
Team: Team 7 (Nuketown)
Last updated: 21 December 2026

## Final contribution and engineering decision summary

Evidence reviewed: 16 December 2026.

This summary indexes recorded work associated with Qian Cao.
It distinguishes engineering rationale from proof of original
idea ownership. AI-assisted development was used throughout.
Historical entries below retain the status at their original
checkpoint and must not be read as current project status.

### Decision, implementation and verification evidence

| Area | Problem | Decision and rationale | Git evidence | Outcome and limitation |
|---|---|---|---|---|
| Requirements compliance | Physical damage conflicted with inherited non-violence requirements. | Replace injury with non-contact composure pressure while retaining challenge. | [a4ef530](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/a4ef530), [cdd9064](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/cdd9064), [f18db5b](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/f18db5b), [590d3a2](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/590d3a2) | Corrective design and regression evidence; CD07 records customer clarification. |
| Map and collision | Fixed boundaries and unsafe movement or spawn positions limited map expansion. | Use map-derived boundaries, collision-aware movement and validated spawn positions. | [70501e9](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/70501e9), [02da7ab](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/02da7ab), [83be41b](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/83be41b) | 29 additional map tests and eight historical developer manual checks. |
| Boss and difficulty | A distinct final-wave challenge was needed without simply adding more geese. | Introduce difficulty-dependent boss feeding, visible progress and independent pressure. | [1ebaab6](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/1ebaab6), [c942f55](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/c942f55), [dece4b7](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/dece4b7) | 398-test checkpoint; compilation and changed-cooldown test problems recorded. |
| Inventory and extensibility | Additional items required consistent selection, timing and resource handling. | Extend shared item abstractions, centralise metadata and test boundary conditions. | [3e6cbc3](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/3e6cbc3), [c9d7305](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/c9d7305), [dece4b7](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/dece4b7) | Regression evidence retained; complete one-class extensibility not established. |
| Persistent leaderboard | Session-only rankings did not satisfy clarified persistence requirements. | Store local nicknames and scores rather than introduce online accounts. | [c5d0d07](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/c5d0d07), [7ef9836](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/7ef9836) | 541-test checkpoint includes nine persistence and failure-handling tests. |
| Onboarding and feedback | Developer observations and participant feedback identified unclear controls and guidance. | Expand interactive training, targeting feedback and inventory descriptions. | [85f93e1](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/85f93e1), [f4653bd](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/f4653bd), [243a314](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/243a314), [69f0e9e](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/69f0e9e) | 672-test checkpoint; independent retesting remains outstanding. |
| Supply visibility | Participants reported obstruction around the supply station. | Unify placement logic and move the label below the crate while retaining progress interaction. | [0f0dac7](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/0f0dac7) | Developer visual verification and 732 passing regression tests. |
| Weather design | An initial multi-cloud prototype obstructed gameplay. | Select one intermittent moving cloud with an opening grace period. | [91b35bd](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/91b35bd), [da29865](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/da29865) | Nine additional weather tests; developer review, not independent evaluation. |
| Testing strategy | Isolated unit tests did not adequately exercise integrated gameplay and UI state. | Expand boundary, lifecycle, integration and regression tests using mocks where appropriate. | [301174e](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/301174e), [0611482](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/0611482), [6413690](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/6413690), [7e3cbcc](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/7e3cbcc) | Historical coverage progression retained; mocked rendering does not prove visual usability. |
| Regression failure analysis | Two tests expected obsolete tooltip and aiming-warning text. | Review intended interface changes and update the corresponding assertions. | [1dc0b1b](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/1dc0b1b) | 645-test regression subsequently passed without deleting the failing tests. |
| Cross-platform CI | Hosted ARM64 macOS jobs were cancelled before runner allocation. | Use an Intel macOS runner while retaining Windows and Ubuntu checks. | [48f8a3d](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/48f8a3d), [787f5f6](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/787f5f6), [bdacb72](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/bdacb72) | All three automated platform checks passed; graphical verification remains distinct. |
| Release integrity | The website-built executable differed from the published release artifact. | Deploy the verified release JAR and enforce checksum validation. | [4431bf8](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/4431bf8), [0fa8397](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/0fa8397) | Published release and website download verified byte-identical. |
| Screenshot and asset quality | Developer screenshots were inverted and legacy branding remained. | Correct capture orientation, derive application icons and replace flap audio. | [eb9d96c](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/eb9d96c), [801b98b](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/801b98b) | Rebuilt candidate verified; developer interactive acceptance recorded. |
| Licensing investigation | Native dependency source correspondence and replacement procedures required review. | Archive licences, release-specific source and build configuration; document replacement. | [84759af](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/84759af), [f5d432e](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/f5d432e), [ba935b3](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/ba935b3) | External native loading verified; independent build failed; full compliance not asserted. |
| Final delivery | Reports, verification evidence and presentation metrics needed reconciliation. | Maintain a consistent candidate baseline and preserve historical evidence. | [66d432a](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/66d432a), [b5e5445](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/b5e5445), [a6fd204](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/a6fd204) | Nine report previews and candidate delivery tooling prepared. |

### Current project-level verification

Figures from the 19 December 2026 checkpoint.

- Java 17 regression: 732 tests passed.
- Line coverage: 91.51%; branch coverage: 76.89%.
- Automated Windows, Intel macOS and Ubuntu checks passed.
- All 18 manual acceptance cases were developer-reported as passed.
- Seven questionnaires from participants in other ENG1 teams are available.
- Candidate v1.7.4 is distinct from published v1.7.3.

These are project-level outcomes, not exclusive individual
authorship claims or measures of individual effort.

### Assessment relevance

| Assessment area | Contribution evidence |
|---|---|
| Website | Deployment, evidence navigation and artifact integrity |
| Change2 | Requirements, architectural decisions, planning and risk mitigation |
| Impl2 | Gameplay implementation, defect correction and dependency review |
| Test2 | Test design, failure analysis, regression and acceptance evidence |
| Eval2 | Evaluation support and feedback-driven changes |
| CI2 | Build automation, platform diagnosis and controlled release |
| Presentation | Slide preparation and verification evidence |

Confidential peer assessment is submitted separately.
Individual attribution and the AI-use declaration require
contributor review. This summary does not claim exclusive
ownership of ideas or team deliverables.

## Historical development and contribution records

## Contributions to date

| Area | Contribution | Evidence |
|---|---|---|
| CI | Automated build, testing and coverage infrastructure | PR #1 |
| Website | Inherited website extension and automated deployment | PR #2 |
| Requirements | Initial requirements register and traceability | PR #3 |
| Architecture | Initial A2 architecture decisions and interfaces | PR #4 |
| Implementation | Scoring, achievements and leaderboard backend | PR #30 |
| Planning | Integration baseline and progress review | PR #31 |
| Testing | Additional boundary and integration tests | PR #32 |
| Documentation | Planning, CI and change report drafts | PR #33 |
| Traceability | Actual test evidence and leaderboard handover | PR #34 |
| Manual testing | Fifteen manual acceptance test cases | docs/testing/manual/2026-12-04.md |

## Development evidence

- 37 additional automated tests beyond the inherited
  seven-test baseline.
- 44 automated tests passing at the recorded baseline.
- 15 manual acceptance tests reported as passing.
- Scoring line coverage: 96.43%.
- Achievement line coverage: 100%.
- Leaderboard line coverage: 96.15%.

## Coordination

Established GitHub issues, milestones and proposed
task allocations.

Prepared initial documentation and integration interfaces
for subsequent team development.

## Remaining responsibilities

- Support final scoring and achievement integration.
- Coordinate leaderboard UI integration.
- Maintain CI and website infrastructure.
- Update planning and change documentation.
- Participate in user evaluation.
- Support final integration and submission.

This record describes contributions to date and does
not claim exclusive ownership of team deliverables
or determine individual assessment marks.

## Additional map and collision development

Date: 4 December 2026
Contributor: Qian Cao (qian-zane)
Related issue: #18

- Implemented dynamic world boundary management.
- Integrated map-derived movement and camera constraints.
- Implemented random pickup position selection.
- Added world boundary and spawn position tests.
- Strengthened collision-layer validation.
- Added collision regression tests.
- Documented map architecture and integration interfaces.

This work extends the inherited map implementation.
Final integration and team review remain outstanding.

### Map verification

- Added 29 automated map and collision tests.
- All 73 automated tests passed.
- Completed eight manual map regression tests.
- Analysed all 24 collision rectangles.
- Verified reachability of 79,731 sampled
  collision-free player positions.
- Documented limitations and integration requirements.

## Architecture development

Date: 4 December 2026
Contributor: Qian Cao (qian-zane)
Related issue: #25

- Reviewed inherited and extended Java architecture.
- Updated the 14-module architecture register.
- Updated architecture decisions and implementation status.
- Documented implemented module interfaces.
- Prepared component, class, activity and sequence diagrams.
- Established architecture-to-requirement traceability.
- Created an architecture documentation index.

AI-assisted drafting and implementation support were used.
The contributor is responsible for reviewing and verifying
the resulting changes.

Final diagram validation, integration and team review
remain outstanding.

### Extended inventory selection

- Contributor: Qian Cao (qian-zane).
- Added cyclic inventory selection and tenth-slot support.
- Preserved existing item consumption and selection behaviour.
- Added nine automated regression tests.
- Recorded 82 passing automated tests with no failures.
- Inventory line coverage: 90.91%.
- Inventory branch coverage: 80.00%.
- AI-assisted implementation and test development.
- Full expanded-inventory integration remains pending.

## Expanded item system development

- Expanded starting inventory and additional item behaviours.
- Temporary effect duration and pause handling.
- Periodic feeding zone and target limits.
- Collision-aware collectible placement and collection.
- Shared item metadata and texture management.
- Visual inventory, hover descriptions and input isolation.
- Automated gameplay and collectible regression tests.

Final integration, graphical verification and test evidence
will be recorded after successful validation.

### Gameplay evidence tooling

- Implemented timestamped gameplay screenshot capture.
- Established a repository structure for selected UI evidence.
- Documented the distinction between developer observations
  and formal user evaluation.

### Movement and collision refinement

- Introduced reusable collision-checked movement.
- Integrated the resolver into player and goose movement.
- Changed sprint stamina accounting to use actual movement.
- Added directional attack rendering and regression tests.

### Hidden events and leaderboard

- Implemented session-only leaderboard interaction.
- Distinguished timeout and health-depletion outcomes.
- Extended the inherited hidden-event system.
- Unified temporary effects with gameplay-time management.
- Added healing and goose speed effects.
- Extended achievements with secret duck discovery.
- Added event notifications and regression tests.
- Improved automated test evidence collection.

## Extended gameplay and integration

Contributor: Qian Cao (qian-zane)
Date: 4 December 2026
Integration evidence: Draft PR #39

- Expanded starting inventory and collectible item systems.
- Implemented temporary effects and area-based item behaviour.
- Added health, stamina, sprinting and goose attack mechanics.
- Added normal and charging goose behaviour.
- Integrated five hidden events and secret duck achievements.
- Added difficulty selection and separate session leaderboards.
- Extended main menu, pause menu and audio settings.
- Added tactical radar and gameplay feedback.
- Improved collision-safe movement and directional controls.
- Expanded automated regression and boundary testing.
- Integrated tested round outcome logic into gameplay.
- Updated requirements traceability and asset documentation.

The changes remain subject to team review, CI verification,
final manual regression testing and formal user evaluation.
AI-assisted development and documentation support were used.

## Integrated verification checkpoint

Date: 4 December 2026
Contributor: Qian Cao (qian-zane)

- Recorded 361 passing Java automated tests across
  42 test suites.
- Recorded zero test failures, errors or skipped tests.
- Recorded 28.34% overall line coverage.
- Verified six website packaging tests.
- Generated a test-suite results register.
- Audited implementation and test references in
  the 47-row requirements traceability matrix.
- Updated the integrated architecture class view.
- Reviewed report readiness and outstanding compliance work.

Evidence:
- PR #39.
- Commit fa91ef0.
- Commit 2140bee.
- docs/testing/history/2026-12-04_16-06-24.md.
- docs/testing/automated/suite-results.csv.

These results describe a development checkpoint,
not completed formal user evaluation or final acceptance.


## 2026-12-07: Boss geese and gameplay balancing

Developer: Qian Cao (qian-zane)

Implementation commit: 1ebaab6e11d83c0e94d860d4fe45877e2de9907b

### Implemented changes

- Added a larger boss goose to the final wave.
- Boss feeding requirements: Easy 6, Normal 10, Hard 15.
- Preserved the three-feed requirement for ordinary geese.
- Added feeding progress indicators for all geese.
- Added a distinctive boss label and gold border.
- Adjusted goose movement multipliers to 0.90, 1.10 and 1.35.
- Corrected world camera aspect ratio during resizing and fullscreen.
- Replaced shared goose pressure immunity with independent attack timing.
- Enabled cumulative pressure from multiple geese.
- Increased boss approach pressure by 50%.
- Increased boss charge pressure by 100%.
- Enabled boss charging behaviour.
- Added cumulative CALM loss feedback.

### Design rationale

The boss provides a distinct final-wave challenge without increasing
the number of geese in the wave. Feeding indicators communicate
progress. Independent attacks make surrounding geese meaningful.
Camera resizing preserves world-space proportions.

### Development iterations

The first boss overlay patch accidentally removed two Java
statements, causing compilation errors. Both were restored.
Normal goose indicators were subsequently added following
developer feedback.

The original global pressure cooldown test failed after the
intentional behaviour change. It was replaced with tests for
independent attacks, while existing PlayerVitals cooldown
tests were retained.

### Verification

- Java 17 clean test and build: successful.
- Automated tests: 398 passed, 0 failures, 0 errors, 0 skipped.
- Developer-reported macOS gameplay checks: successful.
- Fullscreen aspect ratio correction: developer-confirmed.
- Feeding indicators, movement and stacked pressure:
  developer-confirmed.
- Independent user evaluation remains outstanding.
- Windows and Linux graphical verification remains outstanding.

### Remaining considerations

Boss feeding counts and pressure multipliers are proposed
balancing parameters, not confirmed client decisions.
Formal user evaluation is needed to assess accessibility
and difficulty.

Golden Corn retains its existing three-feed behaviour.
Boss-specific item interactions and final-wave integration
require further targeted verification.

Implementation and documentation were AI-assisted and
executed and reviewed by Qian Cao.

## 2026-12-07 integrated gameplay and evidence update

Gameplay baseline: `442c5b69434f9f1975c2c854f96a2297be3b065e`.

Qian Cao implemented active round timing, boss configuration,
feeding indicators, movement balancing, camera correction
and independent goose pressure changes through PRs 47 and 48.

Implementation and documentation were AI-assisted.
Developer testing and automated regression evidence are recorded.
Independent evaluation is not claimed as an individual contribution
until the relevant work has actually been completed.


## Second quality improvement batch

### Implementation
- Centralised boss feeding requirements in Difficulty.
- Added an optional metadata extension hook to Item.
- Preserved existing catalogue behaviour and gameplay settings.
- Prevented integer overflow in item quantities.
- Added six targeted extension and integration tests.

### Actual verification
- Java 17 clean build.
- Tests: 411
- Failures: 0
- Errors: 0
- Skipped: 0
- Development release checks passed.
- JAR SHA-256: `63d05aee6f66ae51b0b254a088a441c8001650cf5bb29cf602dbda7c51b00825`

### Coverage
- INSTRUCTION: 28.83%
- BRANCH: 30.93%
- LINE: 29.96%
- COMPLEXITY: 32.48%
- METHOD: 44.35%
- CLASS: 63.53%

### Limitations
- Metadata extensibility improved; complete one-class integration
  across icons, pickups and rendering is not yet demonstrated.
- Graphical runtime integration and independent evaluation remain pending.
- Licensing findings remain unresolved.
- AI-assisted implementation executed locally by Qian Cao.
- Remote CI and peer review remain pending.

## 7 December 2026 - Coverage improvements
- Expanded automated movement, keyboard and UI scaling tests.
- Diagnosed and corrected directional-key test failures.
- Verified 441 passing tests under Java 17.
- Recorded coverage metrics and verification limitations.
- Preserved existing gameplay behaviour.
- AI-assisted implementation and local verification.


## 2026-12-07: Consolidated quality verification

# Consolidated quality verification

- Verification time: 2026-12-07T23:55:51.683222+00:00
- Parent commit: `a9ad9e2ee915dc71a8c558148a5029caf8944b35`
- Environment: local Java 17 build.
- Automated tests: 441
- Failures: 0
- Errors: 0
- Skipped: 0

## Coverage

- INSTRUCTION: 31.36%
- BRANCH: 33.20%
- LINE: 33.15%
- COMPLEXITY: 34.80%
- METHOD: 49.08%
- CLASS: 64.71%

## Release evidence

- JAR size: 22642596 bytes
- Local JAR SHA-256: `63d05aee6f66ae51b0b254a088a441c8001650cf5bb29cf602dbda7c51b00825`
- Development release checks passed.
- JAR archive integrity and executable entry point checked.
- Requirement identifier audit executed.

## Changes

- Corrected outdated FR_BOSS implementation traceability.
- Preserved inherited A1 requirement statuses.
- Added executable JAR entry-point validation.
- Added detection of skipped automated tests.
- Consolidated movement, keyboard and UI scaling test evidence.

## Limitations

- Local build evidence does not establish website deployment.
- Automated coverage does not establish graphical usability.
- Independent user evaluation remains pending.
- Formal requirement acceptance and licensing review remain pending.
- No final assessment report is approved by this record.
- AI-assisted development; local verification performed by Qian Cao.


# UI and lifecycle coverage improvements

Verified: 2026-12-07T23:59:54.624928+00:00

## Automated verification

- tests: 460
- failures: 0
- errors: 0
- skipped: 0

## Overall coverage

- INSTRUCTION: 38.84%
- BRANCH: 39.18%
- LINE: 41.53%
- COMPLEXITY: 40.72%
- METHOD: 57.49%
- CLASS: 71.76%

## Targeted modules

- CoreMain: 65.57%
- EndScreen: 53.55%
- GameAudio: 97.96%
- HUD: 91.67%

## Scope and limitations

- Added 19 audio, HUD and screen lifecycle tests.
- Production gameplay remains unchanged.
- Mocked rendering verifies interactions, not visual appearance.
- Local verification passed; remote platform checks pending.
- AI-assisted development and local verification by Qian Cao.


## 2026-12-08 — Gameplay feedback verification

- Added automated inventory interaction, tooltip and feeding-progress tests.
- Corrected Mockito nested stubbing and duplicate drawing expectations.
- Full Java 17 regression: 484 tests passed, zero failures, errors or skips.
- JaCoCo instruction coverage: 60.77%.
- Branch coverage: 53.68%.
- Line coverage: 60.79%.
- Method coverage: 72.28%.
- Class coverage: 82.35%.
- Remaining major gap: GameScreen integration coverage.
- No production gameplay changes in this test batch.
- AI-assisted test development; executed and verified locally by Qian Cao.
- Remote CI and independent graphical verification remain pending.


## 2026-12-08 — Core gameplay integration verification

- Added 14 GameScreen integration tests.
- Verified initial paused state, active playtime, pause/resume,
  focus loss, radar toggling, resize behaviour, wave progression,
  victory, timeout and pause-menu navigation.
- Full Java 17 regression: 498 tests passed.
- Zero failures, errors or skipped tests.
- Instruction coverage: 76.54%.
- Branch coverage: 66.05%.
- Line coverage: 77.11%.
- Complexity coverage: 61.20%.
- Method coverage: 79.47%.
- Class coverage: 87.06%.
- GameScreen line coverage: 78.09%.
- No production gameplay changes.
- Graphics and selected collaborators mocked.
- AI-assisted development, locally executed by Qian Cao.
- Latest remote CI verification remains pending.
- Independent user evaluation and real graphical testing
  remain separate verification activities.


## 2026-12-08: Result screen and status verification

- Added 12 automated regression tests.
- Verified nickname submission, cancellation, length limits,
  backspace, duplicate submission prevention and input restoration.
- Verified status indicators, wave counters, timed effects
  and targeted feeding behaviour.
- Java 17: 510 tests passed; zero failures, errors or skips.
- Instruction coverage: 83.66%.
- Line coverage: 83.00%.
- Branch coverage: 69.69%.
- Method coverage: 84.60%.
- Class coverage: 89.41%.
- EndScreen line coverage: 95.08%.
- No production gameplay changes in this batch.
- UI tests use mocked rendering and do not replace manual
  graphical verification or independent user evaluation.
- AI-assisted test development executed by Qian Cao.


## Phase 8: Resource and inherited event verification

- Added seven tests covering fullscreen restoration,
  texture caching, fallback icons, resource disposal,
  and inherited hidden-event behaviour.
- Java 17 regression: 517 tests passed.
- Failures: 0; errors: 0; skipped: 0.
- Line coverage: 85.80%.
- Instruction coverage: 85.72%.
- Branch coverage: 71.41%.
- Method coverage: 87.68%.
- Class coverage: 92.94%.
- Executable JAR integrity and development checks passed.
- No production gameplay changes in this phase.
- Graphics resources were mocked where necessary.
- Licensing and independent user evaluation remain pending.
- AI-assisted test development; execution and repository
  integration performed by Qian Cao.


## Gameplay and menu integration expansion

- Automated tests: 531 passed; zero failures, errors or skips.
- Instruction coverage: 87.90%.
- Branch coverage: 76.22%.
- Line coverage: 88.42%.
- Complexity coverage: 71.36%.
- Method coverage: 88.50%.
- Class coverage: 92.94%.
- Added 14 gameplay and pause-menu integration tests.
- Verified locally using Java 17.
- No production gameplay changes in this batch.
- Qian Cao implemented and executed the tests with AI assistance.
- Mocked graphics tests do not replace graphical runtime verification
  or independent user evaluation.


## 8 December 2026 — Main menu keyboard navigation

- Identified inconsistent keyboard navigation between gameplay,
  the main menu and the pause menu during developer testing.
- Added W/S navigation to the main menu while retaining
  arrow-key and mouse controls.
- Updated the on-screen keyboard instructions.
- Preserved nickname input and existing pause-menu controls.
- Added automated keyboard navigation regression tests.
- Regression results: 532 tests passed,
  zero failures, errors or skipped tests.
- Developer reported successful manual verification on macOS.
- Independent participant evaluation remains pending.
- AI-assisted implementation and testing; executed and
  manually reviewed by Qian Cao.


## 2026-12-08 — Persistent leaderboards

### Customer clarification
- CD01: Leaderboards must persist across game sessions.
  This supersedes the inherited prohibition on storing data
  specifically for leaderboard functionality.
- CD07: Composure is an acceptable gameplay mechanic.
- CD08: Rounds may end before five minutes through victory
  or defeat, including composure depletion.

### Implementation
- Local persistent top-five rankings for each difficulty.
- Only player-selected nicknames and scores are stored.
- No network transmission or online account required.
- Rankings are restored when the application starts.
- Invalid stored entries are skipped.
- Failed saves restore the previous in-memory ranking.
- Updated player-facing storage information.

### Verification
- Java 17: 541 automated tests passed.
- Zero failures, errors or skipped tests.
- Nine additional persistence and failure-handling tests.
- Developer reported successful manual gameplay verification.
- Independent user evaluation and cross-platform graphical
  verification remain outstanding.
- Save failure handling is not a guarantee of atomic disk writes.

### Contribution
Qian Cao implemented and tested the changes with AI assistance.

## 2026-12-08: Gameplay balancing and UI refinement

Qian Cao implemented and reviewed difficulty-specific inventory,
targeting constraints, effect activation safeguards, feeding limits,
backpack balancing and iterative UI improvements.

The final clean build executed 555 tests with zero
failures, errors or skipped tests. Five UI acceptance checks were
reported as passed during developer playtesting.

Evidence: `docs/planning/development-history/2026-12-08-gameplay-balance.md`.

AI-assisted implementation and documentation; independent user
evaluation remains outstanding.


### 2026-12-08 version management

The intended current evaluation baseline is v1.6.0.
Earlier version references describe historical builds.
Release-specific verification and independent evaluation
must be recorded against the actual version tested.

Evidence: `docs/planning/development-history/2026-12-08-version-management.md`.

### 2026-12-08 website simplification

Removed the standalone website demonstration to prioritise
assessment deliverables and access to the actual game.
The Java game remains unchanged at v1.6.0.

Evidence: `docs/planning/development-history/2026-12-08-website-simplification.md`.


### 2026-12-08 maintenance reconciliation

Current game baseline: v1.6.0.
PR55 implements persistent local rankings under CD01.
PR56 provides balancing and interface improvements.
CI configuration and requirement/architecture traceability
have been updated. Licensing, independent evaluation and
final acceptance remain open.

Evidence: `docs/planning/development-history/2026-12-08-ci-traceability.md`.

### 2026-12-08: Asset provenance verification

- Compared inherited and current asset identities.
- Identified the actual bundled font and corrected its provenance.
- Reviewed historical asset-generation and attribution commits.
- Recorded outstanding redistribution and dependency obligations.
- Used AI assistance for evidence interpretation and documentation.


### 2026-12-08 licensing evidence update

Asset provenance and runtime dependency metadata were
reviewed against Git history, local licences and Maven POMs.
The actual bundled font is VCR OSD Mono.
Website attribution and the asset register were updated.

QR_LICENSING remains partially verified. Outstanding
distribution obligations are recorded under issue #22.

Evidence: `docs/licensing/` and
`docs/planning/development-history/2026-12-08-licensing-review.md`.


### 8 December 2026 — Report consolidation

- Consolidated eight A2 report drafts against v1.6.0.
- Reconciled requirements and verified traceability links.
- Updated architecture diagrams and risk evidence.
- Generated report previews and checked page counts.
- Preserved historical records and outstanding acceptance limitations.

AI assistance was used. Independent participant results
and final team approval remain outstanding.


## 8 December 2026 - v1.7 gameplay and verification

Contributor: Qian Cao (qian-zane).

- Implemented difficulty-specific waves and expanded round feedback.
- Added interactive onboarding, inventory grouping and tactical resupply.
- Implemented obstacle-aware navigation and performance refinements.
- Added player animation, radar improvements and performance diagnostics.
- Updated gameplay control documentation.
- Expanded targeted regression testing and archived raw test evidence.
- Completed developer Hard-mode gameplay acceptance.
- Verified final cross-platform CI results.

Final gameplay revision: ea45b81.
Integration evidence: PR63.
Regression result: 641 passing tests, zero failures, errors or skips.
Line coverage: 90.87%.
Branch coverage: 77.23%.

Implementation and documentation were AI-assisted.
Changes were executed and reviewed locally by Qian Cao.
Independent participant evaluation is not claimed as completed.

## 9 December 2026: Evaluation-driven improvements

Contributor: Qian Cao (qian-zane).

- Expanded the interactive tutorial from its previous
  shorter sequence to seven demonstrated skills.
- Added directional guidance, live key feedback and
  safe training target placement.
- Refined supply guidance, radar position and composure warnings.
- Introduced shared feeding target selection, prediction
  indicators, compact inventory descriptions and boss identification.
- Corrected same-frame selection and tutorial use restrictions.
- Added targeted regression tests and preserved raw evidence.
- Updated architecture decisions, diagrams and requirement traceability.
- Maintained a separate branch to preserve the evaluation baseline.

Implementation commits:
85f93e1, f4653bd, 374193e, 243a314, 1a0557d,
1dc0b1b and 69f0e9e.

Evidence commit: 7a9fab9.

Local verification: 672 tests passed; no failures, errors
or skips. Line coverage 90.19%; branch coverage 77.31%.

[Verification evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/7a9fab9/docs/testing/evidence/2026-12-09-v1.7.1).

AI assistance supported implementation, testing and documentation.
Qian Cao directed the changes, executed the local commands and
reviewed the reported test and visual results.
Independent participant retesting remains pending.

## 10 December 2026: Campus and hidden event expansion

Implemented and iteratively playtested the campus expansion,
secret garden challenge, spatial hidden events, event feedback,
road connectivity, supply station presentation and camera scale.

- Source commit: `23d5c62180adce67a348fb0c570ea4910f339635`
- Local regression results: 696 tests, zero failures,
  errors or skipped tests.
- Development record: [Campus and hidden events](../planning/development-history/2026-12-10-campus-and-hidden-events.md)
- Test evidence: [Checkpoint evidence](../testing/evidence/2026-12-10-campus-garden-checkpoint/)

AI-assisted development was used for implementation suggestions,
patch generation and documentation. Local execution, visual
review and acceptance were performed by the developer.

## 10 December 2026: Campus regression strengthening

Added 27 automated regression tests for the expanded campus,
secret garden, spatial events, reward handling and tutorial
integration.

- Tested source commit: `ab104551aa58970b75b517a2bfeac7d7cbd77ff5`
- Local result: 723 tests passed with no failures, errors or skips.
- Instruction coverage: 90.96%.
- Branch coverage: 77.12%.
- Line coverage: 91.27%.
- [Development record](../planning/development-history/2026-12-10-campus-regression.md)
- [Raw verification evidence](../testing/evidence/2026-12-10-campus-regression/)

AI assistance supported test generation and debugging.
The developer executed the tests and verified the results.

## 10 December 2026: Campus documentation consolidation

Updated architecture diagrams, module interfaces, requirements
traceability, candidate reports and website interaction guidance
to reflect the campus expansion and secret garden implementation.

- Linked the 723-test regression evidence.
- Regenerated and checked report previews.
- Verified candidate CI at `857ee81`.
- Preserved historical baseline and independent evaluation records.

[Development record](../planning/development-history/2026-12-10-campus-documentation.md)

AI assistance supported documentation updates and consistency checks.

## 10 December 2026: Candidate packaging and licensing

Corrected the candidate version to 1.7.1, verified executable
contents and startup, updated asset provenance, and added
Ranitaya CC BY 4.0 attribution.

- [Packaging evidence](../testing/evidence/2026-12-10-v1.7.1-package/summary.json)
- [Licensing review](../licensing/review-2026-12-10.md)

Outstanding licensing obligations remain documented.

## 10 December 2026 — Dynamic weather

Qian Cao executed and playtested successive weather prototypes,
identified visibility and opening-timing problems, and selected
the intermittent single-cloud design.

Implementation, regression tests and documentation were developed
with ChatGPT assistance.

- Implementation commit: `91b35bd`
- Initial evidence commit: `da29865`
- Initial verification: 732 passing core tests.
- [Development record](../evidence/v1.7.2/development-record.md)

## 11-16 December 2026: Final delivery preparation

Contributor: Qian Cao (qian-zane).

- Maintained release packaging and website artifact integrity.
- Integrated the supply station usability correction.
- Improved screenshot orientation, application branding and audio.
- Consolidated architecture diagrams and nine report previews.
- Maintained requirement traceability and asset provenance.
- Archived Java 17 regression and cross-platform CI evidence.
- Recorded 18 developer-reported manual acceptance checks.
- Consolidated assessed reports and candidate website evidence.
- Maintained historical development and contribution records.

### Selected evidence

| Commit | Contribution |
|---|---|
| 0f0dac7 | Supply station correction |
| eb9d96c | Screenshot, branding and audio improvements |
| 66d432a | Print architecture diagrams |
| 787f5f6 | Classified contribution and CI evidence |
| 84759af | OpenAL upstream source archive |
| bdacb72 | Java 17 verification evidence |
| cef0945 | Manual acceptance record |
| 1b72659 | Candidate evidence and website integration |
| a3d4c38 | Assessed report consistency |

The integrated candidate recorded 732 passing tests,
91.57% line coverage and 76.93% branch coverage on
16 December 2026 (91.51% and 76.89% on 19 December).
These are project-level results, not a claim that every
test or every line of code was authored by this contributor.

AI assistance supported implementation, debugging,
test generation, documentation and engineering scripts.
Independent acceptance, team approval and unresolved
licensing obligations are not claimed as completed.

## 19 December — integration and delivery preparation

- [Strengthen A2 engineering documentation and verification evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/fa8857df7ee736f6c24c7d3ea61860fd0aea4d02)
- [Fix inverted gameplay screenshots and add collapsible responsive gallery](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/f12e16ef52d4421849b04fe1581f3ee3c6722505)
- [Merge published gallery correction while preserving A2 engineering evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/4a98b1a25ce8ad0a6b81faffee86c827587284ac)

Additional local review work includes evaluation-report
consolidation, presentation data synchronisation and a
Java 17 regression checkpoint recording 732 passing tests.

These activities are recorded as local work pending
commit and review. Commit counts do not measure effort
or establish exclusive authorship.
