# Assessment 2 Testing Report

Project: Goose Patrol
Team: Team 7 (Nuketown)
Version: 0.1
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

## Automated testing results

| Test suite | Tests |
|---|---:|
| InventoryTest | 7 |
| ScoreCalculatorTest | 7 |
| AchievementManagerTest | 7 |
| LeaderboardTest | 8 |
| RoundResultTest | 3 |
| RoundBoundaryTest | 12 |
| Total | 44 |

Failures: 0
Errors: 0
Skipped: 0

## Coverage results

| Module | Line coverage | Branch coverage |
|---|---:|---:|
| Scoring | 96.43% | 75.00% |
| Achievements | 100.00% | 93.75% |
| Leaderboard | 96.15% | 94.44% |
| Overall project | 15.71% | 19.71% |

The new gameplay logic has substantially higher coverage
than the overall inherited application.

Further tests are required for the remaining modules.

## Manual acceptance testing

Fifteen manual acceptance tests were executed on macOS
using the packaged game JAR.

All fifteen recorded cases passed.

The tests covered launch, pause and resume, inventory,
wave progression, victory, defeat, scoring,
achievements and restart behaviour.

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
