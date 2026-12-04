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

Date: 2026-12-04T16:00:20.475034
Base commit: 2234691
Uncommitted changes: True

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
