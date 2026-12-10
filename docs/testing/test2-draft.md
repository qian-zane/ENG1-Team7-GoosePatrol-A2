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
| v1.7.1 tutorial checkpoint | 672 |
| Campus expansion checkpoint | 696 |
| v1.7.1 campus regression | 723 |

The v1.7.0 baseline passed 641 tests; the latest v1.7.1 candidate passed 723 tests, with zero failures, errors or skips. Website packaging has six passing automated tests.

The coverage-focused PR #52 increased line coverage to 88.42%. Subsequent production changes expanded the measured codebase.

| Coverage measure | v1.7.0 historical result |
|---|---:|
| Instructions | 90.56% |
| Branches | 77.44% |
| Lines | 91.12% |
| Complexity | 73.11% |
| Methods | 91.77% |
| Classes | 95.83% |

These measurements were recorded for the v1.7.0 candidate at revision 2f2f103 on 8 December 2026.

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

Independent user evaluation is required for learnability, usability and win-rate acceptance. Developer macOS cross-process leaderboard persistence passed. Remaining interactive platform checks require recorded evidence.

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

A separate developer application exit and relaunch check passed on macOS.

[Detailed test suite results](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/main/docs/testing/automated/suite-results.csv)

## Versioned candidate evidence

Tested revision: `2f2f103` (v1.7.0).

- [Candidate verification records](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/187dde1/docs/testing/evidence/2026-12-08-v1.7.0-candidate)

## Post-baseline regression

The seven-stage tutorial initially caused three integration
test failures because the completion helper omitted Q/E.
The helper and assertions were updated for the intended
new sequence. A same-frame selection/use restriction defect
was also corrected.

The v1.7.1 candidate passed 723 tests, with 91.27% line and 77.12%
branch coverage. New tests verify shared feeding selection,
tutorial inputs, resupply, spawn safety and composure warnings.

[Raw candidate evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/857ee81/docs/testing/evidence/2026-12-10-campus-regression).

These results do not establish independent usability acceptance.

## v1.7.2 verification checkpoint

The initial weather candidate passed 732 core tests with zero
failures, errors or skips. Nine new tests cover initial absence,
opening delay, appearance, movement, zero-delta behaviour,
expiry, bounds, invalid time and round reset.

These tests primarily verify the weather model. Developer
playtesting is recorded separately; independent evaluation
and full integration acceptance remain pending.

[Evidence](../evidence/v1.7.2/)

## Consolidated v1.7.2 verification

| Candidate | Passing tests |
|---|---:|
| v1.7.0 | 641 |
| v1.7.1 | 723 |
| v1.7.2 | 732 |

The packaged v1.7.2 candidate recorded zero failures,
errors or skipped tests.

| Coverage measure | v1.7.2 |
|---|---:|
| Instructions | 90.67% |
| Branches | 76.58% |
| Lines | 90.82% |
| Complexity | 71.09% |
| Methods | 92.86% |
| Classes | 96.33% |

Earlier measurements remain historical checkpoints.
Coverage changes reflect both additional tests and
changes to the measured production code.

Independent usability acceptance remains outstanding.


## Published artifact verification

Following PR #73, the deployed website executable was verified
as byte-identical to the v1.7.2 release executable using SHA-256.
Both website packaging checks and the deployment workflow passed.
This establishes download integrity, not independent usability
or complete interactive platform compatibility.

[Deployment evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/48638171478).


## Requirement-level verification

The specification contains 47 system requirements and
29 linked user requirements. All 732 automated tests
passed in the recorded regression run. A review located
explicitly named executed test suites for 25 system
requirements; the remaining 22 require further evidence
review, including manual tests and existing regression
records.

Candidate test-method mappings and a separate manual
acceptance checklist support the remaining review.
Keyword matching alone does not establish requirement
satisfaction. Independent usability, balance and final
acceptance remain outstanding.
