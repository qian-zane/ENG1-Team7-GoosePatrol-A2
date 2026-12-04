# Assessment 2 Continuous Integration

Status: Draft for team review.

## 6a. Continuous integration approach

GitHub Actions was selected because the inherited project
already uses GitHub and Gradle. Repository-integrated
automation reduces additional infrastructure and
provides visible feedback on proposed changes.

The Gradle wrapper standardises the build procedure.
Temurin Java 17 matches the target Java environment.
JUnit verifies gameplay logic, while JaCoCo identifies
untested code and supports targeted regression testing.

| Pipeline | Triggers | Inputs | Outputs |
|---|---|---|---|
| Build and Test | Main push, pull request, manual | Java source, tests, Gradle configuration | Test reports, coverage and executable JAR |
| Platform Verification | Configured repository events | Java source, tests and build configuration | Platform-specific test reports and JARs |
| Website | Relevant repository changes, manual | Website, documents, source and packaging tools | Validated website artifact and main deployment |

Separating software verification from website publication
allows proposed changes to be checked without publishing
unreviewed development versions.

Automated verification complements rather than replaces
manual gameplay testing and independent user evaluation.

## 6b. Implemented infrastructure

The main build workflow uses Ubuntu, Temurin Java 17
and the Gradle wrapper. It executes automated tests,
generates coverage reports and packages the executable
JAR. Test reports are retained for investigation.

Platform Verification extends automated verification
to Ubuntu, Windows and macOS.

The website workflow tests the packaging scripts,
builds the game and assembles the project website.
Deployment is restricted to the main branch.

At revision c905867, all five PR39 checks passed:
the main build, website build and three platform jobs.
The deployment job was skipped as expected.

This establishes successful automated builds and tests
in the selected environments, not complete interactive
graphical compatibility.

## Infrastructure evidence

- Build and Test: https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/47377884542
- Platform Verification: https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/47377884750
- Website build: https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/47377884547
- Workflow definitions: .github/workflows/

Final submission evidence must be updated after integration.
