# Continuous Integration Report

## 6a. CI methods and approach

**Goal.** CI should catch the defects most likely to reach a marker or player: a regression in inherited gameplay, a build that works only on the developer's macOS machine, and a website or download that differs from the tested game. Each needs a different check, so the project uses three GitHub Actions workflows instead of one large job [1][2].

| Workflow | Trigger and inputs | What it does | Outputs | Why it is separate |
|---|---|---|---|---|
| Build and Test (`ci.yml`) | Every push to `main`; every PR to `main` or `feature/expanded-items`; manual. No path filter | Java 17 (Temurin) Gradle build, 732 JUnit tests, JaCoCo report, JAR assembly, `check_release.py` (version, entry point, archive integrity, documents present) | JUnit and JaCoCo reports (uploaded even when the run fails), game JAR | Fast single-OS gate; it is the required status check for `main` |
| Platform Verification | PRs touching `core/`, `lwjgl3/`, `assets/`, Gradle files or the workflow; manual | The same tests and JAR build on Ubuntu, Windows and Intel macOS, `fail-fast: false` | Per-OS test reports and JARs | Path separators, line endings and native libraries differ by OS; a Linux pass does not show Windows or macOS works |
| Deploy website: build | Pushes to `main` affecting website, docs, tools or game; PRs affecting website/docs/tools; manual | Python unit tests for site packaging, Gradle tests and JAR, then replaces the JAR with the pinned release artifact after a SHA256 check, assembles `_site` | Pages artifact | A correct Java build can still produce a site with broken links, missing PDFs or a different JAR |
| Deploy website: deploy | Only `main`, never PRs, after build succeeds | Publishes to GitHub Pages with `pages: write` limited to this job | Live site | Unreviewed branches cannot replace the public site |

**Design choices and trade-offs.** All workflows default to read-only `contents` permission. Only the deploy job may write to Pages, which limits the damage a compromised step could do. Path filters save runner time (a three-OS run takes about 1.5-2 minutes per OS) and keep documentation PRs quick. The cost is that a documentation-only PR does not repeat the platform tests, and Platform Verification does not run on pushes to `main`. We accept this because the unfiltered Build and Test job still runs on every change and the platform jobs run on every PR that changes code or build files. The Gradle Wrapper pins the Gradle version, so CI and developers use the same build tool [3].

<!-- pagebreak -->

## 6b. CI infrastructure and outcomes

**Branch protection.** `main` requires `build-and-test` to pass on an up-to-date branch, blocks force pushes and applies these rules to administrators. No human approval is required (see Change2, 2a), so CI is the main gate before integration.

**Incident 1: macOS runner capacity.** Early PR72 runs on macOS ARM64 runners were cancelled before a runner was allocated; GitHub reported capacity limits and no tests ran. We switched the matrix to `macos-15-intel`. Ubuntu, Windows and Intel macOS jobs then passed for commit 48f8a3d. The trade-off is that native ARM64 (Apple Silicon) libraries are no longer tested in CI; they are covered only by the developer's local macOS runs.

**Incident 2: website and release JARs differed.** The website built its own JAR while the GitHub release held a separately built one, so the two downloads had different checksums even though both came from the same source. [PR73](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/73) (merged 10 December 2026) changed the website build to download the release artifact, check its SHA256 against a value pinned in the workflow, and fail on mismatch. After [PR74](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/74) merged on 14 December, the live v1.7.3 download matched the release byte for byte.

**v1.7.4 deployment guard.** For version 1.7.4 the deploy build additionally reads `docs/assessment2/release-candidate.json` and stops unless its status is `APPROVED`. It then downloads the `v1.7.4` release JAR and checks it against SHA256 `52ce1790...`. While the status was `PENDING_APPROVAL`, a merge to `main` would have failed the deploy rather than publish an unapproved build (fail-safe). On 21 December 2026 we published the [v1.7.4 release](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/releases/tag/v1.7.4) from commit b325f4b with the verified JAR, confirmed that the public download matched the checksum, and only then set the status to `APPROVED`. Deployment itself runs only on a merge to `main`, after which the live checksum is checked against the release.

**Recent results.** For the release commit b325f4b (21 December 2026) all checks passed: [Build and Test](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/50833886562); [Platform Verification](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/50833885779) (Ubuntu, Windows, Intel macOS); [Website build](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/50833885762), with deployment correctly skipped for a PR. The previous checkpoint d51f505 (20 December) also passed: runs [50630378659](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/50630378659), [50630378745](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/50630378745) and [50630378620](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/50630378620).

**Limitations.** CI runs headless, so no job opens a game window. Graphical start-up on each OS relies on developer reports. A green CI run shows the build and tests pass on the runner image, not that the game is playable on a particular machine.

[Workflow source](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/.github/workflows); [Actions history](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions)

## References

1. M. Fowler, "Continuous Integration", martinfowler.com, 2024. https://martinfowler.com/articles/continuousIntegration.html
2. GitHub, "Workflow syntax for GitHub Actions", GitHub Docs. https://docs.github.com/en/actions/reference/workflows-and-actions/workflow-syntax
3. Gradle Inc., "The Gradle Wrapper", Gradle User Manual. https://docs.gradle.org/current/userguide/gradle_wrapper.html
