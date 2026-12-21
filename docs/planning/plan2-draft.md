# Assessment 2 Project Management Plan

## 1. Development approach

Team 7 adopts incremental development of the inherited
Team 2 game. Requirements, implementation, integration,
verification and documentation are coordinated through
GitHub Issues, milestones and pull requests.

The approach preserves working inherited functionality
while allowing changes to be reviewed and tested separately.

## Method selection and practical limitations

We compared four options [1][2]. A sequential (waterfall)
lifecycle suits stable requirements but would have placed user
evaluation after integration. Full Scrum assumes a stable team,
a product owner and regular ceremonies. Kanban suits uneven
availability but needs maintained WIP limits and a current board.
Iterative, issue-based development with versioned increments was
chosen as the closest fit to our constraints.

A sequential lifecycle was less suitable because inherited
behaviour and gameplay balance required repeated inspection.
Iterative development enabled early integration and corrective
feedback. Issue-based task tracking supported coordination
without requiring an unsupported claim of formal Scrum adoption.

Actual collaboration was uneven. PR43 and PR49 demonstrate
contributions outside the principal integration stream.
Pull request existence and successful CI checks do not establish
independent human approval. Outstanding reviews therefore remain
explicitly recorded rather than retrospectively marked complete.

## 2. Tools and responsibilities

| Tool | Purpose |
|---|---|
| GitHub Issues | Task allocation and acceptance tracking |
| Milestones | Internal delivery targets |
| Git branches and pull requests | Isolated changes and integration |
| GitHub Actions | Automated verification and publication |
| JUnit and Mockito | Regression and integration testing |
| JaCoCo | Structural coverage measurement |
| GitHub Pages | Publication of assessment deliverables |

Issue ownership represents allocated responsibilities,
not necessarily completed individual contributions.
Actual contributions are supported by commits, reviews,
documentation and evaluation evidence.

## 3. Original schedule and actual progress

Historical milestone snapshot: 8 December 2026.

| Milestone | Original target | Closed | Open |
|---|---|---:|---:|
| M1 Design and Planning | 6 Dec | 1 | 2 |
| M2 Core Implementation | 20 Dec | 8 | 4 |
| M3 Integration and Testing | 27 Dec | 1 | 2 |
| M4 User Evaluation | 3 Jan | 0 | 1 |
| M5 Final Deliverables | 8 Jan | 0 | 6 |
| Total | | 10 | 15 |

Official submission deadline: 11 January 2027, 12:00 UK time.

M1 has exceeded its internal target. Requirements approval
and architecture review remain open under issues #5 and #7.

Core implementation progressed ahead of the original
schedule, with an integrated candidate available on
4 December and subsequent improvements through 8 December.

