# Change Report

## 2a. Processes, tools and conventions

**Inheritance and baseline control.** Team 7 (Nuketown) extended Team 2's Goose Patrol rather than rewriting it. The upstream repository was imported with full history and the starting point tagged as `a1-baseline`, so every A2 change can be identified with `git diff a1-baseline` and the original A1 reports remain published unchanged. A source index classifies each Java file as new, modified or removed relative to that tag [1].

**Change identification and prioritisation.** Candidate changes came from four sources: unimplemented A1 requirements (e.g. scoring, replay, collectible items), Product Brief obligations, developer play-testing and, later, user evaluation. Each was recorded as a GitHub Issue grouped into five dated milestones (M1-M5). Priority followed the MoSCoW levels already used in Req1, so Must requirements and defects affecting evaluation were scheduled before Could items such as FR_TOKENS.

**Branches, pull requests and review.** Work was developed on feature branches and integrated through pull requests: 48 PRs were opened, of which 47 were merged. Branch protection on `main` requires the `build-and-test` check to pass on an up-to-date branch and blocks force pushes, so no change reaches the published game without a green regression run [2]. Independent human review was weak: protection requires zero approvals, and only one PR records a formal approval. Review was therefore mostly author self-review plus automated checks; we report this as a process limitation rather than claim peer review.

**Regression and CI feedback.** JUnit 5, Mockito and JaCoCo run on every PR. Separate workflows check the Windows, macOS and Linux builds and the website package (see CI2). Failing checks were fixed before merging, and assertions were changed only when the intended behaviour had changed (Test2, 4b).

**Versions and documentation.** A single `projectVersion` in `gradle.properties` names the JAR, and evaluation sessions record which release each participant used (v1.7.2-v1.7.4). Requirements keep their A1 identifiers; decisions are logged as ADRs and customer decisions (CD01-CD11); dated development-history notes record alternatives and corrections. Links in the reports point to fixed commits so they still resolve after later edits.

**Alternatives.** A complete rewrite was rejected because the inherited rendering, movement, map and inventory code already worked and could be protected with regression tests. Formal Scrum was not adopted because the team could not sustain its roles and ceremonies (see 2b(iii)).

[Inherited baseline](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/a1-baseline); [Pull request history](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pulls?q=is%3Apr); [Development history](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/planning/development-history)

<!-- pagebreak -->

## 2b(i). Requirements

**Original:** [Req1](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/docs/Req1.pdf), Part a "Introduction" (PDF p.2); Part b "Statement of requirements": user requirements (p.3), functional (p.4) and quality requirements (p.5).

**Updated:** [Req2](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/docs/assessment2/Req2.pdf), sections "Scope and baseline", "Customer clarification", "Requirements elicitation and validation", "Detailed requirements", "Traceability and acceptance".

**What changed and why.** Req1 recorded scoring, replay, difficulty and collectible items as not implemented in A1, and stated under UR_NO_DATA that the game would have "no leaderboard". The A2 brief requires these features, so the specification had to change. All inherited identifiers were kept, so A1 and A2 can be compared row by row. Each requirement now carries an "A2 decision" (Retain, Extend, Amend, Implement, Review). The specification now holds 29 user, 28 functional and 19 quality requirements (76 in total). Each of the 47 system requirements has an acceptance criterion and a link to the user requirement(s) it serves.

| Area | Change | Justification and evidence |
|---|---|---|
| Inventory | FR_START_INVENTORY extended to five distinct starting types; FR_PICKUP_ITEMS adds five further collectible types | Brief obligation; CD02/CD03 record the interpretation (distinct types) still awaiting customer confirmation |
| Hidden events | Five spatial events with beneficial and adverse effects, not revealed before triggering | Brief obligation; Req1 client interview clarified the meaning of "hidden" |
| Scoring and achievements | FR_SCORE and FR_ACHIEVEMENTS defined with measurable inputs (time remaining, geese satisfied, waves, events, items used) | Makes the score testable; CD04/CD05 formula details pending |
| Leaderboard | New FR_LEADERBOARD; UR_NO_DATA and QR_NO_DATA amended to allow only local nickname and score storage | Customer decision CD01 (8 December 2026) confirmed rankings must persist |
| Outcomes | FR_JUDGEMENT allows early victory and composure-based defeat | CD07 and CD08 (8 December 2026) |
| Non-violence | Physical health and damage replaced by non-contact composure pressure | An early prototype conflicted with UR_NONVIOLENT and QR_NO_HARM |
| Deferred | FR_TOKENS / UR_TOKENS (Could) not implemented | Supply station provides limited resupply without an in-game economy |

**Alternatives considered.** For CD01 we compared session-only rankings (ADR019, the initial implementation), local persistence and an online leaderboard. Online rankings were rejected because they need accounts, a server and personal-data handling, which would contradict the purpose of UR_NO_DATA. Session-only storage met the original wording but not the customer's clarified intent. ADR023 records the change.

