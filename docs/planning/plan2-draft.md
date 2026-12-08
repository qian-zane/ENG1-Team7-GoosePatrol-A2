# Assessment 2 Project Management Plan

Project: Goose Patrol
Team: Team 7 (Nuketown)
Version: 0.1
Date: 4 December 2026
Status: Working draft

## 1. Development approach

The team adopts an iterative development approach,
building upon the inherited Team N project.

Development is organised around requirements,
implementation, integration, testing, user evaluation
and final delivery.

GitHub Issues and milestones provide a central record
of tasks, responsibilities and progress.

## 2. Tools and working practices

| Tool | Purpose |
|---|---|
| GitHub Issues | Task allocation and progress tracking |
| GitHub Milestones | Internal delivery targets |
| Git branches | Isolated development |
| Pull requests | Integration and change history |
| GitHub Actions | Automated build and verification |
| JUnit | Automated testing |
| JaCoCo | Test coverage measurement |
| GitHub Pages | Publication of project deliverables |

## 3. Schedule

| Milestone | Target | Issues |
|---|---|---:|
| Design and Planning | 6 Dec 2026 | 3 |
| Core Implementation | 20 Dec 2026 | 12 |
| Integration and Testing | 27 Dec 2026 | 3 |
| User Evaluation | 3 Jan 2027 | 1 |
| Final Deliverables | 8 Jan 2027 | 6 |

Official submission deadline: 11 January 2027.

Internal dates are planning targets and may be revised
following team progress reviews.

## 4. Task allocation

Responsibilities are recorded through GitHub Issues.

Each member should implement and test their allocated
features and contribute to the relevant documentation.

Task allocations remain provisional until confirmed
by the relevant team members.

## 5. Integration procedure

1. Select an allocated GitHub issue.
2. Update the local main branch.
3. Create a dedicated development branch.
4. Implement and test the change.
5. Open a pull request linked to the issue.
6. Resolve failed automated checks.
7. Review the change where appropriate.
8. Merge the verified change into main.
9. Update requirements and testing evidence.
10. Close the issue after its acceptance criteria are met.

## 6. Monitoring and control

The team should review outstanding issues, milestone
progress, dependencies and integration risks regularly.

Changes to scope, responsibilities or deadlines should
be documented with their rationale.

## 7. Current limitations

Four repository invitations were pending at the
4 December progress review.

Client clarification is still required for scoring,
achievements and leaderboard privacy.

Core implementation progressed ahead of the
original schedule. Evaluation and final acceptance
remain outstanding; revised targets appear below.

## Evidence

- GitHub Issues:
  https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/issues
- GitHub Milestones:
  https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/milestones
- Progress review: docs/planning/progress-2026-12-04.md

## Final documentation organisation

Target internal completion: 8 January 2027.

A dedicated documentation organisation branch will be used
after major feature integration.

Activities:

- Preserve inherited Assessment 1 deliverables.
- Separate development evidence from final deliverables.
- Consolidate duplicate documentation where appropriate.
- Provide clear documentation indexes.
- Validate architecture diagrams and requirement traceability.
- Produce final assessment PDFs.
- Verify website navigation and downloadable resources.
- Preserve accurate contribution and testing records.
- Validate the final submission archive.

Existing documentation paths will not be moved without
checking website and CI dependencies.

## Schedule revision: 4 December 2026

Core implementation has progressed ahead of the original
internal milestone targets.

The teaching team's announcement identifies the practical
sessions during 7-11 December as opportunities for user
evaluation with HCI support and potential participants.

Revised internal targets:

| Activity | Target |
|---|---|
| Integrated build review | 4-6 December |
| Evaluation preparation and ethics review | 4-6 December |
| Initial user evaluation | 7-11 December |
| Usability improvements | 12-20 December |
| Final integration and regression testing | 27 December |
| Final reports and website | 8 January |

These are proposed internal targets, subject to team
coordination and participant availability.

## Actual progress against the baseline

| Milestone | Original target | Current position |
|---|---|---|
| Design and planning | 6 December | Draft specification and architecture available |
| Core implementation | 20 December | Evaluation candidate integrated on 4 December |
| Integration and testing | 27 December | Initial integration complete; final regression pending |
| User evaluation | 3 January | Preparation prioritised for 7-11 December |
| Final deliverables | 8 January | Draft reports available; final approval pending |

Early implementation progress does not establish
completion of all acceptance criteria.

The remaining schedule prioritises independent
evaluation, corrective changes, final regression,
licensing verification and report preparation.

Task ownership recorded in GitHub represents planned
or current allocation, not necessarily completed
individual contribution.

Actual contributions must be supported by implementation,
review, documentation or evaluation evidence.

## 2026-12-07 integration milestone

PRs 47 and 48 have been integrated.
The gameplay baseline is recorded for independent evaluation.

Remaining work includes client decisions, user evaluation,
licensing review, cross-platform graphical verification,
report completion, team review and submission packaging.

Avoid unnecessary gameplay changes during evaluation.
Any subsequent changes must be recorded with their revision.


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

The automated testing improvement phase is complete. Remaining priorities are independent user evaluation, customer clarification, licensing and final reports.


### 2026-12-08 gameplay balance update

Gameplay balancing and developer UI refinement completed locally. Independent evaluation and final report consolidation remain planned.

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


### 2026-12-08 licensing evidence update

Asset provenance and runtime dependency metadata were
reviewed against Git history, local licences and Maven POMs.
The actual bundled font is VCR OSD Mono.
Website attribution and the asset register were updated.

QR_LICENSING remains partially verified. Outstanding
distribution obligations are recorded under issue #22.

Evidence: `docs/licensing/` and
`docs/planning/development-history/2026-12-08-licensing-review.md`.
