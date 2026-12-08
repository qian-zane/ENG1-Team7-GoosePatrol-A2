# Assessment 2 Change Report

Project: Goose Patrol
Team: Team 7 (Nuketown)
Version: 0.2
Date: 4 December 2026
Status: Working draft

## 1. Processes, tools and conventions

The inherited Team N project is maintained in a
separate Team 7 repository.

The original Assessment 1 documents are preserved
under docs/assessment1.

The a1-baseline tag identifies the inherited repository
state used for development.

GitHub Issues, milestones, branches and pull requests
support task management and change tracking.

GitHub Actions, JUnit and JaCoCo support repeatable
integration and verification.

## 2. Requirements changes

The inherited requirements register has been extended
to address the full product brief.

Major implemented changes awaiting final acceptance include:

- Expanded starting inventory.
- Additional collectible map items.
- Additional hidden events.
- Final score calculation.
- Gameplay achievements.
- Top-five leaderboard.

The requirements register, acceptance criteria and
traceability records provide supporting evidence.

Leaderboard privacy and detailed scoring rules
remain subject to client clarification.

## 3. Architecture changes

The inherited architecture is retained where practical.

New scoring, achievement and leaderboard components
separate gameplay calculations and data management
from rendering.

Immutable round statistics and round results provide
consistent inputs for scoring and achievement evaluation.

This separation supports deterministic unit testing.

The integrated implementation also introduces dedicated
collectible placement, temporary effects, player composure
and stamina, goose pressure states, difficulty-specific
rankings and independent round outcome evaluation.

These changes separate testable gameplay rules from
graphical presentation where practical.

The expanded menu, inventory and feedback components
support the additional gameplay features.

## 4. Project management changes

GitHub Issues and milestones provide a centralised
record of task allocation and planned delivery dates.

Pull requests and automated checks support integration.

Progress reviews record completed work, unresolved
dependencies and current blockers.

PR39 integration and successful main CI provide initial evidence of the integration process. Team review and issue closure remain outstanding.

## 5. Risk management changes

The inherited risk assessment has been extended
with takeover-specific risks and provisional ratings.

Relevant areas include inherited-code comprehension,
regression defects, integration dependencies,
repository access, privacy, licensing and testing.

Risk2 records provisional ratings, owners and
mitigation measures. Actual outcomes require review.

## 6. Change evidence

| Area | Original | Current working evidence |
|---|---|---|
| Requirements | Req1.pdf | docs/requirements/ |
| Architecture | Arch1.pdf | docs/architecture/a2/ |
| Project management | Plan1.pdf | docs/planning/ |
| Risk management | Risk1.pdf | docs/risk/risk2-draft.md |

## 7. Outstanding work

- Confirm outstanding client decisions.
- Review integrated gameplay and address verified defects.
- Finalise updated architecture diagrams.
- Review and update the risk assessment.
- Verify requirement-to-test traceability.
- Conduct user evaluation.
- Finalise all assessment reports and website links.

The final report must distinguish implemented changes
from proposals and provide precise links to the
original and updated documents.

## Requirements-driven corrective development

A review of the inherited non-violence requirements
identified a discrepancy in the initial A2 implementation.

The first extension introduced health and damage mechanics
to increase gameplay challenge. However, this approach
was inconsistent with the inherited design rationale.

The corrective design replaces physical health with
composure and injury-oriented interactions with goose
pressure. Player injury feedback was removed.

The change preserves existing movement, stamina, difficulty,
timing and round-outcome mechanisms, avoiding unnecessary
replacement of otherwise reusable components.

Affected implementation:

- PlayerVitals
- GoosePressure
- GooseCharge
- PressureRange
- RoundOutcome
- AdventureEvent
- GameScreen
- StatusPanel

The architecture and related automated tests were updated
to reflect the revised design.

This demonstrates requirements-driven iteration rather than
an unrestricted expansion of the inherited product.

## Interface refinement

Developer inspection identified overlapping text in the
status panel and inconsistent keyboard navigation.

The panel layout was adjusted and WASD navigation was
added to the pause menu while preserving existing controls.

These changes improve interface consistency without
introducing additional gameplay complexity.

Independent usability evaluation remains necessary.

## Design rationale and alternatives

### Requirements evolution

