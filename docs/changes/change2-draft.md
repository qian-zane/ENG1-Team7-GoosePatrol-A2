# Assessment 2 Change Report

## 1. Processes, tools and conventions

Team 7 continued development of the inherited Team N game rather than replacing it. The original Assessment 1 documents and the a1-baseline tag preserve the starting point for comparison.

GitHub Issues, milestones, branches and pull requests provide traceable task allocation and integration. GitHub Actions, JUnit and JaCoCo support repeatable verification. Development records preserve implementation decisions, failed tests, corrective changes and individual contributions.

A complete rewrite was rejected because the inherited game already provided working rendering, movement, inventory and map infrastructure. Incremental extension reduced unnecessary replacement and regression risk.

## 2. Requirements changes

The updated specification retains inherited identifiers and distinguishes user, functional and quality requirements. The register contains 76 requirements: 29 user, 28 functional and 19 quality requirements.

| Area | A2 change | Rationale |
|---|---|---|
| Inventory | Five starting and five additional collectible types | Extend resource management and satisfy the product brief |
| Hidden events | Five beneficial or adverse event types | Introduce exploration and meaningful gameplay variation |
| Scoring | Round statistics, score calculation and achievements | Reward completion, efficient item use and event management |
| Leaderboard | Persistent top-five rankings per difficulty | Satisfy customer clarification CD01 |
| Round outcomes | Early victory or composure-based defeat | Support meaningful outcomes before the time limit |
| Goose behaviour | Configurable difficulty and final-wave boss | Increase challenge while retaining non-violent interaction |
| Accessibility | Feeding counts, targeting indicators and status feedback | Reduce reliance on colour and improve interaction clarity |

Customer clarification on 8 December confirmed persistent rankings, composure and early round termination (CD01, CD07 and CD08). Other proposed interpretations remain explicitly pending.

### Requirements-driven correction

An early A2 implementation introduced physical health and damage mechanics. Review against the inherited non-violence requirements identified a conflict with the intended family-friendly design.

Physical injury was replaced with non-contact composure pressure. Movement, stamina, difficulty and outcome infrastructure were retained where possible.

This approach preserves gameplay challenge without treating injury as the consequence of goose interactions. Removing all adverse interactions was an alternative, but would have reduced the intended challenge.

### Leaderboard design evolution

Session-only rankings initially avoided persistent data storage. The customer subsequently confirmed that rankings must survive application restarts, superseding the inherited restriction for this functionality.

The implemented solution stores player-selected nicknames and scores locally, separated by difficulty. Online accounts and networked rankings were avoided because they would introduce unnecessary infrastructure and privacy risks.

Automated persistence and failure-handling tests pass. Cross-process persistence was confirmed by the developer on macOS; independent acceptance remains outstanding.

### Updated specification evidence

- [Original A1 documents](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/main/docs/assessment1)
- [Updated requirements and acceptance criteria](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/main/docs/requirements)

## 3. Architecture changes

The original Java/libGDX technology stack and principal gameplay infrastructure are retained. A2 introduces dedicated components for responsibilities that benefit from independent testing.

| Component | Change and rationale |
|---|---|
| Round statistics and results | Provide consistent data for scoring and end-screen presentation |
| Scoring and achievements | Separate calculation from rendering |
| LeaderboardStorage | Isolate persistent ranking storage from gameplay |
| GameplayBalance | Centralise difficulty-specific resources and targeting rules |
| GoosePressure and GooseCharge | Separate threatening behaviour and pressure timing |
| TacticalOverlay and InventoryView | Present gameplay information without embedding all drawing logic in GameScreen |

A monolithic extension of GameScreen would have been simpler initially but would increase coupling and make regression testing more difficult. The selected design extracts testable responsibilities while retaining the existing integration structure.

GameScreen remains a substantial integration component. Further decomposition is a potential improvement, but unnecessary refactoring immediately before evaluation would increase regression risk.

### Gameplay balancing and feedback

PR #56 introduced difficulty-specific inventory quantities, casting-distance validation, limits on area feeding and safeguards against premature effect refresh.

Developer playtesting identified that the first targeting overlay was visually intrusive. A subsequent iteration removed heavy backgrounds and used lighter range indicators. Feeding counts, inventory hints, HUD styling and radar layout were refined.

The developer accepted all five final interface checks. These observations are development evidence, not independent usability results.

- [Architecture documents and diagrams](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/main/docs/architecture/a2)
- [Gameplay balance and UI changes](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/56)

### v1.7 usability and navigation refinements

An optional interactive tutorial was introduced to support
new players without requiring experienced players to repeat it.

Difficulty-specific waves and a tactical supply station
address resource pressure. Mandatory rest periods and a
coin-based shop prototype were not pursued. Resupply instead
requires a stationary three-second interaction, with limited
stock, interruption conditions and a cooldown.

Developer testing identified geese becoming trapped near
buildings. Obstacle-aware navigation was introduced, followed
by throttled visibility checks and allocation optimisation
to address intermittent stuttering.

Player animation, inventory grouping, radar obstacle markers
and control documentation were refined. The developer
subsequently completed Hard mode.

These changes are recorded in PR63. Independent usability
acceptance and controlled performance measurement remain open.

## 4. Project management changes

The original internal milestones were retained as a planning baseline. Implementation progressed ahead of the original 20 December core implementation target, with integrated gameplay available during early December.

The revised plan prioritises evaluation during the December practical sessions, followed by evidence-driven corrections, final regression testing and report preparation.

Issue ownership distinguishes planned responsibilities from demonstrated individual contributions. Git commits, pull requests, reviews and development records provide evidence of actual work.

