# Assessment 2 Continuous Integration

Project: Goose Patrol
Team: Team 7 (Nuketown)
Version: 0.2
Date: 4 December 2026
Status: Working draft

## 6a. Continuous integration approach

GitHub Actions was selected to integrate automated
verification with the team's existing GitHub repository.

The Gradle wrapper provides a consistent build process,
while Java 17 matches the project's target environment.

JUnit supports repeatable automated testing and JaCoCo
provides measurable coverage evidence.

Two workflows separate software verification from
website packaging and publication.

| Pipeline | Trigger | Inputs | Outputs |
|---|---|---|---|
| Build and Test | Push to main, PR to main, manual | Source, Gradle configuration, tests | Test reports, coverage, JAR |
| Deploy website | Relevant main changes, selected PR changes, manual | Website, documents, source, packaging scripts | Website artifact and main-branch deployment |

Automated checks provide early feedback on integration
problems and reduce reliance on manual build procedures.

## 6b. Implemented infrastructure

The Build and Test workflow uses an Ubuntu runner
with Temurin Java 17 and Gradle.

It executes the automated tests, generates JaCoCo
coverage reports and builds the executable game JAR.

Test reports are uploaded even when earlier steps fail.

The website workflow checks the packaging scripts,
runs game tests, builds the JAR and assembles the site.

Publication is restricted to main and does not occur
directly from pull requests.

## Current verification evidence

The original 32-test and 44-test results are retained
as historical development checkpoints.

The expanded integrated implementation is reviewed
through PR #39.

Latest local verification record:

# Automated Test Evidence

Date: 2026-12-04T16:06:24.218003
Base commit: 49bfdde
Uncommitted changes: False

## Test results

- tests: 361
- failures: 0
- errors: 0
- skipped: 0

## Coverage

- INSTRUCTION: 3848/14166 (27.16%)
- BRANCH: 410/1408 (29.12%)
- LINE: 815/2876 (28.34%)
- COMPLEXITY: 377/1212 (31.11%)
- METHOD: 201/474 (42.41%)
- CLASS: 52/85 (61.18%)



Local test results and GitHub Actions results are
recorded separately. Final CI evidence must correspond
to the integrated submission version.

## Limitations

The automated pipeline does not establish complete
gameplay correctness, usability or cross-platform
compatibility.

Manual testing and user evaluation remain necessary.

Overall project coverage remains limited and must
be expanded as additional modules are implemented.

## Infrastructure links

- Build and Test:
  https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/main/.github/workflows/ci.yml
- Website workflow:
  https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/main/.github/workflows/deploy-website.yml
- Workflow execution history:
  https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions


## Cross-platform verification

A separate Platform Verification workflow extends
automated build and test verification to Ubuntu,
Windows and macOS using Temurin Java 17.

The workflow uses an operating-system matrix and
retains platform-specific test reports and JAR files.

Successful execution establishes build and automated
test compatibility for the tested environments.

It does not establish graphical runtime compatibility,
which requires separate executable testing.

Workflow:
.github/workflows/platform-verification.yml

Results remain pending until workflow execution
has completed successfully.


## Verified platform results

On 4 December 2026, PR #39 successfully completed
five automated checks at revision d4474cd:

- Main Java build and automated tests.
- Website build.
- Ubuntu Java 17 build and tests.
- Windows Java 17 build and tests.
- macOS Java 17 build and tests.

The deployment job was skipped as expected because
the changes had not been merged into main.

No checks failed or remained pending.

The platform matrix verifies automated build and
test compatibility, rather than interactive graphical
runtime compatibility.
