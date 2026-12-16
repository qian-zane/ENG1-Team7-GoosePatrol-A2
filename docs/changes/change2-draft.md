# Assessment 2 Change Report

## 2a. Processes, tools and conventions

Team 7 (Nuketown) extended the inherited Team 2 Goose Patrol
implementation rather than replacing it. The original reports
and a1-baseline Git tag preserve the starting point.

GitHub Issues and milestones support planning and task tracking.
Feature branches isolate changes, while pull requests provide
review and integration points. GitHub Actions, JUnit and JaCoCo
provide repeatable build, regression and coverage evidence.

Requirements retain stable identifiers. Architecture decisions,
acceptance criteria, test cases and implementation changes are
linked through traceability records. Development history records
iterations, rejected alternatives and corrective changes.

Incremental development was selected over a complete rewrite
because the inherited rendering, movement, inventory and map
infrastructure already provided a usable foundation. This reduced
replacement effort and allowed existing behaviour to be checked
through regression tests.

Versioned releases distinguish development and evaluation
baselines. Individual contributions are supported by Git history
rather than inferred from planned issue ownership.

[Inherited baseline](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/a1-baseline)

[Development history](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/b08e878c358aec12bd7a79ed6ab08be1ecc0c10e/docs/planning/development-history)

## 2b(i). Requirements changes

**Original sections:** Req1 Part a (PDF p.2);
Part b, user requirements (p.3), functional requirements
(p.4) and quality requirements (p.5).

Req1 specified two starting items, two hidden events,
a five-minute timer and no leaderboard. Scoring, replay,
difficulty selection and collectible items were recorded
as unimplemented A1 requirements. A2 extends these areas
while retaining the original identifiers and non-violence
constraint. UR_NO_DATA and QR_NO_DATA require particular
review because local persistent rankings change the
original storage restriction.

### Document comparison

Updated sections: Scope and baseline; Customer clarification; Detailed requirements; Traceability and acceptance; Additional usability refinements.

[Original Req1](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/docs/Req1.pdf)

[Updated requirements specification](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/b08e878c358aec12bd7a79ed6ab08be1ecc0c10e/docs/requirements/req2-draft.md)

[Acceptance criteria](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/b08e878c358aec12bd7a79ed6ab08be1ecc0c10e/docs/requirements/acceptance-criteria.md)

[Requirements traceability](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/b08e878c358aec12bd7a79ed6ab08be1ecc0c10e/docs/requirements/traceability.csv)

The updated specification retains inherited identifiers and
distinguishes 29 user, 28 functional and 19 quality requirements.
Acceptance criteria make expected behaviour more explicit.

| Requirement area | Change and justification |
|---|---|
| Inventory and feeding | Extend starting resources, collectible items and targeting rules to support tactical decisions. |
| Hidden events | Introduce beneficial and adverse spatial interactions to reward exploration. |
| Scoring | Record round statistics, achievements and efficient resource use to provide meaningful feedback. |
| Leaderboard | Persist separate top-five rankings for each difficulty following customer clarification. |
| Round outcomes | Permit early victory and composure-based defeat rather than requiring every round to expire. |
| Difficulty | Introduce difficulty-specific waves, resource allocation and goose behaviour. |
| Accessibility | Add feeding counts, targeting indicators, warnings and clearer objectives. |

### Non-violent gameplay

An early implementation introduced physical health and damage.
Review against the inherited non-violence requirements identified
a conflict with the intended family-friendly design.

Physical injury was replaced with non-contact composure pressure.
Existing movement, stamina and round-outcome infrastructure was
retained where appropriate. Removing all adverse interactions
was considered but would have reduced gameplay challenge.

### Persistent rankings

Session-only rankings initially avoided persistent storage.
Customer clarification CD01 established that rankings should
survive application restarts.

Local nickname and score storage was selected instead of online
accounts because networked rankings would introduce additional
infrastructure and privacy concerns.

Automated persistence tests and developer macOS verification
support the implementation. Independent acceptance remains open.

### Scope and acceptance

Optional token-based purchasing (FR_TOKENS) is not implemented.
It remains a documented Could-priority requirement.

