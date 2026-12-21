# Goose Patrol · ENG1 Team 7 (Nuketown) · Assessment 2

Assessment 2 continues [Team 2's Assessment 1 project](https://github.com/E26180/ENG1-GoosePatrol-TeamN).
The inherited reports, website design, team attribution and Git history are preserved.
The A2 repository is [qian-zane/ENG1-Team7-GoosePatrol-A2](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2).

## Project navigation

| Resource | Location |
|---|---|
| Live project website | [GitHub Pages](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/) |
| Game download | [Website download](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/) or the [v1.7.4 release](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/releases/tag/v1.7.4) |
| Documentation | [Documentation index](docs/README.md) |
| Assessment 1 | [Inherited reports](docs/assessment1/) |
| Assessment 2 | [Deliverables](docs/assessment2/) |
| Published release | [v1.7.4](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/releases/tag/v1.7.4) |
| Verification | [v1.7.4 regression evidence](docs/evidence/v1.7.4/regression-52ce179086cc/) |
| Project management | [GitHub Issues](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/issues) |
| Continuous integration | [GitHub Actions](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions) |

## Repository structure

- `core/` - Java gameplay code and automated tests.
- `lwjgl3/` - Desktop launcher and packaging.
- `assets/` - Game resources and licence notices.
- `website/` - Project website source.
- `docs/` - Assessment reports and supporting evidence.
- `tools/` - Development and documentation utilities.
- `.github/workflows/` - Automated build, test and deployment.

## Languages and tooling

- **Game:** Java 17 with libGDX, built with Gradle. The 2026–27 ENG1 assessment
  paper, section 1 (page 3), explicitly requires Java version 17.
- **Website:** the inherited HTML, CSS and JavaScript, without a frontend framework.
- **Website tools:** Python 3 standard-library scripts. The inherited `tools/md_page.py`
  turns Markdown test notes into HTML; `tools/build_site.py` assembles the public site.
  Neither is part of the game runtime.

Keep necessary tools according to their purpose. Do not remove working scripts or
override GitHub language detection to change the displayed language percentages.

## Build and preview

Use a Java 17 JDK:

```sh
./gradlew lwjgl3:run
./gradlew --no-daemon test lwjgl3:jar
python3 -m unittest discover -s tools/tests -v
python3 tools/build_site.py
python3 -m http.server 8000 --directory _site
```

Open `http://localhost:8000/` for the assembled website. Preview `_site/`, rather than
`website/`, so the PDFs, generated galleries, game download and availability links work.

## Website publishing

The deployment workflow validates pull requests without deploying them. Pushes to
`main` and manual runs on `main` build the game and website, then deploy to GitHub
Pages. Tests must pass before deployment. GitHub Pages must use **GitHub Actions**
as its source. Only the deployment job receives Pages write permissions.

Add A2 PDFs to `docs/assessment2/`; see its [document guide](docs/assessment2/README.md)
for filenames. Missing documents and testing evidence display **Pending**, with no
dead download links. New PDFs trigger a rebuild when merged. A1 files remain at
their original public URLs and also under `docs/assessment1/`.

The site publishes the generated Gradle test report. Deployment also generates and publishes JaCoCo coverage.
The Build and Test workflow link appears once `.github/workflows/ci.yml` is present.
Manual test notes in `docs/testing/` are converted by the inherited Python helper.
The public download keeps the original `GoosePatrol-1.0.0.jar` URL for compatibility;
its contents come from the current Gradle project version, not a separate stored binary.

## Inherited A1 development disclosure

The original README described Team 2's own libGDX setup, campus map and collisions,
hidden events, reports, website, sprites and sounds. It also recorded an earlier
AI-assisted draft on the original project's `archive/ai-assisted-draft` branch,
and stated that the module allowed generative AI for graphics, sounds and the website.
Keep this distinction when working with the inherited material. The original website's
Claude disclosure and asset credits remain visible; A2 website and deployment-tooling
assistance from OpenAI Codex is also disclosed on the website.


## Current game version

- Submitted version: **v1.7.4** (`GoosePatrol-1.7.4.jar`,
  SHA256 `52ce179086ccc859dff5ae16beabbccec5535a95706f91e7b6bd83f734b65546`),
  published as a [GitHub release](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/releases/tag/v1.7.4) on 21 December 2026.
  Approval is recorded in `docs/assessment2/release-candidate.json`.
- The website serves this same JAR once the release is merged to `main`; the
  deployment checks the SHA256 before publishing.
- Previous release: v1.7.3 (`v1.7.3-delivery-review`).
- 19 December 2026, Java 17: 732/732 tests passed; 91.51% line and
  76.89% branch coverage.
- Earlier baselines (v1.6.0 evaluation build, v1.7.0-v1.7.2) remain tagged;
  see [CHANGELOG.md](CHANGELOG.md).

## Building the submitted source

From the extracted `source/` folder with a Java 17 JDK on the PATH:

```sh
./gradlew --no-daemon test lwjgl3:jar     # macOS / Linux
gradlew.bat --no-daemon test lwjgl3:jar   # Windows
```

The JAR is written to `lwjgl3/build/libs/GoosePatrol-1.7.4.jar`. Run it with
`java -jar` (on macOS the launcher restarts itself with `-XstartOnFirstThread` when needed). The first build downloads
Gradle and dependencies, so it needs an internet connection. Third-party
licences and notices are in `assets/licenses/` and `docs/licensing/`.
