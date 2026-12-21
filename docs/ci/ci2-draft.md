# Assessment 2 Continuous Integration Report

## 6a. Pipelines, inputs, outputs and triggers

| Pipeline | Inputs and triggers | Outputs and rationale |
|---|---|---|
| Build and Test | Repository source and Gradle configuration; main pushes, PRs targeting main or feature/expanded-items, manual dispatch. | JUnit results, JaCoCo coverage and executable JAR; check_release.py verifies packaging. |
| Platform Verification | Relevant code, asset and build changes in PRs targeting configured integration branches; manual dispatch. | Windows, macOS and Ubuntu build/test evidence; detects platform-dependent failures. |
| Website Build | Path-filtered main pushes and website/docs/tools PR changes; manual dispatch. | Validated website, reports and executable; detects packaging and resource errors. |
| Website Deployment | Successful website build on main, excluding PR events. | GitHub Pages publication; prevents unreviewed branches replacing the live site. |

GitHub Actions integrates verification with pull requests and
existing hosting. Gradle provides repeatable Java builds;
JUnit and JaCoCo provide test and coverage evidence.
Python tests verify website packaging.

## 6b. Actual implementation and verification

Build and Test runs on Ubuntu with Temurin Java 17.
It executes `./gradlew --no-daemon test :core:jacocoTestReport`,
then `./gradlew --no-daemon lwjgl3:jar` and
`python3 tools/check_release.py`.
JUnit reports, JaCoCo coverage and the executable are
uploaded as workflow artifacts. Platform Verification
provides additional Windows, macOS and Ubuntu checks.

Website Build executes Python packaging tests, Gradle tests,
JAR assembly and JaCoCo reporting when configured.
The deploy job requires a successful build and checks the
main branch and event type before publishing.

PR73 corrected a distribution inconsistency by downloading
the approved release JAR and checking its SHA256 before
website assembly. The v1.7.3 release tag and expected SHA256 are explicitly pinned.
A checksum mismatch prevents publication. The v1.7.4 deployment guard additionally requires recorded release approval and the verified release JAR. This new guard awaits execution during formal deployment.

PR74 merged on 14 December 2026 after all five relevant
automated checks passed. The published website JAR matches
the v1.7.3 release artifact byte for byte. PR deployment
was correctly skipped.

PR72 macOS ARM64 jobs were cancelled before runner allocation.
GitHub reported capacity constraints; no tests executed.
Switching to macos-15-intel resolved the issue: Ubuntu,
Windows and Intel macOS checks passed for commit 48f8a3d.
On 21 December, commit d51f505 passed the website build, Java 17 build and test, and Windows, Ubuntu and Intel macOS verification jobs. Deployment was skipped because PR72 remained under review. Automated checks do not replace independent graphical acceptance.

**Implementation evidence:**
[Workflow source](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/b08e878c358aec12bd7a79ed6ab08be1ecc0c10e/.github/workflows);
[PR73 correction](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/73);
[PR74 platform results](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/49283956180);
[Latest archived CI evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/bdacb72/docs/evidence/v1.7.4/java17-final-review).


**21 December CI checkpoint:**
[Website build](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/50630378620);
[Build and test](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/50630378659);
[Platform verification](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/50630378745).

On 21 December 2026, a build from the extracted review submission archive reproduced the submitted v1.7.4 JAR with an identical SHA256. All 123 project classes matched. The local Gradle dependency cache was available; this was not a clean-machine or independent third-party verification.