Customer decisions CD01, CD07 and CD08 clarify persistence,
composure and early termination. Unresolved interpretations
remain recorded separately rather than being treated as agreed.

All 76 requirements have traceability links, but these links
do not establish complete acceptance. Independent usability, licensing and remaining requirement-level verification are outstanding.

## 2b(ii). Architecture changes

**Original sections:** Arch1 Sections 1-2, Figures 1-2
(PDF pp.2-4); Section 3, Figure 3 (p.4);
Section 4, Figure 4 (p.5); Sections 5-7 (pp.5-7).

Arch1 identified collectible and scoring systems as future
extensions. A2 implements these responsibilities and extends
the original component, activity, class and traceability
models. The original Feedable abstraction is retained
where applicable. Composure replaces physical injury,
consistent with the non-violent design evolution already
documented in Arch1 Section 7.

### Document comparison

Updated sections: Architectural responsibilities; Significant design decisions; Behavioural architecture; Architectural evaluation.

[Original Arch1](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/docs/Arch1.pdf)

[Updated architecture](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/b08e878c358aec12bd7a79ed6ab08be1ecc0c10e/docs/architecture/a2/arch2-draft.md)

[Design decisions](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/b08e878c358aec12bd7a79ed6ab08be1ecc0c10e/docs/architecture/a2/design-decisions.md)

[Module interfaces](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/b08e878c358aec12bd7a79ed6ab08be1ecc0c10e/docs/architecture/a2/module-interfaces.md)

The Java/libGDX stack and principal inherited infrastructure
were retained. New responsibilities were extracted into
components that can be tested independently.

| Component | Architectural rationale |
|---|---|
| RoundStats and round results | Provide consistent state for scoring and presentation. |
| Scoring and achievements | Separate calculation from rendering. |
| LeaderboardStorage | Isolate persistent storage from gameplay. |
| GameplayBalance | Centralise difficulty and targeting rules. |
| GoosePressure and GooseCharge | Separate pressure and threatening behaviour. |
| TacticalOverlay and InventoryView | Separate presentation responsibilities from game integration. |
| PersistentWeather | Isolate intermittent ambient weather timing and movement. |

A monolithic extension of GameScreen was considered but would
increase coupling and complicate testing. Extracting specific
responsibilities provides a compromise between maintainability
and the regression risk of extensive refactoring.

GameScreen remains a substantial integration component.
Further decomposition is a potential future improvement.

### Navigation and resource management

Developer testing identified geese becoming trapped near
buildings. Obstacle-aware navigation was introduced, followed
by throttled visibility checks and allocation optimisation
to address observed stuttering.

Mandatory rest periods and a coin-based shop were not pursued.
A tactical supply station instead provides limited resupply
through an interruptible stationary interaction and cooldown.

### Spatial events and weather

The campus expanded from 50 x 40 to 64 x 48 tiles. Spatial
hidden events replaced global effects, and the secret garden
introduced an optional challenge with separate temporary
inventory and controlled rewards.

The larger map supports exploration while retaining the
five-minute round structure.

The initial persistent five-cloud weather prototype obstructed
gameplay during developer testing. It was replaced by one
intermittent moving cloud with an opening grace period and
a reduced visual footprint. Ambient weather is separated from
the inherited rain event's gameplay effects.

[Campus expansion evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/23d5c62)

[Weather refinement and integration](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/71)

### Source inheritance

The latest source index records 62 new, 24 modified
and one removed Java file relative to A1. The initial
29 annotated files were supplemented by two further
comment-only annotations.

The contextual source diff supplements these annotations.
File-level classification does not imply individual authorship
of inherited code.

[Source annotation review](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/b08e878c358aec12bd7a79ed6ab08be1ecc0c10e/docs/implementation/a2-source-index.csv)

## 2b(iii). Method selection and planning changes

**Original sections:** Plan1 Method selection and
Development and collaboration tools (PDF p.2);
Alternative tools and Team Organisation (p.3);
Project Overview and Planning Approach (p.4);
Evolution of the Project Schedule (p.5).

A1 reported inconsistent independent PR review, declining
issue-tracking consistency and late integration. A2 retains
iterative planning but adds automated verification,
versioned delivery checkpoints and explicit evidence
of integration and acceptance.