**Validation and limitations.** Three customer decisions are confirmed; eight (CD02-CD06, CD09-CD11) remain pending and are not treated as agreed. Traceability links exist for all 76 requirements, but exact passing test methods cover 36 of 47 system requirements and the 18 developer-reported acceptance cases cover 16. QR_NEWBIE and QR_WINNABLE are not shown to be met, because the evaluation did not record task-level outcomes. These gaps are listed in Req2 rather than closed by assumption.

[Acceptance criteria](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/requirements/acceptance-criteria.md); [Customer decisions](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/requirements/client-decisions.md); [Traceability](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/requirements/traceability.csv)

## 2b(ii). Architecture

**Original:** [Arch1](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/docs/Arch1.pdf) Sections 1-2 and Figures 1-2 (PDF pp.2-4), Section 3 and Figure 3 (p.4), Section 4 and Figure 4 (p.5), Sections 5-7 (pp.5-7).

**Updated:** [Arch2](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/docs/assessment2/Arch2.pdf) sections "Architectural style and abstraction", "Architectural responsibilities", "Significant design decisions", "Behavioural architecture", "Architectural evaluation" and Figures 1-8.

**What changed and why.** Arch1 described a game manager coordinating player control, game world, game logic and feedback, and named the collectible and scoring systems as future extensions (Section 2). A2 implements those extensions. Applying a lesson from our own (Team 7) A1 feedback, which criticised class diagrams that mixed architecture with low-level detail, Arch2 separates a component responsibility view from three smaller class views (core, world, items/results). It also adds two UML activity diagrams and two sequence diagrams for the new scoring and ranking behaviour.

| New or changed element | Responsibility | Reason for the design |
|---|---|---|
| RoundStats, RoundResult, ScoreCalculator, AchievementManager | Deterministic end-of-round calculation | Separated from rendering so scoring can be unit-tested without a graphics context (ADR004/005) |
| DifficultyLeaderboards, LeaderboardStorage | Ranking per difficulty; local persistence | Storage isolated behind one class so the CD01 change did not affect gameplay (ADR016/023) |
| GameplayBalance, FeedingTargets | Difficulty parameters; shared target selection | One targeting rule serves both item use and the on-screen preview, avoiding divergence (ADR024) |
| PlayerVitals, GoosePressure, GooseCharge | Stamina, composure, non-contact pressure | Replaced health/attack classes (ADR014/015 superseded by ADR021) |
| SupplyStation, TutorialProgress, PersistentWeather, GardenArena, SecretGardenChallenge | Resupply, onboarding, weather, optional challenge | Each owns its own state and timing; GameScreen only coordinates them |

**Alternatives and trade-offs.** We considered (a) adding all new behaviour directly to GameScreen, (b) a full restructuring into MVC or strict layers, and (c) extracting new responsibilities one at a time while keeping the inherited screen lifecycle. Option (a) was fastest but would have made the new rules untestable. Option (b) carried a high regression risk for inherited rendering and input code that had no tests. We chose (c), similar to the incremental "strangler" approach [3]. As a result, deterministic rules are well tested, but GameScreen (2,396 lines) still coordinates rendering, input and subsystem updates, and remains the main maintainability risk.

**Extensibility.** A new item type needs a subclass of Item plus a catalogue entry in ItemCatalog. QR_EXTENSIBLE's "single new class" criterion is therefore only partly met (CD11 pending). New achievements and hidden events likewise need explicit registration.

[Design decisions](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/architecture/a2/design-decisions.md); [Module interfaces](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/architecture/a2/module-interfaces.md); [Source index](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/implementation/a2-source-index.csv)

<!-- pagebreak -->

## 2b(iii). Method selection and planning

**Original:** [Plan1](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/docs/Plan1.pdf) "Method selection" and "Development and collaboration tools" (PDF p.2), "Alternative tools" and "Team Organisation" (p.3), "Project Overview and Planning Approach" (p.4), "Evolution of the Project Schedule" (p.5).

**Updated:** [Plan2](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/docs/assessment2/Plan2.pdf) Sections 1-8, including "Method selection and practical limitations", "Original schedule and actual progress" and "Revised internal schedule".

**What changed and why.** Plan1 described weekly Agile-influenced planning by eight members with a Monday meeting and a shared task board. For A2 the starting point was different: a working but unfamiliar codebase, a fixed external deadline, and evaluation sessions limited to the 7-18 December practicals. We kept iterative, issue-based development but changed three things. First, each increment ends in a versioned build that passes CI (v1.7.0-v1.7.4), so evaluation results can be tied to a specific executable. Second, evaluation was moved forward to the first available practical week instead of after "final" integration. Third, a schedule revision on 4 December added an explicit evidence-driven correction window (12-20 December).

