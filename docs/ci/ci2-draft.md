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
| Platform Verification | Relevant pull requests, manual | Java source, tests and build configuration | Platform-specific test reports and JARs |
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

PR39 passed the main build, website build and
three platform jobs. Deployment was skipped on the
pull request and subsequently succeeded on main.
The evaluation version is tagged a2-evaluation-v1.

This establishes successful automated builds and tests
in the selected environments, not complete interactive
graphical compatibility.

## Infrastructure evidence

- Build and Test: https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/47393411289
- Platform Verification: https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/47393136685
- Website build: https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/47393411410
- Workflow definitions: https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/main/.github/workflows

Final submission evidence must be updated after integration.

## Pipeline configuration

Build and Test runs on pushes to main, pull requests
targeting main or feature/expanded-items, and manual
dispatch. It produces JUnit results, JaCoCo coverage
and an executable JAR.

Deploy website runs on relevant main-branch changes,
selected pull request changes and manual dispatch.
It validates website packaging, builds the game and
assembles the website artifact. Publication is restricted
to main outside pull request events.

Platform Verification runs on relevant pull requests
and manual dispatch. Its matrix uses Ubuntu, Windows
and macOS with Temurin Java 17. It produces platform
test reports and executable JAR artifacts.

Workflow definitions:

https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/main/.github/workflows
