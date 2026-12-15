# Assessment 2 Software Testing Report

## 4a. Testing methods and justification

Testing combines automated unit tests, integration tests,
boundary-value analysis, regression testing and manual
gameplay verification.

Unit tests isolate scoring, inventory, timing, difficulty,
weather and persistent storage. Integration tests examine
interactions between components, including round outcomes,
event effects and gameplay state.

Boundary tests examine invalid inputs, timing limits,
resource exhaustion and storage failure. Regression tests
protect inherited behaviour during incremental development.

JUnit provides repeatable execution. JaCoCo identifies
untested instructions and branches. Coverage is interpreted
alongside test assertions rather than treated as proof of
correctness.

Manual gameplay verification is necessary for rendering,
visual clarity, audio, keyboard interaction and perceived
gameplay balance. Automated checks cannot fully substitute
for these observations.

Five completed user questionnaires are reported separately in Eval2.

## 4b. Test execution, results and interpretation

### Recorded regression results

| Metric | v1.7.3 result |
|---|---|
| Automated tests executed | 732 |
| Passed | 732 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Instruction coverage | 90.85% |
| Branch coverage | 76.75% |
| Line coverage | 90.96% |
| Method coverage | 92.86% |
| Class coverage | 96.33% |

These measurements belong to the v1.7.3 packaging baseline. Historical v1.7.2 results remain archived separately.

Historical test counts are retained separately: the v1.7.0
candidate recorded 641 tests, v1.7.1 recorded 723, and the
v1.7.2 weather refinement added nine tests.

### Functional verification

| Area | Verification focus |
|---|---|
| Inventory | Starting resources, collection, consumption and selection. |
| Scoring | Round statistics, bonuses, achievements and result boundaries. |
| Leaderboard | Ranking order, persistence and storage failure handling. |
| Difficulty | Wave schedules, resource allocation and round outcomes. |
| Hidden events | Activation, duration, spatial effects and pause behaviour. |
| Weather | Initial clear period, movement, duration, reset and map boundaries. |
| Integration | Gameplay state, pause and resume, event interactions and result construction. |

The complete executed-test inventory records test classes,
method names and execution outcomes.

### Correctness and completeness

No failures were recorded in the final 732-test regression
run. Passing tests are a release baseline, not proof of
complete functionality.

On 9 December, 645 tests initially produced two failures.
GameplayFeedbackTest expected an outdated inventory tooltip,
while TacticalOverlayRegressionTest expected the previous
out-of-range warning. The intended interface changes added
item quantities and replaced "Too far" with "Move closer".
The corresponding assertions were updated without removing
tests. All 645 tests subsequently passed.

[Regression correction evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/1dc0b1b)

Branch coverage remains lower than line coverage, indicating
that some alternative execution paths remain untested.
Additional review should prioritise exceptional conditions,
legacy input paths and state transitions.

Developer testing identified navigation obstruction, visual
clutter and intrusive weather effects. Navigation and weather
were subsequently refined. These observations are not
independent participant results.

### Requirement traceability

The specification contains 47 system requirements and
29 linked user requirements.

A review located explicitly named executed test suites for
25 system requirements. The remaining 22 require additional
evidence review.

Candidate mappings identify potentially relevant test
methods. These mappings require inspection of the assertions
before they can establish requirement-level verification.

The manual acceptance checklist contains 18 planned cases. The runtime stability checklist adds 14 planned checks; these are not recorded as executed.
Candidate mappings must be checked against expected behaviour,
assertions and observed results before requirements are accepted.

Additional runtime checks cover complete rounds, repeated
restarts, screen transitions, memory trends, frame rate and
resource disposal. These checks assess stability rather than
unnecessary performance optimisation.

Unexecuted cases remain marked NOT RUN.

### Platform and delivery verification

Automated verification passed on Windows, macOS and Linux.
Developer gameplay verification and screenshots were recorded
on macOS. Interactive Windows and Linux verification remains
outstanding.

The website and release initially contained separately built
JAR files. Deployment was corrected in PR73 to use the verified
release artifact. The resulting downloads are byte-identical.

### Completeness and correctness of verification

The v1.7.3 requirement review identifies 44 executed
test-method mappings across 22 system requirements.
Each mapped method is present in the recorded JUnit results
and passed. These mappings supplement existing test evidence;
they do not establish complete requirement acceptance.

Boundary tests cover invalid inputs, map limits and scoring
conditions. Integration tests exercise pause/resume, wave
progression, victory, timeout and composure depletion.
Persistence tests cover leaderboard restoration.

Line coverage of 90.96% and branch coverage of 76.75%
indicate substantial execution of production code, but do
not demonstrate that every outcome or requirement is correct.
Graphical presentation, audio suitability, sustained runtime,
licensing and independent usability require additional evidence.

### Historical regression and corrective action

An earlier 645-test regression run reported two failures:
the inventory tooltip expected "Oats" rather than "Oats x20",
and the range warning expected "Too far" rather than
"Move closer". These failures exposed outdated test
expectations following feedback changes.

The assertions were updated in commit 1dc0b1b to reflect
the revised interface. The subsequent 645-test run passed.
This was test maintenance following an interface change,
not evidence of a repaired gameplay algorithm.

The current v1.7.3 baseline passes all 732 tests.
Independent acceptance and remaining manual checks are
reported separately rather than assumed from regression results.

### Short-duration runtime verification

On 15 December, the verified v1.7.3 JAR ran for
317 seconds on macOS arm64 with Java 21 and exited
normally. Sampled heap usage peaked at 146.1 MiB,
with repeated garbage collection. Process RSS peaked
at 441.1 MiB and subsequently stabilised.

This provides preliminary stability evidence.
Thirty-minute endurance, FPS measurement and Java 17
interactive verification remain outstanding.

[Runtime evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/main/docs/evidence/v1.7.3/runtime)

## 4c. Test evidence and supporting resources

The website provides detailed automated results, coverage,
manual test descriptions and requirement-level records.

[Automated test results](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/testing/automated/index.html)

[JaCoCo coverage](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/testing/coverage/index.html)

[Manual test cases and notes](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/testing/index.html)

[Requirement verification evidence](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/index.html#verification-evidence)

[Historical v1.7.2 evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/main/docs/evidence/v1.7.2)

Completion of independent evaluation, semantic review of candidate test
mappings and outstanding manual acceptance must be completed
before claiming full requirement satisfaction.


### Current release verification

The v1.7.3 supply placement correction retained the original
resupply interaction. Developer visual verification and all
732 automated regression tests passed. Independent retesting
remains outstanding.

[Current packaging evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/main/docs/evidence/v1.7.3/packaging)

[Release integration and platform checks](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/74)
