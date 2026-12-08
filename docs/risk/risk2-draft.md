# Assessment 2 Risk Management

## Risk identification and assessment

The inherited Risk1 register contains fourteen risks.
Assessment 2 retains R1-R14 and adds R15-R24 to address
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
| R2 Schedule | v1.7 development candidate verified | M1 overdue; evaluation and reports outstanding |
| R4 Integration | Five relevant CI checks passed in PR56 and PR59 | Future integration failures |
| R5 Defects | 641 automated tests passed | Untested behaviour and usability |
| R8 Documentation | Nine PDF previews generated | Final consistency and visual review |
| R14 Licensing | Provenance and dependency review in PR60 | Redistribution obligations unresolved |
| R17 Testability | 90.87% line and 77.23% branch coverage | Graphical behaviour and untested paths |
| R18 Recruitment | Evaluation materials prepared | Approval, recruitment and results |
| R19 Privacy and ethics | Local leaderboard storage clarified | Research consent and data handling |
| R20 Deployment | Published v1.6.0 checksum verified | Future publication errors |
| R21 Balance | Resupply added; developer completed Hard mode | Independent difficulty calibration |
| R24 Compatibility | Three-platform automated checks passed | Interactive runtime verification |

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

The accompanying risk register preserves all 24 identifiers,
inherited ratings, current provisional ratings, mitigation
actions and residual evidence.

- [Risk register](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/main/docs/risk/risk-register.csv)
- [Licensing review](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/tree/main/docs/licensing)
- [Project issues](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/issues)


### Final v1.7.0 candidate verification

The versioned candidate was verified on 8 December 2026:
641 tests passed, with zero failures, errors or skips.
JaCoCo recorded 91.12% line, 77.44% branch, 90.56%
instruction, 73.11% complexity, 91.77% method and
95.83% class coverage.

Evidence: `docs/testing/evidence/2026-12-08-v1.7.0-candidate/`.
Tested revision: `2f2f103`.
Earlier coverage figures remain historical measurements.
Cross-process leaderboard persistence was manually confirmed
on macOS by the developer. Independent evaluation remains pending.
