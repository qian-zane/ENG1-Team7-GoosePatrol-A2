# Continuous integration report

## 6a. Approach and rationale

GitHub Actions integrates verification with the existing GitHub
repository and Gradle build. The Gradle wrapper and Temurin Java
17 standardise the build environment. JUnit supports regression
testing, while JaCoCo identifies untested code paths.

| Workflow | Purpose |
|---|---|
| Build and Test | Regression tests, coverage and executable |
| Platform Verification | Ubuntu, Windows and macOS verification |
| Website | Packaging tests, website assembly and deployment |

Verification runs before integration. Publication is restricted
to main, preventing unmerged changes from being deployed.
Manual-only integration would provide less repeatable evidence;
single-platform verification would provide weaker portability
evidence.

## 6b. Implementation and results

The pipeline configures Java and Gradle, runs automated tests,
generates coverage and packages the executable. Test reports
and build artifacts provide auditable evidence.

The website workflow additionally runs Python packaging tests
and publishes the integrated website through GitHub Pages.

| Verification | Recorded result |
|---|---|
| v1.7.2 regression | 732 passed; zero failures, errors or skips |
| Line coverage | 90.82% |
| Branch coverage | 76.58% |
| Website regression | 6 passed |
| Platform verification | Ubuntu, Windows and macOS passed |
| Release publication | v1.7.2 preview |
| Website deployment | Successful |
| Download integrity | Website and release JARs byte-identical |

The regression suite increased from 411 tests to 732 during
A2 development. Earlier versioned checkpoints are retained
in the repository rather than overwritten.

## Artifact consistency

The initial website deployment rebuilt the game independently
from the release artifact. Although both executables reported
version 1.7.2, their SHA-256 hashes and compiled class contents
differed.

PR #73 corrected this by downloading the verified release JAR
and checking its SHA-256 before website assembly. The deployed
download was subsequently verified against the release checksum.

## Evidence

- [Workflow definitions](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/main/.github/workflows)
- [Regression expansion PR #52](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/52)
- [v1.7.2 integration PR #71](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/71)
- [Artifact consistency PR #73](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/73)
- [Successful deployment](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/48638171478)
- [Published website](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/)

## Limitations

Automated platform verification does not establish complete
interactive graphical compatibility. Coverage does not prove
defect absence. Independent evaluation, licensing clearance
and team acceptance remain separate activities.

A Node.js deprecation warning was recorded during deployment
but did not prevent successful completion.
