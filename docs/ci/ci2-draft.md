# Continuous integration report

## 6a. Approach and rationale

GitHub Actions was selected because the inherited project already uses GitHub and Gradle. Repository-integrated automation provides visible feedback on proposed changes without requiring a separate build server.

The Gradle wrapper and Temurin Java 17 standardise the build environment. JUnit provides automated regression testing, while JaCoCo identifies untested paths and supports targeted improvements.

| Workflow | Purpose | Outputs |
|---|---|---|
| Build and Test | Verify Java changes and package the game | Test reports, coverage, executable JAR |
| Platform Verification | Test relevant changes on Ubuntu, Windows and macOS | Platform-specific results and JARs |
| Website | Verify packaging and publish integrated deliverables | Website artifact and main-branch deployment |

Separate verification and publication workflows allow proposed changes to be tested without deploying unmerged code. Deployment is restricted to main.

Manual-only integration was unsuitable because it would make regression checks less repeatable and harder to audit. A single-platform pipeline would also provide weaker evidence for the cross-platform requirement.

## 6b. Implemented infrastructure and evidence

The main workflow checks out the repository, configures Java 17 and Gradle, executes automated tests, generates coverage and builds the executable. Test reports and executable artifacts are retained.

The platform matrix extends automated verification to Windows, macOS and Ubuntu. The website workflow tests its Python packaging tools, assembles the website and publishes the main-branch artifact.

PR #52 expanded the automated suite from 411 to 531 tests and increased line coverage to 88.42%. Subsequent gameplay changes increased the suite to 555 tests. The versioned v1.7.0 candidate passed 641 tests with 91.12% line coverage.

PR #56 passed all five relevant CI checks. PR #57 introduced consistent version metadata and verified that the published v1.6.0 executable matched the local JAR. PR #59 upgraded major workflow actions and passed all five relevant checks.

| Verification | Recorded result |
|---|---|
| Java regression | 641 passed; zero failures, errors or skips |
| Website tests | 6 passed |
| Line coverage | 91.12% |
| Branch coverage | 77.44% |
| Platform matrix | Three operating systems passed |

PR63 passed all five relevant verification jobs at the
final gameplay revision. Website deployment was correctly
skipped because the changes had not been merged into main.

- [Final build](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/48157661022)
- [Final platform verification](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/48157661018)

## Evidence and limitations

- [Workflow definitions](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/main/.github/workflows)
- [Coverage improvement PR #52](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/52)
- [Gameplay verification PR #56](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/56)
- [Version verification PR #57](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/57)
- [CI maintenance PR #59](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/59)
- [Main build evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/48054316231)
- [Website deployment evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/48054316250)

Automated platform checks establish build and test compatibility, not complete interactive graphical compatibility. Coverage is not proof of defect absence. Independent usability evaluation and outstanding licensing checks remain separate acceptance activities.

## Versioned candidate evidence

Tested revision: `2f2f103` (v1.7.0).

- [Candidate verification records](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/187dde1/docs/testing/evidence/2026-12-08-v1.7.0-candidate)

## Subsequent development candidate

The v1.7.1 branch preserves the published evaluation baseline.
The latest local regression suite passed 723 tests, with 91.27% line and 77.12% branch coverage. The tested commit is `ab10455`; raw JUnit and JaCoCo results are archived in [candidate evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/857ee81/docs/testing/evidence/2026-12-10-campus-regression/summary.json). The subsequent evidence checkpoint `857ee81` passed [Java regression](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/48463319270), [website packaging](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/48463319260) and [three-platform verification](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/48463319283). Deployment remains separate from candidate verification.

[Raw verification evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/857ee81/docs/testing/evidence/2026-12-10-campus-regression).

Remote candidate checks must be recorded separately.

## v1.7.2 candidate CI checkpoint

Local weather regression verification passed 732 core tests.
Remote CI and platform results must be recorded against the
new candidate commit, not inherited from v1.7.1.

## Consolidated v1.7.2 verification

Packaged candidate: v1.7.2.
Local regression: 732 passing tests.
Line coverage: 90.82%.
Branch coverage: 76.58%.

PR #71 status snapshot at revision
24a5b56fa535:

- build-and-test: SUCCESS
- build: SUCCESS
- verify (ubuntu-latest): SUCCESS
- verify (windows-latest): SUCCESS
- verify (macos-latest): IN_PROGRESS
- deploy: SKIPPED

Publication remains separate from verification.
Automated platform checks do not establish complete
interactive graphical compatibility.
