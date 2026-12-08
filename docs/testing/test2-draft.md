# Assessment 2 Testing Report

## 1. Testing strategy

Testing combines automated unit and integration tests, cross-platform CI, developer gameplay checks and independent user evaluation.

Unit tests isolate gameplay calculations and state transitions. Integration tests exercise interactions between components. Developer playtesting investigates graphical and interaction behaviour that headless tests cannot establish.

Independent participant evaluation is reported separately in Eval2.

## 2. Automated verification

JUnit and the Gradle wrapper provide repeatable regression testing using Java 17. Mockito supports controlled testing of components that depend on graphical or application services. JaCoCo measures structural coverage.

| Test area | Behaviour verified |
|---|---|
| Inventory and items | Consumption, selection, targeting distance, feeding limits and timed effects |
| Player state | Movement, stamina, composure and pressure |
| Goose behaviour | Feeding progress, wave transitions, boss configuration and charge behaviour |
| Round management | Pause, timing, victory, defeat and restart |
| Results | Score calculation, achievements and difficulty-specific rankings |
| Persistence | Storage, restoration, invalid entries and save failure handling |
| Integration | Screen transitions, input handling and resource lifecycle |

The requirements traceability matrix records requirement identifiers, implementation references, planned test identifiers and verification evidence. A passing test does not automatically establish complete acceptance of the associated requirement.

## 3. Regression results

| Development baseline | Passing tests |
|---|---:|
| PR #51 | 411 |
| PR #52 | 531 |
| PR #54 | 532 |
| PR #55 | 541 |
| PR #56 | 555 |
| PR #63 | 641 |

The latest recorded Java regression result is 641 passing tests, with zero failures, errors or skipped tests. Website packaging has six passing automated tests.

The coverage-focused PR #52 increased line coverage to 88.42%. Subsequent production changes expanded the measured codebase.

| Coverage measure | Latest recorded result |
|---|---:|
| Instructions | 90.25% |
| Branches | 77.23% |
| Lines | 90.87% |
| Complexity | 72.92% |
| Methods | 91.77% |
| Classes | 95.83% |

These measurements were recorded for the final PR63 gameplay changes. They are not represented as a new coverage measurement from later documentation-only changes.

## 4. Defect detection and corrective testing

The coverage improvement phase exposed previously untested paths. Additional experimental tests that did not pass were not counted as successful verification.

During gameplay balancing, existing tests identified conflicts with revised feeding limits and backpack contents. Assertions were reviewed against the intended behaviour, and additional tests covered resource limits, effect refresh, targeting boundaries and inventory input isolation.

Developer playtesting identified insufficient out-of-range feedback and an intrusive first targeting overlay. Subsequent UI changes introduced clearer range indicators and improved visual presentation.

The developer reported successful manual acceptance of the five final UI refinements. Independent participant confirmation remains outstanding.

### Final developer acceptance

On 8 December, the developer completed Hard mode on macOS:
30 geese, five waves, 4795 points and 2:18 elapsed time.
The result also recorded 78 item uses and five hidden events.

Earlier gameplay observations indicated approximately
100-120 FPS, with intermittent stuttering. Navigation
optimisation was followed by successful developer gameplay.
No controlled post-optimisation frame-time benchmark was recorded.

Automated tests cover tutorial transitions, supply timing,
navigation, radar projection and difficulty-specific waves.
These tests do not replace independent gameplay evaluation.

## 5. Platform and executable verification

GitHub Actions verifies relevant changes on Ubuntu, Windows and macOS using Java 17. PR #56 passed all five relevant CI checks, including the three-platform matrix.

The v1.6.0 executable was packaged and checked for archive integrity. PR #57 verified matching SHA-256 checksums for the local and published executable.

Recorded v1.6.0 checksum:

`a6701f9a609789668ffb76a0a491de5bf56c6156456f50f0e77d394812abc213`

Automated cross-platform builds do not establish full graphical compatibility. Interactive checks must be recorded against the actual executable and operating system used.

The final PR63 revision passed Build and Test, website
packaging and automated verification on all three platforms.

- [Final CI run](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/48157661022)
- [Platform matrix](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/48157661018)
- [Website packaging](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/48157661024)

## 6. Evidence

- [Automated test source](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/main/core/src/test)
- [Requirements traceability](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/main/docs/requirements)
- [Coverage improvement PR #52](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/52)
- [Persistence tests PR #55](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/55)
- [Gameplay regression PR #56](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/56)
- [Version verification PR #57](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/57)
- [Main build results](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/48054316231)

## 7. Remaining verification

Independent user evaluation is required for learnability, usability and win-rate acceptance. Cross-process leaderboard persistence and remaining interactive platform checks require recorded manual evidence.

Coverage indicates exercised code, not defect absence. Licensing compliance is a separate acceptance activity.

The final regression results must be updated if the executable changes following user evaluation.

## 8. Representative regression cases

| Scenario | Expected behaviour | Recorded result |
|---|---|---|
| Out-of-range item use | Reject use without consuming stock | Automated pass |
| Inventory click | Select item without casting into world | Automated pass |
| Area feeding | Respect distinct-target limit | Automated pass |
| Active effect refresh | Reject premature refresh | Automated pass |
| Leaderboard restoration | Restore saved rankings in a new storage instance | Automated pass |
| Difficulty isolation | Keep rankings separate | Automated pass |
| Failed leaderboard save | Restore previous in-memory ranking | Automated pass |

The persistence tests do not replace a complete application
exit and relaunch check.

[Detailed test suite results](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/main/docs/testing/automated/suite-results.csv)


### Final v1.7.0 candidate verification

The versioned candidate was verified on 8 December 2026:
641 tests passed, with zero failures, errors or skips.
JaCoCo recorded 91.12% line, 77.44% branch, 90.56%
instruction, 73.11% complexity, 91.77% method and
95.83% class coverage.

Evidence: `docs/testing/evidence/2026-12-08-v1.7.0-candidate/`.
Tested revision: `2f2f103`.
Earlier coverage figures remain historical measurements.
Cross-process leaderboard persistence was manually confirmed
on macOS by the developer. Independent evaluation remains pending.
