# Software Testing Report

## 4a. Testing methods and approach

Goose Patrol is a libGDX desktop game. Its correctness depends on deterministic rules (scoring, timing, ranking, inventory) and on what appears on screen. We split testing along that boundary. The deterministic rules are checked with repeatable automated tests. Rendering, audio, feel and platform behaviour are checked manually, because headless tests cannot observe them [1].

| Technique | Where used | Why it suits this project | What it cannot show |
|---|---|---|---|
| Unit tests (JUnit 5 [4]) | ScoreCalculator, GameTimer, Inventory, EffectManager, LeaderboardStorage, PersistentWeather | Rules separated from rendering (Arch2) can be tested without a GPU context, so a failure points to one class | Whether the player sees or understands the result |
| Integration tests with test doubles (Mockito) | GameScreen with mocked map, input and renderer; leaderboard with an in-memory Preferences double | Exercises real coordination (pause, waves, outcomes, persistence) while replacing only the libGDX services that need a window | Real file-system and graphics behaviour is replaced, so a fault in the double is not detected |
| Boundary-value and invalid-input tests | Timer expiry at exactly 0 s, negative statistics, 301 s remaining, sixth leaderboard score, malformed stored records | Most scoring and ranking defects in games occur at limits (cut-offs, clamping, expiry) [2] | Values between the chosen points are assumed to behave the same |
| State-transition tests | PAUSED to RUNNING to PAUSED, focus loss, tutorial stages, garden entry and exit | Pause/resume and round lifecycle are state machines; transitions are where time leaks occur | Only modelled transitions are covered |
| Regression suite | All 732 tests on every PR in CI | Detects changes to inherited behaviour during incremental extension | Only behaviour that has a test |
| Coverage analysis (JaCoCo) | Line, branch and method counters | Shows code the suite never executes, to direct new tests [3] | Execution is not correct behaviour; requirement coverage is measured separately |
| Manual acceptance and platform runs | AT01-AT18, runtime session, Windows/Linux/macOS | Needed for visuals, audio, controls and real hardware | Developer-reported, not independent; no timestamps or device logs |

User evaluation with seven participants (Eval2) checks usability and is not counted here as functional verification. Equivalence partitioning, mutation testing and property-based testing were not used, so no results are claimed for them.

<!-- pagebreak -->

## 4b. Testing results and analysis

### Results

| Measure (Java 17, v1.7.4, 19 December 2026) | Result |
|---|---|
| Tests executed / passed / failed / errors / skipped | 732 / 732 / 0 / 0 / 0 |
| Line / branch coverage | 91.51% / 76.89% |
| Instruction / method / class coverage | 91.42% / 93.55% / 97.22% |
| System requirements with an exact passing test method | 36 of 47 (78 method references) |
| Manual acceptance cases (developer-reported) | 18 of 18 PASS, covering 16 system requirements |

Earlier checkpoints are kept with their own dates: 641 tests (v1.7.0), 723 (v1.7.1), 732 (v1.7.2 onwards), and 91.57%/76.93% line/branch coverage on 16 December. The 19 December values above are the current ones.

### Are the tests correct? Assertion review

A passing suite matters only if its assertions would fail when the code is wrong. We reviewed representative tests against the faults they should catch.

| Test | Assertion | Defect it would detect | Weakness found |
|---|---|---|---|
| ScoreCalculatorTest.calculatesWinningScore | Exact value 3750 from known inputs | Wrong victory bonus, time bonus, per-goose, per-wave, per-event or item penalty (any change to the formula changes the total) | One exact case only; two errors that cancel out would pass |
| ...lossDoesNotReceiveVictoryOrTimeBonus | Loss with 120 s left scores 0 | Victory or time bonus wrongly given on a loss | All other inputs are zero, so it would also pass if a loss wrongly lost goose and wave points |
| ...scoreCannotBeNegative / fasterVictoryReceivesHigherScore | Clamped to 0; more time gives a higher score | Missing clamp; time bonus with the wrong sign | Relational only, so the size of the time bonus is checked only by the exact case |
| LeaderboardStorageTest.persistsOnlyFiveHighestScores | A new instance reloads exactly [1000..600] | Reversed sorting, off-by-one cut-off, lost persistence | None significant |
| ...preservesEqualScoreOrder / malformedRecords... | Ties keep first-come order; invalid rows skipped, valid row kept | Unstable sort; corrupt storage blocking all rankings | Preferences is replaced by a map double, so a real disk write failure is only simulated |
| GameScreenIntegrationTest.pauseAndResumePreserveElapsedTime | 10 s while paused does not change 299 s remaining | Timer advancing while paused | Uses a mocked renderer |
| EffectManagerTest.pausePreservesDuration; AdventureEventTest.hiddenZonesHaveNoEffectsBeforeDiscovery | Timed effects frozen during pause; no event effect before discovery | Effects expiring while paused; hidden events revealed early | Visual concealment is not tested |

