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

Seven completed user questionnaires, including two v1.7.4 sessions, are reported separately in Eval2.

## 4b. Test execution, results and interpretation

### Recorded regression results

| Metric | v1.7.4 Java 17 result |
|---|---|
| Automated tests executed | 732 |
| Passed | 732 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Instruction coverage | 91.42% |
| Branch coverage | 76.89% |
| Line coverage | 91.51% |
| Method coverage | 93.55% |
| Class coverage | 97.22% |

These measurements were recorded on 19 December 2026 under Java 17. The 16 December results remain archived as historical evidence. Earlier packaging baselines remain archived separately.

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

An initial review identified named suites for 25 system requirements. A subsequent review identified 44 executed method mappings across the other 22; assertion-level sufficiency remains subject to review.

Candidate mappings identify potentially relevant test
methods. These mappings require inspection of the assertions
before they can establish requirement-level verification.

All 18 planned manual acceptance cases were reported as passed by the developer on 16 December. The separate 14-case runtime stability checklist retains incomplete endurance and performance measurements.

Additional runtime checks cover complete rounds, repeated
restarts, screen transitions, memory trends, frame rate and
resource disposal. These checks assess stability rather than
unnecessary performance optimisation.

Unexecuted cases remain marked NOT RUN; recorded observations do not automatically establish acceptance.

### Platform and delivery verification

Automated verification passed on Windows, macOS and Linux.
Developer gameplay verification and screenshots were recorded
on macOS. Graphical execution on all three platforms was subsequently reported as passed by the developer; independent corroboration remains outstanding.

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

Coverage measures execution, not requirement satisfaction.
Graphical presentation, audio suitability, sustained runtime,
licensing and independent usability require additional evidence.

### Short-duration runtime verification

On 15 December, the verified v1.7.3 JAR ran for
317 seconds on macOS arm64 with Java 21 and exited
normally. Sampled heap usage peaked at 146.1 MiB,
with repeated garbage collection. Process RSS peaked
at 441.1 MiB and subsequently stabilised.

This provides preliminary stability evidence.
Thirty-minute endurance, FPS measurement and Java 17
interactive verification remain outstanding.

[Runtime evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/b08e878c358aec12bd7a79ed6ab08be1ecc0c10e/docs/evidence/v1.7.3/runtime)

### Final candidate acceptance

Eight targeted developer checks passed on 15 December,
followed by 18/18 planned manual acceptance checks on
16 December. Reported graphical execution covered Windows,
Linux and macOS. These results are developer self-reports,
not independent platform certification. Device-specific
logs and remaining requirement-level criteria are outstanding.

### Requirement-level acceptance interpretation

The reconciled Java 17 evidence contains 78 exact passing test-method mappings across 36 of 47 system requirements. Remaining requirements rely on other verification methods or retain explicit acceptance gaps. These mappings do not establish full requirement acceptance. [Reconciled acceptance matrix](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/2c346cb55accfab022e01e441206ab895401f02b/docs/evidence/v1.7.4/final-acceptance/system-requirement-acceptance.csv).

The 76 mapped requirements establish traceability, not
universal acceptance. The 18 developer-reported manual
cases directly address 16 of the 47 system requirements.
Remaining criteria require separate evidence or retain
their documented limitations. Automated platform success
does not establish graphical runtime acceptance.

## 4c. Test evidence and supporting resources

The website provides detailed automated results, coverage,
manual test descriptions and requirement-level records.

[Automated test results](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/testing/automated/index.html)

[JaCoCo coverage](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/testing/coverage/index.html)

[Manual test cases and notes](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/testing/index.html)

[Requirement verification evidence](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/index.html#verification-evidence)

[Historical v1.7.2 evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/b08e878c358aec12bd7a79ed6ab08be1ecc0c10e/docs/evidence/v1.7.2)

Seven user evaluations complement regression testing. Assertion-level review and remaining acceptance criteria are required before claiming full requirement satisfaction.


[Published v1.7.3 packaging evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/b08e878c358aec12bd7a79ed6ab08be1ecc0c10e/docs/evidence/v1.7.3/packaging)

[Release integration and platform checks](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/74)


[Java 17 regression evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/bdacb72/docs/evidence/v1.7.4/java17-final-review)

[Final manual acceptance evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/cef0945/docs/evidence/v1.7.4/final-acceptance)

[Requirement-level acceptance evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/ba935b30b19919504c8776b6ee76ad595a634170/docs/evidence/v1.7.4/final-acceptance/system-requirement-acceptance.csv).

### 19 December regression checkpoint

All 732 source-level tests passed under Java 17, with no failures,
errors or skips. Line coverage was 91.51% and branch coverage
76.89%. The current JAR passed archive integrity checks.
Its checksum differs from the 16 December candidate;
123 freshly compiled project classes matched the current JAR byte-for-byte. All 18 manual cases were developer-confirmed on 19 December. Full dependency reproducibility and independent runtime verification remain unverified.

[Latest regression evidence](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/verification-latest/summary.json).

On 21 December 2026, a build from the extracted review submission archive reproduced the submitted v1.7.4 JAR with an identical SHA256. All 123 project classes matched. The local Gradle dependency cache was available; this was not a clean-machine or independent third-party verification.
