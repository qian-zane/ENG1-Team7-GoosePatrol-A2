# Assessment 2 Continuous Integration Report

## 6a. Pipelines, inputs, outputs and triggers

| Pipeline | Inputs and triggers | Outputs and purpose |
|---|---|---|
| Build and Test | Repository source, Gradle configuration and relevant pushes or pull requests. | Automated test results, executable build and release checks; detect regressions before integration. |
| Platform verification | Java source and build changes submitted through pull requests. | Windows, macOS and Linux build/test outcomes; detect platform-dependent failures. |
| Website build | Website sources, reports, test evidence and executable. Runs on configured main and pull-request events. | Assembled website and validation results; detect missing resources and invalid links. |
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

Automated platform checks do not establish complete
interactive compatibility or independent user acceptance.
