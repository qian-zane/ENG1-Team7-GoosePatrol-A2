# Assessment 2 Continuous Integration Report

## 6a. Pipelines, inputs, outputs and triggers

| Pipeline | Inputs and triggers | Outputs and purpose |
|---|---|---|
| Build and Test | Repository source and Gradle configuration; configured push and pull-request events. | Automated test results, executable build and release checks; detect regressions before integration. |
| Platform verification | Relevant source, asset and build changes in pull requests targeting main or feature/expanded-items; manual dispatch. | Windows, macOS and Linux build/test outcomes; detect platform-dependent failures. |
| Website build | Website sources, reports, test evidence and executable. Relevant main pushes, configured pull requests and manual dispatch. | Assembled website and validation results; detect missing resources and invalid links. |
| Website deployment | Successful website build on main. | GitHub Pages publication; prevent unreviewed feature branches from replacing the live site. |

GitHub Actions was selected because it integrates with the
repository, pull requests and existing GitHub Pages hosting.

Gradle provides a repeatable Java build. JUnit and JaCoCo
produce test and coverage evidence. Python website tests
verify resource handling and generated links.

## 6b. Actual implementation and verification

The implemented workflows are maintained as YAML files in
the repository. The build and test workflow executes Gradle
verification and release checks. Platform verification uses
separate operating-system jobs.

The website workflow runs Python regression tests, builds
the Java project, generates coverage and assembles the
website before publishing from main.

For v1.7.2, PR73 introduced a release-artifact verification
step. The deployment downloads the approved versioned JAR,
checks its SHA256 and uses it instead of distributing a
separately compiled binary.

The website build fails if the expected artifact cannot be
verified. Subsequent deployment confirmed identical website
and release downloads.

[Workflow implementations](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/main/.github/workflows)

[Build and Test YAML](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/main/.github/workflows/ci.yml)

[Website deployment YAML](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/main/.github/workflows/deploy-website.yml)

[Successful deployment run](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/48638171478)

[Artifact consistency correction](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/73)

PR72 initially experienced a cancelled macOS verification
job before its test steps executed. A subsequent rerun passed
on macOS, Windows and Ubuntu. The build-and-test and website
build checks also passed. Deployment was correctly skipped
for the pull request.

[Platform verification run](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/48643064917)

PR74 passed all five relevant automated checks and merged on 14 December 2026. The deployment serves the verified v1.7.3 release JAR.

Automated platform checks do not establish complete
interactive compatibility or independent user acceptance.


### Latest implementation evidence

The platform matrix uses ubuntu-latest, windows-latest and
macos-latest with Temurin Java 17. Each job executes Gradle
test and lwjgl3:jar and uploads available test reports and JARs.

The website build runs Python packaging tests, Gradle tests,
coverage generation and SHA256 verification of the release JAR.
Deployment requires a successful build on main and is excluded
from pull-request execution.

[Platform workflow](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/main/.github/workflows/platform-verification.yml)

[PR74 platform run](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/49283956180)

[PR74 integration](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/74)
