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

Independent user evaluation is reported separately in Eval2.

## 4b. Test execution, results and interpretation

### Recorded regression results

| Metric | v1.7.2 result |
|---|---|
| Automated tests executed | 732 |
| Passed | 732 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Instruction coverage | 90.67% |
| Branch coverage | 76.58% |
| Line coverage | 90.82% |
| Method coverage | 92.86% |
| Class coverage | 96.33% |

These coverage measurements belong to the recorded v1.7.2
packaging baseline. A subsequent source-annotation regression
run also passed all 732 tests.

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
run. This does not establish the absence of defects.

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

The manual acceptance checklist contains 18 planned cases.
Unexecuted cases remain marked NOT RUN.

### Platform and delivery verification

Automated verification passed on Windows, macOS and Linux.
Developer gameplay verification and screenshots were recorded
on macOS. Interactive Windows and Linux verification remains
outstanding.

The website and release initially contained separately built
JAR files. Deployment was corrected in PR73 to use the verified
release artifact. The resulting downloads are byte-identical.

## 4c. Test evidence and supporting resources

The website provides detailed automated results, coverage,
manual test descriptions and requirement-level records.

[Automated test results](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/testing/automated/index.html)

[JaCoCo coverage](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/testing/coverage/index.html)

[Manual test cases and notes](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/testing/index.html)

[Requirement verification evidence](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/index.html#verification-evidence)

[Recorded v1.7.2 evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/main/docs/evidence/v1.7.2)

Independent evaluation, semantic review of candidate test
mappings and outstanding manual acceptance must be completed
before claiming full requirement satisfaction.
