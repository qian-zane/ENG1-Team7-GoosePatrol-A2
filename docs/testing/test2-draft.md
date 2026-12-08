# Assessment 2 Testing Report

Status: Draft for team review.

## Testing methods

Automated unit testing was selected for deterministic
gameplay rules, including inventory, scoring, achievements,
timed effects, movement, goose pressure and leaderboard behaviour.

Boundary-value tests examine invalid inputs, capacity
limits, timing thresholds and exceptional conditions.

Integration tests examine interactions between gameplay
components, including events, inventory and round outcomes.

JaCoCo measures structural coverage and identifies
weakly tested implementation areas.

Manual regression testing complements automated tests
by exercising graphical interfaces, controls, navigation,
audio and observable gameplay behaviour.

Requirements traceability connects verification
activities to the intended product behaviour.

## Testing results

The evaluation candidate, tagged a2-evaluation-v1,
was tested locally on 4 December 2026. Source and
build configuration were checked against the tag.

| Metric | Result |
|---|---:|
| Automated tests | 381 |
| Passed | 381 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Instruction coverage | 28.21% |
| Branch coverage | 29.87% |
| Line coverage | 29.22% |
| Complexity coverage | 31.50% |
| Method coverage | 43.25% |
| Class coverage | 63.53% |

The automated suite completed without failures.
Historical results containing fewer tests are retained
as development checkpoints rather than current totals.

Overall coverage remains limited, particularly in
rendering, screen coordination and graphical interaction.
Passing tests therefore do not establish complete
requirement satisfaction.

## Manual regression results

| Development checkpoint | Recorded passing cases |
|---|---:|
| Initial acceptance testing | 15 |
| Map and collision regression | 8 |
| Integrated gameplay regression | 16 |

These are 39 passing observations across different
development revisions, not 39 independent tests of
the final release.

The latest integrated regression covers menus,
difficulty, inventory, collectibles, hidden events,
composure, stamina, pause behaviour, scoring, achievements,
leaderboards, restart, audio and display settings.

The results are developer-reported and are not
independent user evaluation findings.

## Remaining verification

Final regression testing must be repeated after
integration and subsequent usability improvements.

Client-dependent scoring and privacy requirements,
licensing, cross-platform graphical execution and
independent learnability and balancing evidence
remain outstanding.

## Evidence

- Clean-build record:
  docs/testing/evaluation-v1-verification.md

- Integrated manual regression:
  docs/testing/manual/final-regression-2026-12-04.md

- Requirement traceability:
  docs/requirements/traceability.csv

- Automated CI execution:
  https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/47393411289

- Cross-platform verification:
  https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/47393136685

Final public links to detailed test results, coverage
reports and manual test cases must be verified before
submission.

## Direct access to test evidence

- [Automated test results](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/testing/automated/index.html)
- [JaCoCo coverage report](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/testing/coverage/index.html)
- [Manual test cases and results](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/testing/index.html)
- [Evaluation version verification](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/testing/evaluation-v1-verification.html)
- [Evaluation version source](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/a2-evaluation-v1)

The published reports may be refreshed by subsequent
CI runs. The tagged evaluation version and its recorded
verification results identify the baseline used for
the initial user evaluation.


### 2026-12-07 gameplay update

Java 17 clean build verified: 398 tests passed. Developer gameplay checks passed; independent evaluation remains pending.

Implementation commit: `1ebaab6e11d83c0e94d860d4fe45877e2de9907b`.

See `docs/planning/development-history/2026-12-07-boss-goose.md`.

## Evaluation baseline verification

Baseline: `442c5b69434f9f1975c2c854f96a2297be3b065e`.

398 automated tests passed with no failures, errors or skips.
Java 17 clean build succeeded.
PR 48 passed automated verification on three operating systems.

Developer-reported macOS gameplay checks covered boss feeding,
feeding indicators, movement, fullscreen and stacked pressure.

Outstanding verification includes independent user evaluation,
Windows and Linux graphical testing, current coverage measurement
and targeted boss integration and item interaction checks.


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

The expanded regression suite covers gameplay lifecycle, menu interaction, input handling, audio, score submission, resource management and status feedback. Mocked rendering does not establish visual correctness.


## 2026-12-08 — Leaderboard update

541 automated tests passed, including nine new persistence tests.


### 2026-12-08 gameplay balance update

Final clean Java 17 build: 555 tests, zero failures, errors or skipped tests. Coverage: INSTRUCTION: 85.93%; BRANCH: 74.26%; LINE: 87.33%; COMPLEXITY: 69.93%; METHOD: 88.04%; CLASS: 93.18%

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
