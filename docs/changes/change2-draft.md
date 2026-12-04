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

The actual effectiveness of these practices will be
evaluated after further development.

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
