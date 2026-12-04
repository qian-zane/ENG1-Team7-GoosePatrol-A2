# Assessment 2 Testing Report

Status: Draft for team review.

## Testing methods

Automated unit testing was selected for deterministic
gameplay rules, including inventory, scoring, achievements,
timed effects, movement, combat and leaderboard behaviour.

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

The clean working tree at revision 537e5bc was tested
on 4 December 2026.

| Metric | Result |
|---|---:|
| Automated tests | 377 |
| Passed | 377 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Instruction coverage | 27.20% |
| Branch coverage | 29.19% |
| Line coverage | 28.37% |
| Complexity coverage | 31.27% |
| Method coverage | 42.62% |
| Class coverage | 61.18% |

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
combat, stamina, pause behaviour, scoring, achievements,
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
  docs/testing/history/2026-12-04_16-31-21.md

- Integrated manual regression:
  docs/testing/manual/final-regression-2026-12-04.md

- Requirement traceability:
  docs/requirements/traceability.csv

- Automated CI execution:
  https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/47377884542

- Cross-platform verification:
  https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/47377884750

Final public links to detailed test results, coverage
reports and manual test cases must be verified before
submission.
