# Assessment 2 Risk Management

## Risk identification and assessment

The inherited Risk1 register contains fourteen risks.
Assessment 2 retains R1-R14 and adds R15-R25 to address
takeover, regression, evaluation, deployment, privacy,
licensing and compatibility.

Likelihood and severity retain the inherited Low, Medium
and High classifications. Updated ratings remain provisional
until reviewed by the team. They are qualitative judgements,
not measured probabilities.

## Risk assessment matrix

Likelihood describes the assessed chance of occurrence;
severity describes the potential impact on functionality,
assessment delivery or compliance.

Low, Medium and High correspond to ordinal values 1, 2 and 3 [1].
Their product provides a prioritisation aid rather than a
statistical probability.

| Likelihood / Severity | Low | Medium | High |
|---|---|---|---|
| Low | 1 Low | 2 Low | 3 Medium |
| Medium | 2 Low | 4 Medium | 6 High |
| High | 3 Medium | 6 High | 9 Critical |

Scores 1-2 are Low (green), 3-4 Medium (yellow),
6 High (orange) and 9 Critical (red).

Current ratings are provisional. Residual risk should be
reassessed using demonstrated mitigation effectiveness.
Successful tests may reduce defect likelihood but do not
necessarily reduce the severity of a remaining defect.
High and Critical risks require prioritised mitigation and
explicit review before delivery. Ratings remain provisional.

A named risk owner monitors mitigation and escalation. On
21 December 2026 the team confirmed Qian Cao as owner of all
25 risks; the role column records which responsibility each
risk falls under. A single owner is itself a concentration
risk (R6, R22), so any member may raise a risk at any time.

## Residual risk review

Six proposed likelihood reductions reflect recorded integration,
documentation, version-control and regression evidence.
Severity remains unchanged. Previous ratings and individual
justifications are retained in the risk register.
These proposals require team review before final approval.

## Mitigation effectiveness

| Risk | Evidence | Remaining exposure |
|---|---|---|
| R1 Requirements | CD01, CD07 and CD08 confirmed | Eight client questions remain pending |
| R2 Schedule | v1.7.4 released on 21 December; evaluation completed | Live deployment and submission outstanding |
| R4 Integration | Five relevant CI checks passed for PR74 | Future integration failures |
| R5 Defects | 732 Java 17 tests and 18 planned developer checks passed | Independent gameplay acceptance |
| R8 Documentation | Nine PDF previews generated | Final consistency and visual review |
| R14 Licensing | Asset provenance, three source archives, exact FreeType revision and OpenAL licence recorded | Font, Cozy World and LGPL obligations unresolved; goose authorship team-confirmed |
| R17 Testability | v1.7.4, 19 Dec: 91.51% line; 76.89% branch (16 Dec: 91.57%; 76.93%) | Graphical behaviour and untested paths |
| R18 Recruitment | Seven valid questionnaires and seven consent records verified | Individual participation requirement and limited retest sample |
| R19 Privacy and ethics | Local leaderboard storage clarified | Consent verified; public reporting scope and data handling |
| R20 Deployment | PR73 pins the release artifact with a SHA256 check; v1.7.3 and v1.7.4 release downloads match their checksums; v1.7.4 approval recorded | Incorrect approval data or missing release would block (not corrupt) deployment |
| R21 Balance | Resupply added; developer completed Hard mode | Independent difficulty calibration |
| R24 Compatibility | Three-platform automated checks passed | Independent graphical runtime corroboration |

## Triggers and contingency for the highest current risks

| Risk | Early-warning trigger | Contingency if it occurs |
|---|---|---|
| R2 Schedule | v1.7.4 not live on the website by early January | Submit the verified v1.7.4 package and link the GitHub release; do not start new features |
| R5/R16 Defects and regression | Any red CI check, or a crash report from a tester | Revert to the last green tag; fix with a test before re-release |
| R6/R22 Team availability | No response to review requests within the agreed period | Raise it early with the module staff; keep work documented so others can continue it |
| R14 Licensing | No reply from asset authors before submission | Keep the assets (game use is permitted) and disclose the open redistribution question; replace raw files only with team agreement |
| R20 Deployment | Live site checksum differs from the release | The workflow fails and the previous site stays online; re-run after correcting the release |

## Remaining priorities

Version 1.7.4 was approved and released on 21 December 2026.
Before final submission: merge to `main` so the guarded
deployment runs, confirm the live checksum, and resolve or
disclose the outstanding licensing questions.

Keep the evaluation candidate stable during participant
sessions. Record subsequent corrective changes and their
verification against the relevant version.

## Ownership and review

Risk ownership was confirmed by the team on 21 December 2026
(owner: Qian Cao for all risks). Ratings remain provisional.
Successful mitigation evidence does not automatically
justify closing a risk.

The accompanying risk register preserves all 25 identifiers,
inherited ratings, current provisional ratings, mitigation
actions and residual evidence.

- [Risk register](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/risk/risk-register.csv)
- [Licensing review](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/licensing)
- [Project issues](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/issues)

## Weather-related usability risk

Risk: weather graphics obscure players, geese or navigation.

Mitigation: maximum one rendered cloud, reduced opacity and
size, intermittent appearances and an opening grace period.

Developer playtesting informed the mitigation. Residual
usability risk remains subject to independent evaluation.

## Consolidated v1.7.2 verification

The weather-related risk R25 is recorded in the risk
register. The single-cloud design mitigates the observed
visual obstruction but requires independent acceptance.

Historical v1.7.2 verification: 732 passing tests,
90.82% line coverage and
76.58% branch coverage.

Licensing, evaluation and team approval remain open.

## Final runtime risk review

Crashes, sustained memory growth, resource leaks and
functional regressions remain relevant release risks.
Automated regression results provide partial mitigation
evidence but cannot replace interactive runtime verification.

The runtime stability checklist records expected behaviour,
execution status, revision, environment and actual evidence.
Risks must not be closed solely because a test has been planned.
Residual exposure and unresolved licensing obligations remain
subject to final team review.


## v1.7.3 mitigation checkpoint

The supply placement correction addresses recorded visual
obstruction concerns. All 732 automated regression tests
passed, with 90.96% line coverage and 76.75%
branch coverage. Independent retesting and sustained runtime
verification remain outstanding. No risk is closed solely
because the regression suite passed.

### Release-specific dependency mitigation

OpenAL distribution risk was reduced by archiving the
LWJGL-3.4.3 tagged source, exact revision, build configuration
and cross-platform replacement instructions. External native
loading was demonstrated on macOS using the original binary.
An independent build failed; this remains a residual risk.
Inherited font and map redistribution permissions still
require documentary confirmation.

Existing risk ownership, ratings and historical milestone
status are not changed by this evidence update.

[Dependency replacement evidence](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/ba935b30b19919504c8776b6ee76ad595a634170/docs/licensing/dependency-replacement.md).

## References

1. I. Sommerville, Software Engineering, 10th ed. Harlow: Pearson, 2016, ch. 22 (risk management).
2. Team 2, Risk1: Risk Assessment and Mitigation, ENG1 Assessment 1. https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/docs/Risk1.pdf