**Why not other methods.** A sequential (waterfall) plan would have placed evaluation after integration, too late to act on findings. Full Scrum needs a stable team, a product owner and regular sprint ceremonies, none of which the team could sustain. Kanban-style issue flow fitted the uneven availability, but needs WIP limits and board maintenance that we did not keep up. We describe the approach as iterative, issue-based development with versioned increments and do not claim a named framework [4].

**Planned versus actual.** An integrated candidate existed on 4 December, ahead of the 20 December M2 target. User evaluation ran on 9, 14 and 18 December, ahead of the 3 January M4 target. Plan2 shows milestone tables on both dates. The 8 December snapshot (10 of 25 issues closed) and the 21 December snapshot are identical, although evaluation, the leaderboard and pause verification progressed in between. Issue tracking stopped being updated after 8 December, a monitoring failure we record rather than hide.

**Feedback-driven change (example).** Participants P02 and P04 (v1.7.2) reported that the minimap obscured the supply station. Commit [0f0dac7](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/commit/0f0dac7) unified the expanded-campus placement and moved its label. It was released as v1.7.3 through [PR74](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/74) after 732 tests and five CI checks passed. Neither v1.7.4 participant reported the problem again, but with n=2 this is weak evidence.

**Team participation.** Planned issue ownership is recorded separately from actual contribution. Since `a1-baseline`, 257 of 260 non-merge commits and 46 of 48 PRs were made from one account. PR43 and PR49 were contributed by another member. Commit counts do not measure all contribution (evaluation sessions, documentation and customer meetings also count), and they do not show that other members did nothing. However, the integration workload was concentrated, which is a planning and risk issue (R6 team member unavailable, R22 holiday availability).

[Milestones](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/milestones); [Issues](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/issues); [Plan evolution](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/planning/plan-evolution.md)

## 2b(iv). Risk assessment and mitigation

**Original:** [Risk1](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/docs/Risk1.pdf) "Risk Management Process" (PDF p.1) and the risk register R1-R14 (pp.2-4).

**Updated:** [Risk2](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/docs/assessment2/Risk2.pdf) sections "Risk identification and assessment", "Risk assessment matrix", "Residual risk review", "Mitigation effectiveness" and the detailed register.

**What changed and why.** Risk1 rated risks for a greenfield build. Taking over another team's code introduced new risks: inherited-code regression, persistent local data, evaluation recruitment and consent, release/website consistency, dependency licensing and concentrated workload. A2 keeps R1-R14 with their A1 ratings beside the updated ratings, and adds R15-R25. Ratings use an ordinal Low/Medium/High product as a prioritisation aid, not a probability. Each risk now has a responsibility role and a named owner; on 21 December 2026 the team confirmed Qian Cao as owner of all 25 risks. This addresses the A1 criticism of shared or unclear ownership, while R6/R22 record that a single owner concentrates workload.

| Risk | Trigger observed | Mitigation and outcome | Residual exposure |
|---|---|---|---|
| R20 release mismatch | Website and GitHub release served differently built JARs | [PR73](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/73) deploys the pinned release artifact after a SHA256 check; v1.7.3 downloads are byte-identical; the v1.7.4 guard also requires recorded approval | Wrong approval data or a missing release blocks deployment (fails safe) |
| R24 platform defects | macOS ARM64 runners unavailable | Switched to `macos-15-intel`; Windows, Ubuntu and Intel macOS pass | Apple Silicon only checked manually by the developer |
| R16 inherited regression | Interface changes broke two assertions (9 Dec) | Assertions corrected to the new intended behaviour; 732/732 now pass (Test2) | Branch coverage 76.89%; rendering not unit-tested |
| R1 requirement ambiguity | Leaderboard conflicted with UR_NO_DATA | CD01 obtained before implementation changed | 8 decisions pending |
| R14 licensing | OpenAL Soft (LGPL) bundled natively; font and kit redistribution terms | Sources archived; replacement mechanism tested; independent native rebuild failed | Issue #22 open |
| R6/R22 workload concentration | Most integration by one member | Work recorded in issues and history so others could take it over | Single named owner for all risks (confirmed 21 Dec) |

On 19 December 2026 all 732 Java 17 tests passed (91.51% line, 76.89% branch coverage). This lowers the likelihood of an undetected regression in tested logic, but it does not lower the severity of defects in untested rendering paths, so severities were left unchanged.

[Risk register](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/risk/risk-register.csv); [Licensing review issue #22](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/issues/22)

## References

1. Team 7, "A2 source index", Goose Patrol repository, commit 52b5ef0. https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/implementation/a2-source-index.csv
2. GitHub, "About protected branches", GitHub Docs. https://docs.github.com/en/repositories/configuring-branches-and-merges-in-your-repository/managing-protected-branches/about-protected-branches
3. M. Fowler, "Strangler Fig Application", martinfowler.com, 2004 (updated 2024). https://martinfowler.com/bliki/StranglerFigApplication.html
4. I. Sommerville, Software Engineering, 10th ed. Harlow: Pearson, 2016, ch. 2-3 (software processes and agile methods).
