# Assessment 2 Risk Management

Project: Goose Patrol
Team: Team 7 (Nuketown)
Date: 4 December 2026
Version: 0.1
Status: Working draft for team review

## 1. Risk identification

The inherited Team N Risk1 document identifies fourteen
risks covering requirements, development, integration,
testing, communication, dependencies and submission.

Assessment 2 retains the original risk identifiers and
introduces R15-R24 to address takeover-specific risks,
expanded gameplay, evaluation, deployment and compliance.

## 2. Assessment method

Likelihood and severity retain the inherited three-level
classification: Low, Medium and High.

The updated ratings are provisional assessments of the
current development position rather than confirmed team
decisions or measured probabilities.

## 3. Risk register

See risk-register.csv for the original ratings, updated
ratings, mitigation measures and current evidence.

## 4. Review priorities

Immediate priorities are:

- R4: Complete integration and obtain CI evidence.
- R8: Synchronise technical documentation with source code.
- R18: Recruit approved evaluation participants.
- R19: Resolve privacy and ethics requirements.
- R20: Verify CI and website publication.
- R21: Evaluate gameplay balance and learnability.

## 5. Review and ownership

Risk ownership and ratings require team confirmation.

Review risks during integration, user evaluation and
final submission preparation. Record actual mitigation
outcomes separately from planned actions.

Passing tests reduce uncertainty but do not eliminate
software, usability or compatibility risks.

## 6. Baseline preservation

Original evidence: docs/assessment1/Risk1.pdf

Updated evidence: docs/risk/risk-register.csv

## Mitigation effectiveness review

| Risk | Observed mitigation evidence | Residual risk |
|---|---|---|
| R4 Integration | PR39 merged and main CI passed | Future integration regressions |
| R5 Defects | 381 automated tests passed | Untested behaviour and usability |
| R8 Documentation | Nine report previews available | Inconsistency and incomplete evidence |
| R10 Version control | Protected main and PR workflow | Incorrect merges or incomplete review |
| R11 Data loss | Baseline retained and commits pushed | Uncommitted local work |
| R17 Testability | Deterministic components separated | Low overall graphical integration coverage |
| R18 Evaluation | Candidate and evaluation materials prepared | Participant recruitment and consent |
| R20 Deployment | Main website deployment succeeded | Future publication or broken-link failures |
| R24 Compatibility | Three-platform automated verification | Interactive runtime compatibility |

Risk ratings remain provisional until team review.

Successful mitigation evidence reduces uncertainty
but does not automatically justify closing a risk.

## Evaluation baseline risk review

Outstanding risks:

- Increased goose pressure may reduce novice completion rates.
- Boss feeding requirements may create difficulty imbalance.
- Different evaluation builds may invalidate comparisons.
- Automated platform checks do not establish GUI compatibility.
- Unresolved client decisions may affect acceptance.
- Incomplete licensing review may affect redistribution.

Mitigation includes independent evaluation, consistent revision
tracking, manual platform checks, client clarification and
team review before final submission.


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

Automated testing reduces regression risk but does not eliminate usability, graphical compatibility or licensing risks. Eight experimental tests were retained separately after one rendering assertion failed.


## 2026-12-08 — Leaderboard update

Limit stored data to nicknames and scores. Handle save failures; atomic disk recovery remains unverified.


### 2026-12-08 gameplay balance update

Resource balancing and clearer feedback mitigate usability risks. Difficulty calibration and score comparability remain open considerations.

Evidence: `docs/planning/development-history/2026-12-08-gameplay-balance.md`.


### 2026-12-08 version management

The intended current evaluation baseline is v1.6.0.
Earlier version references describe historical builds.
Release-specific verification and independent evaluation
must be recorded against the actual version tested.

Evidence: `docs/planning/development-history/2026-12-08-version-management.md`.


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