The review found two gaps worth fixing: a loss case with non-zero geese and waves, and a second exact-value scoring case. We recorded them as future tests instead of adding them during final delivery, because the existing evidence was produced against the verified JAR.

### A real failure and how it was handled

On 9 December the suite (then 645 tests) produced two failures after an interface change. GameplayFeedbackTest still expected the old inventory tooltip without item quantities. TacticalOverlayRegressionTest still expected the old "Too far" warning, which had been deliberately replaced by "Move closer". We first checked that the new behaviour was the intended one, then corrected the two expected strings in commit [1dc0b1b](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/1dc0b1b). No test was removed or disabled, and all 645 then passed. This follows the lecturer's guidance not to remove valid tests just to get a pass.

### What coverage does and does not show

Branch coverage (76.89%) is 14.6 points below line coverage, so many lines run without every decision outcome being exercised. JaCoCo also does not count exception handling as branches [3], so error paths (e.g. storage failure) can be under-tested even at high branch coverage. GameScreen alone accounts for 245 of the 641 missed branches (38%), and menu, pause, inventory-view and end-screen input handling for a further 132 (21%). This matches the architectural risk noted in Arch2: coordination code is the least tested. 36 of 47 system requirements have an exact passing test. The other 11 cannot sensibly be shown by a unit test, and none was invented for them:

| Requirement | Appropriate evidence | Current status |
|---|---|---|
| FR_AVATAR, QR_THEMATIC | Visual inspection (AT01, AT11) | Developer-reported pass |
| QR_PLATFORM | Runs on each OS (AT12-AT14) plus CI builds on Windows, Ubuntu and Intel macOS | CI passed; graphical runs developer-reported, no device logs |
| QR_STABLE | Sustained-play and memory observation | One 317 s run (v1.7.3, Java 21): heap peak 146.1 MiB; 30-minute run not done |
| QR_WINNABLE | User outcomes on Easy | 3 of 4 Easy participants won on their first recorded attempt (Eval2); too few attempts recorded to confirm the criterion |
| QR_ACCESS_CUES, QR_NO_HARM | Inspection and user feedback | Warnings rated 4.57/5 by users; no formal accessibility audit |
| QR_LICENSING, QR_DOCUMENTATION, QR_DEV_SOFTWARE | Document and build inspection | Java 17/Gradle/libGDX confirmed by CI; licensing issue #22 and Javadoc completeness open |
| FR_TOKENS | Not applicable | Could requirement, not implemented |

### Manual and platform evidence

AT01-AT18 were reported as passed by the developer on 16 December and re-confirmed against the current JAR (SHA256 52ce1790...) on 19 December. These are self-reports without timestamps or device details, so they are not independent acceptance. Automated platform jobs build and test on Windows, Ubuntu and Intel macOS, but the jobs are headless and do not open a window.

## 4c. Test evidence

Published test artefacts (available on the website once the approved v1.7.4 deployment runs):

- [Automated test results (JUnit HTML)](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/testing/automated/index.html)
- [JaCoCo coverage report](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/testing/coverage/index.html)
- [Manual test cases and notes](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/testing/index.html)
- [Regression summary, 19 December (JSON)](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/verification-latest/summary.json)
- [Manual acceptance cases AT01-AT18: ID, requirement, procedure, expected and actual result, status, version, date, evidence type (CSV)](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/verification-latest/manual-acceptance.csv)
- [Acceptance confirmation and its limitations](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/verification-latest/acceptance-confirmation.md)
- [Source-to-JAR class correspondence (123/123 classes identical)](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/verification-latest/source-correspondence.json)

Fixed-revision copies in the repository: [requirement-level acceptance matrix](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/evidence/v1.7.4/final-acceptance/system-requirement-acceptance.csv); [19 December regression evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/evidence/v1.7.4/regression-52ce179086cc); [runtime session](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/evidence/v1.7.3/runtime); [test source](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/core/src/test/java/uk/ac/york/eng1/goosepatrol).

## References

1. libGDX, "The Life-Cycle", libGDX Wiki. https://libgdx.com/wiki/app/the-life-cycle
2. G. J. Myers, C. Sandler and T. Badgett, The Art of Software Testing, 3rd ed. Hoboken, NJ: Wiley, 2011, ch. 4 (boundary-value analysis).
3. Mountainminds GmbH, "Coverage Counters", JaCoCo documentation. https://www.jacoco.org/jacoco/trunk/doc/counters.html
4. JUnit team, "JUnit 5 User Guide". https://junit.org/junit5/docs/current/user-guide/
