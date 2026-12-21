# Changelog

## v1.7.0 - 2026-12-08 (development candidate)

### Gameplay
- Optional interactive tutorial.
- Three Easy, four Normal and five Hard waves.
- Tactical resupply station and grouped food inventory.
- Expanded round statistics and gameplay guidance.

### Navigation and presentation
- Obstacle-aware goose navigation and performance optimisation.
- Player movement animation.
- Expanded tactical radar and performance diagnostics.

### Verification
- 641 passing Java tests.
- 90.87% line coverage and 77.23% branch coverage.
- Developer Hard-mode victory: 4795 points.
- Updated architecture, requirements and assessment report drafts.

Independent evaluation, distribution review and final release
approval remain outstanding.

## v1.6.0 - 2026-12-08

First planned numbered A2 release.

### Gameplay
- Difficulty-specific starting resources.
- Three-wave progression and final boss goose.
- Composure, stamina, sprinting and non-contact goose pressure.
- Expanded items, hidden events and achievements.
- Persistent difficulty-specific local leaderboards.
- Casting range and feeding limits.

### Interface
- Keyboard menu navigation.
- Tactical radar and improved targeting feedback.
- Numerical feeding progress.
- Item descriptions and consistent HUD styling.
- Runtime version display.

### Verification
- Previous gameplay baseline: commit 7c76392.
- Previous baseline: 555 passing automated tests.
- Previous baseline passed macOS, Ubuntu and Windows CI.
- Five final UI improvements manually accepted by the developer.
- Release-specific verification is recorded separately.

### Outstanding
- Independent user evaluation.
- Full asset licensing review.
- Manual cross-platform compatibility and final acceptance.

Earlier development is preserved through actual Git commits,
pull requests, development records and existing evaluation tags.
No retrospective numbered releases have been fabricated.


## Historical A2 development milestones

The following identifiers are retrospective documentation
labels, not previously published release versions.

### 1.5.0 milestone (8 December 2026)
- Item descriptions and boss configuration refinements.
- Automated regression coverage expansion.
- W/S menu navigation.
- Persistent local difficulty-specific leaderboards.
- Evidence: PRs #51, #52, #53, #54 and #55.

### 1.4.0 milestone (7 December 2026)
- Active gameplay time tracking.
- Final-wave boss goose and difficulty-dependent behaviour.
- Tactical gameplay feedback and radar.
- Evidence includes PRs #47 and #48.

### 1.3.0 milestone (4 December 2026)
- Composure and stamina mechanics.
- Sprinting and collision-aware movement.
- Goose warning, charging and non-contact pressure.
- Evidence: actual A2 commits and development records.

### 1.2.0 milestone (4 December 2026)
- Expanded inventory and collectible items.
- Hidden events and timed effects.
- Scoring, achievements and gameplay feedback.
- Evidence: actual A2 commits and development records.

### 1.1.0 milestone (2 December 2026)
- Team 7 takeover of the inherited Team 2 project.
- Requirements, architecture and planning review.
- Website, CI and regression testing development.
- Evidence: actual A2 commits and project documentation.

### 1.0.0 inherited baseline (5 October 2026)
- Original Team 2 Assessment 1 game.
- Existing source tag: a1-baseline.

## Historical evidence

- [Complete A2 commit history](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/main/docs/planning/development-history/a2-commit-history.md)
- [Merged pull request history](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/main/docs/planning/development-history/a2-pull-request-history.md)
- [Development records](docs/planning/development-history/)
- [Qian Cao contribution record](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/main/docs/contributions/qian-cao.md)

Historical test results and authorship must be interpreted
using the evidence associated with each actual commit.

## Website maintenance - 2026-12-08

- Removed the standalone website feeding demonstration.
- Simplified homepage navigation towards assessment deliverables.
- Game version at the time of this maintenance was v1.6.0.

## v1.7.2 — Development candidate (10 December 2026)

- Added intermittent, randomly positioned moving storm clouds.
- Rejected the five-cloud prototype following developer playtesting.
- Reduced cloud size, opacity and rain density.
- Introduced a 30-second opening grace period.
- Coordinated ambient weather and the original hidden rain event.
- Retained local puddle slowdown and hidden-event discovery.
- Added nine weather regression tests.
- Initial candidate verification: 732 tests passed.
- Independent evaluation and release approval remain pending.

[Development evidence](docs/evidence/v1.7.2/development-record.md)

## v1.7.4 — Assessment 2 release (21 December 2026)

- Replaced inherited libGDX icons with Goose Patrol icons.
- Replaced the goose flap audio and corrected screenshot orientation.
- Bundled FreeType, OpenAL Soft and font licence notices in the JAR.
- Clarified A2 source provenance in code comments.
- Verification: 732 tests passed; 91.51% line and 76.89% branch coverage.

[Release and download](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/releases/tag/v1.7.4)