### Document comparison

Updated sections: 1-7, covering development approach, responsibilities, schedule, change control and outstanding work.

[Original Plan1](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/docs/Plan1.pdf)

[Updated Plan2](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/b08e878c358aec12bd7a79ed6ab08be1ecc0c10e/docs/planning/plan2-draft.md)

[Issues](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/issues)

[Milestones](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/milestones)

The inherited planning baseline was retained, with additional
work for integration, regression testing, evaluation and
delivery. Integrated gameplay became available in early
December, ahead of the original 20 December implementation
target.

Iterative development was selected because gameplay balance,
navigation and interface usability required practical feedback.
A single final integration phase would have delayed discovery
of inherited-code and compatibility problems.

Developer observations motivated improvements to onboarding,
targeting, inventory presentation and navigation. These
observations are distinguished from independent user evaluation.

The v1.7.0 and v1.7.1 baselines preserve earlier iterations.
The v1.7.2 release preserves the weather refinement. The v1.7.3 release corrects supply visibility following recorded usability concerns.

A controlled evaluation baseline is preferable to unrestricted
feature development because results from different revisions
may not be directly comparable. Subsequent corrections should identify the affected revision,
expected behaviour, regression tests and observed results.
Changes should be monitored for functional regressions,
resource-management problems and unintended effects.
Unnecessary redesign is avoided during final acceptance.

Participants P02 and P04 reported supply obstruction. Commit 0f0dac7 unified expanded-campus placement logic and moved the label below the crate. The original progress interaction was retained. Developer visual verification and 732 regression tests passed. Independent retesting remains pending.

[Correction and release integration](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/74)

Planned issue ownership and actual contributions are recorded
separately. Final team review and individual evaluation
responsibilities remain outstanding.

## 2b(iv). Risk assessment and mitigation changes

**Original sections:** Risk1 Risk Management Process
(PDF p.1) and original risk register (pp.2-4).

The revised register retains inherited integration,
software-defect, testing, documentation, data-loss,
dependency, submission and legal risks. A2 adds
takeover-specific regression, persistent-data privacy,
evaluation and release-consistency considerations.
Residual risks remain open where evidence is incomplete.

### Document comparison

Updated sections: Risk identification and assessment; Mitigation effectiveness; Remaining priorities; Ownership and review.

[Original Risk1](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/docs/Risk1.pdf)

[Updated Risk2](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/b08e878c358aec12bd7a79ed6ab08be1ecc0c10e/docs/risk/risk2-draft.md)

[Detailed risk register](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/b08e878c358aec12bd7a79ed6ab08be1ecc0c10e/docs/risk/risk-register.csv)

| Risk | Mitigation and residual exposure |
|---|---|
| Inherited-code regression | Incremental extension and automated regression tests; uncovered paths remain. |
| Integration failure | Branches, pull requests and automated checks. |
| Requirement ambiguity | Customer decision register and acceptance criteria; unresolved interpretations remain. |
| Privacy | Local nickname and score storage instead of online accounts. |
| Cross-platform defects | Automated platform checks passed; graphical checks were developer-reported. Independent corroboration remains outstanding. |
| Asset licensing | Asset register and attribution records; redistribution permissions remain unresolved. |
| Evaluation recruitment | Structured protocol and anonymous participant identifiers; five questionnaires recorded; remaining sessions and retesting outstanding. |
| Visual obstruction | Reduced weather footprint and frequency following developer testing. |
| Delivery inconsistency | Versioned executable, checksum verification and controlled website deployment. |

The v1.7.4 Java 17 regression suite passed 732 tests without failures, errors or skips. Line coverage was 91.57% and branch coverage 76.93%. These measurements support
confidence in tested behaviour but do not establish complete
requirement satisfaction.

The website initially served a separately built executable
whose checksum differed from the release asset. PR73 changed
deployment to use the verified release artifact. Subsequent
verification confirmed byte-identical website and release
downloads.

[Delivery consistency correction](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/73)

[Licensing review](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/issues/22)

Release-specific OpenAL source and build configuration
were archived to improve provenance without destabilising
the candidate. Independent rebuilding failed; distribution
permissions and final approval remain outstanding.
