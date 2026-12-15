# Assessment 2 Continuous Integration Report

## 6a. Pipelines, inputs, outputs and triggers

| Pipeline | Inputs and triggers | Outputs and rationale |
|---|---|---|
| Build and Test | Repository source, Gradle configuration and configured push/PR events. | Test reports, coverage and executable JAR; detects regressions and packaging failures. |
| Platform Verification | Relevant code, asset and build changes in PRs targeting configured integration branches; manual dispatch. | Windows, macOS and Ubuntu build/test evidence; detects platform-dependent failures. |
| Website Build | Relevant main pushes, website/document/tool changes in configured PRs, or manual dispatch. | Validated website, reports and executable; detects packaging and resource errors. |
| Website Deployment | Successful website build on main, excluding PR events. | GitHub Pages publication; prevents unreviewed branches replacing the live site. |

GitHub Actions integrates verification with pull requests and
existing hosting. Gradle provides repeatable Java builds;
JUnit and JaCoCo provide test and coverage evidence.
Python tests verify website packaging.

## 6b. Actual implementation and verification

Platform Verification uses a three-OS matrix with Temurin
Java 17 and fail-fast disabled. Unix jobs execute
`./gradlew --no-daemon test lwjgl3:jar`; Windows uses
the equivalent Gradle wrapper batch command.
Test reports and JARs are uploaded as workflow artifacts.

Website Build executes Python packaging tests, Gradle tests,
JAR assembly and JaCoCo reporting when configured.
The deploy job requires a successful build and checks the
main branch and event type before publishing.

PR73 corrected a distribution inconsistency by downloading
the approved release JAR and checking its SHA256 before
website assembly. The same mechanism verifies v1.7.3.
A checksum mismatch prevents publication.

PR74 merged on 14 December 2026 after all five relevant
automated checks passed. The published website JAR matches
the v1.7.3 release artifact byte for byte. PR deployment
was correctly skipped.

An earlier PR72 macOS job was cancelled before test execution.
This was not an observed test failure. Automated platform
verification does not replace interactive runtime acceptance.

**Implementation evidence:**
[Workflow source](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/main/.github/workflows);
[PR73 correction](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/73);
[PR74 platform results](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/49283956180);
[PR74 integration](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/74).
