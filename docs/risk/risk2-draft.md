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

## Mitigation effectiveness

| Risk | Evidence | Remaining exposure |
|---|---|---|
| R1 Requirements | CD01, CD07 and CD08 confirmed | Eight client questions remain pending |
| R2 Schedule | v1.7.3 released and verified | Final evaluation, approval and submission outstanding |
| R4 Integration | Five relevant CI checks passed for PR74 | Future integration failures |
| R5 Defects | 732 Java 17 tests and 18 planned developer checks passed | Independent gameplay acceptance |
| R8 Documentation | Nine PDF previews generated | Final consistency and visual review |
| R14 Licensing | Asset provenance, three source archives, exact FreeType revision and OpenAL licence recorded | Font, Cozy World and LGPL obligations unresolved; goose authorship team-confirmed |
| R17 Testability | v1.7.4: 91.57% line; 76.93% branch | Graphical behaviour and untested paths |
| R18 Recruitment | Five valid questionnaires recorded | Two further participants and independent retesting |
| R19 Privacy and ethics | Local leaderboard storage clarified | Research consent and data handling |
| R20 Deployment | Published executable checksum verified | Future publication errors |
| R21 Balance | Resupply added; developer completed Hard mode | Independent difficulty calibration |
| R24 Compatibility | Three-platform automated checks passed | Independent graphical runtime corroboration |

## Remaining priorities

Before final submission, verify evaluation authorisation,
complete independent participant sessions, review outstanding
licensing obligations and reconcile the final assessment
documents with the actual tested executable.

Keep the evaluation candidate stable during participant
sessions. Record subsequent corrective changes and their
verification against the relevant version.

## Ownership and review

Risk ownership and ratings require team confirmation.
Successful mitigation evidence does not automatically
justify closing a risk.

The accompanying risk register preserves all 25 identifiers,
inherited ratings, current provisional ratings, mitigation
actions and residual evidence.

- [Risk register](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/b08e878c358aec12bd7a79ed6ab08be1ecc0c10e/docs/risk/risk-register.csv)
- [Licensing review](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/b08e878c358aec12bd7a79ed6ab08be1ecc0c10e/docs/licensing)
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