A second snapshot taken on 21 December 2026 shows exactly the same
counts (10 closed, 15 open) although user evaluation (#23), the
persistent leaderboard (#15) and pause verification (#12) had
progressed in the meantime. Issue tracking was not maintained
after 8 December; progress was instead recorded in pull requests,
dated development-history notes and the delivery checklist. This
is a monitoring weakness: the issue board stopped reflecting
actual progress, and the team should close or update these
issues against their evidence before submission.

The issue closure rate in the 8 December snapshot was 40%. This measures tracked task
closure, not the percentage of software functionality
implemented or assessment marks achieved.

## 4. Revised internal schedule

The 4 December schedule revision prioritises evaluation
during the practical sessions of 7-11 December.

| Activity | Target | Current position |
|---|---|---|
| Integrated build review | 4-6 Dec | Candidate available |
| Ethics and evaluation preparation | 4-6 Dec | Materials prepared; authorisation to confirm |
| Initial user evaluation | 7-11 Dec | Four by 9 Dec; fifth on 14 Dec; seven by 18 Dec |
| Evidence-driven improvements | 12-20 Dec | Supply correction released; candidate refinements verified |
| Final integration and regression | 27 Dec | v1.7.4 candidate verified locally |
| Final reports and website | 8 Jan | Nine report previews consolidated |
| Official submission | 11 Jan | Outstanding |

These internal targets remain subject to team coordination,
evaluation authorisation and participant availability.

## 5. Integration and change control

Changes should be associated with an issue, developed
on a dedicated branch, tested and submitted through a
pull request. Failed checks must be investigated before
integration.

Requirement, architecture and test records should be
updated alongside relevant implementation changes.

Issues should only be closed when their acceptance
criteria are satisfied and supporting evidence is available.

## 6. Current development baseline

The current published delivery-review baseline is v1.7.3. Earlier v1.7.0, v1.7.1 and v1.7.2 baselines are retained for historical comparison.

PR55 introduced persistent local leaderboards following
customer clarification. PR56 refined gameplay balance
and interface feedback. PR57 introduced consistent
version metadata and executable naming.

PR58 simplified website navigation. PR59 updated CI
configuration and traceability. PR60 reviewed asset
provenance and dependency licence metadata.

Historical baselines recorded 641 tests for v1.7.0 and 723 for v1.7.1. Both v1.7.2 and v1.7.3 passed 732 tests. Seven user questionnaires are recorded; final acceptance remains incomplete.
Automated verification passed on Windows, macOS and Linux.
Independent graphical and usability acceptance remain
separate activities.

PR63 adds onboarding, tactical resupply, navigation,
animation and regression improvements. Developer acceptance
and automated verification were completed on 8 December.

The evaluation executable must be explicitly selected and
recorded before participant sessions.

## 7. Outstanding work and dependencies

| Issue | Remaining activity |
|---|---|
| #5, #7 | Requirements and architecture review |
| #11, #12 | Events and pause/resume acceptance |
| #15 | Leaderboard acceptance |
| #19, #20 | Gameplay balance and regression review |
| #22 | Outstanding licensing obligations |
| #23 | User evaluation: seven sessions completed 9-18 December; issue not yet updated |
| #24-#29 | Final reports and submission preparation |

The evaluation candidate should remain stable during
participant sessions. Subsequent corrective changes must
identify the affected version and verification evidence.

Final delivery depends on evaluation results, licensing
review, team approval, regression testing and submission
package verification.

## 8. Evidence and monitoring

- [Project issues](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/issues)
- [Project milestones](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/milestones)
- [Pull request history](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pulls?q=is%3Apr+is%3Aclosed)
- [Development records](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/planning/development-history)

## Historical plan evolution

Dated repository revisions provide evidence of changing
integration, verification and delivery priorities.
The retrospective index is maintained in
docs/planning/plan-evolution.md.

## 9. Delivery dependencies

Evaluation authorisation and a stable executable are prerequisites
for participant sessions. Evaluation findings inform corrective
changes, followed by regression testing and final report updates.

Licensing review and team approval must be completed before
the submission package is finalised.

## 10 December 2026 — Weather release checkpoint

Implemented and locally verified v1.7.2 dynamic weather.
The previous evaluation baseline remains preserved.
Packaging, release publication, automated verification and website deployment are complete for v1.7.2. Independent acceptance and final delivery remain outstanding.

## Consolidated v1.7.2 verification

Repository issue snapshot, 10 December 2026:

- Closed issues: 12
- Open issues: 15
- Total tracked issues: 27

These figures cover repository issues and are not
directly equivalent to the earlier milestone-only snapshot.

The v1.7.2 preview is published, documented and deployed.
Remaining work concerns independent evaluation,
licensing, team review and final delivery.

## Final acceptance and delivery planning

Remaining work prioritises mandatory functionality,
regression verification, runtime stability, independent
evaluation, licensing and deliverable consistency.

Significant corrections require an identified owner, review,
verification evidence and an updated issue status.
The team should agree an internal completion date before
the holiday where practical, retaining contingency time
before the formal submission deadline.

Final ownership and completion dates require team confirmation.


## 14 December 2026 release checkpoint

PR74 merged and v1.7.3 was deployed. All 732 automated tests
passed. Five questionnaires formed the earlier checkpoint; two additional v1.7.4 sessions on 18 December brought the total to seven. Final acceptance, licensing, runtime checks
and team approval remain outstanding.

## 15 December 2026 — Candidate delivery checkpoint

Candidate v1.7.4 passed 732 automated tests and eight
developer manual checks, with 91.53% line coverage and
76.82% branch coverage. Nine report previews, six
presentation slides and 75 registered assets are available.
Website packaging passed all six regression tests.

The published v1.7.3 baseline remains available.
Remaining dependencies include evaluation compliance confirmation, licensing clearance, interactive platform
acceptance and final team approval. These are not treated
as completed merely because development has progressed.


## 16 December 2026 — Java 17 verification

The subsequent candidate review recorded 732 passing tests,
91.57% line coverage and 76.93% branch coverage.
Eighteen developer-reported manual cases passed.
Independent acceptance and licensing clearance remain open.

## 21 December 2026 — v1.7.4 release

The audited reports were agreed and v1.7.4 was published as a
GitHub release from commit b325f4b after five CI checks passed.
PR72 was then merged to `main` and the website deployed; the
live download matches the release checksum. Submission remains.

## References

1. I. Sommerville, Software Engineering, 10th ed. Harlow: Pearson, 2016, ch. 2-3 (software processes; agile software development).
2. K. Schwaber and J. Sutherland, The Scrum Guide, November 2020. https://scrumguides.org/scrum-guide.html
3. Team 2, Plan1: Method Selection and Planning, ENG1 Assessment 1. https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/docs/Plan1.pdf
