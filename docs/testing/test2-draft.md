# Assessment 2 Testing Report

Project: Goose Patrol
Team: Team 7 (Nuketown)
Version: 0.2
Date: 4 December 2026
Status: Working draft

## Testing approach

The testing strategy combines automated unit tests,
integration tests and manual acceptance testing.

JUnit is used to verify deterministic gameplay logic,
including scoring, achievements and leaderboard behaviour.

Boundary tests examine invalid inputs, score limits,
achievement thresholds and leaderboard capacity.

JaCoCo measures structural test coverage and identifies
areas requiring further verification.

GitHub Actions runs automated tests during integration
and produces build and coverage evidence.

Manual acceptance testing verifies observable gameplay
behaviour using the packaged executable JAR.

## Automated testing and coverage results

The integrated test suite covers inventory, collectible
placement, temporary effects, hidden events, movement,
collision, combat, difficulty, scoring, achievements,
leaderboards, audio settings and round outcomes.

Latest recorded automated verification:

# Automated Test Evidence

Date: 2026-12-04T16:06:24.218003
Base commit: 49bfdde
Uncommitted changes: False

## Test results

- tests: 361
- failures: 0
- errors: 0
- skipped: 0

## Coverage

- INSTRUCTION: 3848/14166 (27.16%)
- BRANCH: 410/1408 (29.12%)
- LINE: 815/2876 (28.34%)
- COMPLEXITY: 377/1212 (31.11%)
- METHOD: 201/474 (42.41%)
- CLASS: 52/85 (61.18%)



## Manual acceptance testing

Three development checkpoints recorded:

- Initial acceptance testing: 15 passing cases.
- Map and collision regression: 8 passing cases.
- Integrated gameplay regression: 16 passing cases.

These represent 39 recorded passing observations
across different development revisions, rather
than 39 independent tests of the final release.

The latest integrated regression covers menus,
difficulty, inventory, collectibles, hidden events,
combat, movement, pause behaviour, scoring,
leaderboards, audio and display settings.

These are developer-reported manual results,
not independent user evaluation results.

## Requirements traceability

The requirements traceability matrix links requirements
to implementation references and available test evidence.

Inherited baseline status is preserved separately from
Assessment 2 implementation and verification status.

Partial verification is recorded where tests do not
establish complete requirement satisfaction.

## Evidence

- Automated boundary tests:
  https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/32

- CI execution:
  https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/47312183623

- Requirements traceability:
  https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/main/docs/requirements/traceability.csv

- Manual test results:
  https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/main/docs/testing/manual/2026-12-04.md

## Outstanding verification

- Additional starting and collectible items.
- Additional hidden events.
- Complete timed-effect pause behaviour.
- Leaderboard UI and submission behaviour.
- Final scoring and privacy requirements.
- Cross-platform executable compatibility.
- Regression testing after feature integration.

The current results represent an intermediate
development baseline, not final product verification.


## Integrated regression verification

The expanded implementation has 361 passing automated
tests across 42 test suites, with no failures, errors
or skipped tests.

The latest developer-reported manual regression
covers 16 scenarios, including difficulty selection,
collectibles, hidden events, combat, stamina, pause,
scoring, leaderboard interaction and audio settings.

Evidence:
- docs/testing/automated/suite-results.csv
- docs/testing/manual/final-regression-2026-12-04.md
- docs/testing/history/2026-12-04_16-06-24.md

These results do not replace independent user evaluation
or cross-platform compatibility testing.


## Integrated clean-build results

Date: 4 December 2026
Tested revision: 537e5bc
Working tree: clean

| Metric | Result |
|---|---:|
| Automated tests | 377 |
| Passed | 377 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |
| Instruction coverage | 27.20% |
| Branch coverage | 29.19% |
| Line coverage | 28.37% |
| Method coverage | 42.62% |
| Class coverage | 61.18% |

The automated suite completed without failures.

Coverage remains incomplete, particularly for
rendering, screen coordination and interactive
gameplay paths. Developer regression testing
provides complementary evidence for these areas.

Passing tests do not establish that every requirement
has been fully verified.

Evidence:
docs/testing/history/2026-12-04_16-31-21.md