A feature-freeze approach is appropriate during evaluation because uncontrolled changes would make participant results difficult to compare. Any subsequent corrective changes should be recorded against the tested version.

Version management was introduced in PR #57. The published v1.6.0 baseline provides consistent executable naming, embedded version metadata and website download links. Earlier milestone labels are retrospective descriptions rather than claims of historical releases.

The website demonstration was removed in PR #58 to prioritise access to the actual game and assessment evidence.

- [Project issues](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/issues)
- [Milestones](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/milestones)
- [Development and contribution records](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/main/docs/planning)

## 5. Risk management changes

The inherited risk register was extended to address takeover-specific uncertainties.

| Risk | Mitigation and remaining exposure |
|---|---|
| Inherited-code regression | Automated regression tests and incremental changes; untested paths remain |
| Integration failure | Branches, pull requests and automated checks |
| Requirement ambiguity | Customer decision register and explicit acceptance criteria |
| Privacy | Local nickname and score storage; no networked leaderboard |
| Cross-platform defects | Three-platform automated verification; interactive testing remains incomplete |
| Asset licensing | Provenance register and dependency review; redistribution obligations remain open |
| Evaluation recruitment | Structured protocol and planned independent participants; results pending |
| Submission errors | Versioned downloads, report previews and page-count checks |

Risk reduction is supported by evidence rather than inferred from feature completion. In particular, successful builds do not eliminate licensing or usability risks.

- [Updated risk records](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/main/docs/risk)
- [Licensing records](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/main/docs/licensing)

## 6. Verification and change effectiveness

The coverage improvement phase increased the automated suite from 411 to 531 tests without changing production gameplay logic. Line coverage reached 88.42% at that historical baseline.

Subsequent persistence, balancing and interface changes expanded the suite to 555 tests. The v1.7 candidate subsequently passed 641 tests, with 91.12% line and 77.44% branch coverage.

PR #56 passed five relevant CI checks, including three-platform automated verification. PR #57 verified matching local and published executable checksums. PR #59 updated workflow dependencies and reconciled requirement and architecture traceability.

These results support confidence in tested behaviour but do not establish complete requirement satisfaction.

| Change evidence | Reference |
|---|---|
| Coverage improvement | [PR #52](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/52) |
| Persistent rankings | [PR #55](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/55) |
| Gameplay balance and feedback | [PR #56](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/56) |
| Version management | [PR #57](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/57) |
| Website simplification | [PR #58](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/58) |
| CI and traceability | [PR #59](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/59) |
| Licensing review | [PR #60](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/60) |

## 7. Remaining acceptance activities

Developer macOS cross-process persistence passed. Independent user evaluation, remaining interactive platform verification and licensing obligations remain open.

Final updated document links and the submission package must be verified before delivery. The current report is a consolidated review draft, not a claim that every requirement has been accepted.

## Change scope and evidence

The comparison between the inherited A1 baseline and A2 main revision 052c373 records:

337 files changed, 23369 insertions(+), 394 deletions(-).

These figures include source code, assets, tests, documentation and website changes. They are not a measure of individual contribution or software quality.

[Full baseline comparison](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/compare/a1-baseline...main)

[Development history](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/main/docs/planning/development-history)

The recorded changes distinguish inherited functionality, new requirements, defect corrections and usability refinements. Historical evidence remains available through Git commits and pull requests.

## Post-baseline usability correction

Preliminary feedback and developer inspection motivated
clearer onboarding, item descriptions, composure warnings,
radar placement and feeding previews.

A separate branch preserves the v1.7.0 evaluation baseline.
Shared target selection was preferred over duplicate preview
rules. The tutorial now demonstrates seven skills.

The candidate subsequently expanded the campus from 50 x 40 to 64 x 48 tiles, introduced a secret garden and replaced global hidden-event effects with spatial interactions. The larger map provides exploration space while retaining the five-minute round and existing wave sizes. Temporary garden inventory and one-time rewards limit interference with the main round.

The v1.7.1 candidate passed 723 local automated tests, with 91.27% line and 77.12% branch coverage. Independent retesting remains pending. See [development evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/23d5c62) and [regression evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/857ee81/docs/testing/evidence/2026-12-10-campus-regression/summary.json).
Independent retesting remains pending.

[Implementation](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/69f0e9e65411bc2ee573be65771fafb6258e555d) |
[Verification evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/857ee81/docs/testing/evidence/2026-12-10-campus-regression).

## Dynamic weather refinement — v1.7.2

The static rain presentation was replaced with a moving
procedural storm cloud. A five-cloud persistent prototype
was rejected because it obstructed gameplay. Subsequent
iterations reduced the system to one intermittent cloud
and introduced an opening grace period.

This change was driven by developer playtesting rather than
independent participant feedback.

## Consolidated v1.7.2 verification

The v1.7.2 weather refinement preserves the inherited
rain event while introducing intermittent ambient weather.

Developer playtesting rejected the initial five-cloud
prototype because of visual obstruction. The selected
design limits visible weather to one cloud, reduces
its visual footprint and introduces an opening grace period.

Nine additional automated tests increased the regression
suite from 723 to 732. Independent participant feedback
must be recorded separately from developer observations.


## Source inheritance and change evidence

The A1 baseline is preserved in Git. Comparison against that
baseline identifies 62 new, 23 modified and six unchanged
production Java files.

A source review added explicit A2 annotations to 29 files.
The subsequent regression run passed all 732 tests, with
no failures, errors or skipped tests.

File-level annotations are supported by a contextual source
diff and a per-file change inventory. These identify the
scope of inherited development without attributing inherited
code to the A2 team.

- [Original baseline](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/a1-baseline)
- [Source review commit](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/813198f)

Individual authorship is established separately through
recorded contributions and Git history.
