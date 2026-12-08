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
| Build and Test | Main push; PR to main or feature/expanded-items; manual | Java source, tests, Gradle configuration | Test reports, coverage and executable JAR |
| Platform Verification | Relevant PRs; manual | Java source, tests and build configuration | Platform-specific test reports and JARs |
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

## PR 48 continuous integration evidence

PR 48 recorded five successful checks and one expected
pre-merge deployment skip.

Successful checks included Build and Test, website build,
and platform verification on Ubuntu, Windows and macOS.

Evidence:
https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/48

Main-branch deployment and published download verification
must be checked separately.


### Latest verified development baseline (8 December 2026)

- Integrated baseline: `48b084d` (PR #52).
- Java 17 regression: 531 tests passed, with zero failures,
  errors or skipped tests.
- JaCoCo line coverage: 88.42%.
- Instruction coverage: 87.90%.
- Branch coverage: 76.22%.
- Five PR CI checks passed, including automated verification
  on Windows, macOS and Linux.
- Executable JAR integrity checks passed.
- Post-merge deployment and independent graphical runtime
  verification remain subject to confirmation.
- Asset licensing and independent user evaluation remain open.

These results supersede earlier verification snapshots for
the current development baseline. Historical results remain
valid for their respective versions.

PR #52 passed five CI checks. Website deployment was skipped in the PR workflow as expected. Post-merge deployment requires separate confirmation.


## 2026-12-08 — Leaderboard update

Local Java 17 verification passed 541 tests. Remote CI verification pending.


### 2026-12-08 gameplay balance update

Local Java 17 clean build passed 555 tests. Remote PR checks and deployment verification remain pending.

Evidence: `docs/planning/development-history/2026-12-08-gameplay-balance.md`.


### 2026-12-08 version management

The intended current evaluation baseline is v1.6.0.
Earlier version references describe historical builds.
Release-specific verification and independent evaluation
must be recorded against the actual version tested.

Evidence: `docs/planning/development-history/2026-12-08-version-management.md`.


### 2026-12-08 maintenance reconciliation

Current game baseline: v1.6.0.
PR55 implements persistent local rankings under CD01.
PR56 provides balancing and interface improvements.
CI configuration and requirement/architecture traceability
have been updated. Licensing, independent evaluation and
final acceptance remain open.

Evidence: `docs/planning/development-history/2026-12-08-ci-traceability.md`.