The inherited specification provided a useful foundation
but did not fully describe the expanded Assessment 2
product scope. Existing requirement identifiers were
retained to preserve traceability.

Replacing the specification entirely would be less suitable because it would obscure the relationship
between inherited requirements and new implementation.

The updated specification distinguishes implementation,
verification and client acceptance. Unresolved scoring,
privacy and gameplay interpretation decisions remain
explicit rather than being treated as approved.

### Architecture evolution

A complete rewrite was avoided because the inherited
project already provided working gameplay, rendering,
inventory and map infrastructure.

Scoring, achievements, leaderboard management and
timed effects were separated into dedicated components
to reduce dependence on graphical rendering and improve
deterministic testing.

The main limitation is that GameScreen still coordinates
substantial gameplay behaviour. Further separation may
improve integration testing and maintainability.

### Planning evolution

GitHub issues, pull requests and automated checks provide
a shared record of implementation and integration.

The original milestone schedule was retained as a
planning baseline. Subsequent progress reviews record
actual implementation progress and revised priorities.

The December practical sessions provide an opportunity
to obtain independent evaluation before the holiday
period.

### Risk evolution

The inherited risk identifiers were retained and extended
to address takeover-specific risks, including regression,
limited testability, licensing, evaluation recruitment,
privacy and cross-platform compatibility.

Automated verification reduces uncertainty about
software defects but does not remove usability,
licensing or interactive compatibility risks.

### Verification and remaining limitations

The evaluation candidate recorded 381 passing automated
tests and 29.22 percent line coverage.

The results support confidence in tested components,
but do not establish complete requirement satisfaction.

Independent evaluation, client clarification and final
licensing verification remain outstanding.


### 2026-12-07 gameplay update

Added boss gameplay, feeding indicators, pressure stacking, movement balancing and aspect-ratio correction.

Implementation commit: `1ebaab6e11d83c0e94d860d4fe45877e2de9907b`.

See `docs/planning/development-history/2026-12-07-boss-goose.md`.

## December 7 integrated changes

PR 47: active round playtime.
PR 48: final-wave boss, feeding indicators, independent
goose pressure, movement balancing and camera correction.

Affected documents include requirements, architecture,
implementation, testing, planning, risk and user evaluation.

The original A1 documents remain unchanged.
Final updated report URLs must be verified before submission.


### Latest verified development baseline (8 December 2026)

- Integrated baseline: `48b084d` (PR #52).
- Java 17 regression: 531 tests passed, with zero failures,
  errors or skipped tests.
- JaCoCo line coverage: 88.42%.
- Instruction coverage: 87.90%.
- Branch coverage: 76.22%.
- Five PR CI checks passed, including automated verification
  on Windows, macOS and Linux.
- Executable JAR integrity checks passed.
- Post-merge deployment and independent graphical runtime
  verification remain subject to confirmation.
- Asset licensing and independent user evaluation remain open.

These results supersede earlier verification snapshots for
the current development baseline. Historical results remain
valid for their respective versions.

The quality improvement phase increased the test suite from 411 to 531 tests and line coverage from 29.96% to 88.42%. The coverage-focused PR did not change production gameplay logic.


## 2026-12-08 — Leaderboard update

Customer clarification prompted persistent local rankings.


### 2026-12-08 gameplay balance update

Developer feedback motivated item balancing and two successive targeting-overlay refinements, followed by five manually accepted UI improvements.

Evidence: `docs/planning/development-history/2026-12-08-gameplay-balance.md`.


### 2026-12-08 version management

The intended current evaluation baseline is v1.6.0.
Earlier version references describe historical builds.
Release-specific verification and independent evaluation
must be recorded against the actual version tested.

Evidence: `docs/planning/development-history/2026-12-08-version-management.md`.

### 2026-12-08 website simplification

Removed the standalone website demonstration to prioritise
assessment deliverables and access to the actual game.
The Java game remains unchanged at v1.6.0.

Evidence: `docs/planning/development-history/2026-12-08-website-simplification.md`.


### 2026-12-08 maintenance reconciliation

Current game baseline: v1.6.0.
PR55 implements persistent local rankings under CD01.
PR56 provides balancing and interface improvements.
CI configuration and requirement/architecture traceability
have been updated. Licensing, independent evaluation and
final acceptance remain open.

Evidence: `docs/planning/development-history/2026-12-08-ci-traceability.md`.
