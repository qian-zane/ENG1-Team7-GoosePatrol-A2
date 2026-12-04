# Assessment 2 Continuous Integration

Project: Goose Patrol
Team: Team 7 (Nuketown)
Version: 0.1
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

The 4 December baseline recorded 32 passing tests.

A subsequent boundary-test branch recorded 44 passing
tests with no failures, errors or skipped tests.

Module coverage:

| Module | Line | Branch |
|---|---:|---:|
| Scoring | 96.43% | 75.00% |
| Leaderboard | 96.15% | 94.44% |
| Achievements | 100.00% | 93.75% |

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
