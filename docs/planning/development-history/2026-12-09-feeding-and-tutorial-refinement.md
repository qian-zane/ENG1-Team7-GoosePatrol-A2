# Feeding and tutorial refinement

Date: 9 December 2026
Implementation commit: `69f0e9e65411bc2ee573be65771fafb6258e555d`
Branch: feature/v1.7.1-evaluation-improvements

## Motivation

Improve onboarding, item selection, targeting clarity and
visual consistency following preliminary evaluation feedback
and developer inspection.

## Implemented changes

- Shared feeding target selection between preview and actual use.
- Compact item descriptions and selected-item information.
- Segmented actual and predicted feeding progress.
- Distinct gold pixel crown and progress bar for boss geese.
- Reduced visual prominence of valid-target rings.
- Seven-stage tutorial requiring both Q and E demonstrations.
- Updated tutorial controls and dynamic stage numbering.
- Pixel font filtering and integer-position rendering.
- Same-frame item selection restrictions during training.
- Removal of redundant Golden Corn distance calculation.

## Verification

- 672 automated tests passed.
- No failures, errors or skipped tests.
- Line coverage: 90.19%.
- Branch coverage: 77.31%.
- Feeding selection regression tests cover target limits,
  distance boundaries, tie rules and preview side effects.
- Tutorial, resupply, spawn safety and composure warning tests.
- Developer confirmed the revised visual presentation.
- Final same-frame restriction fix verified by automated tests.

## Limitations

The inherited font remains in use; redistribution licensing
requires separate verification.

Developer acceptance is not independent user evaluation.
The existing v1.7.0 evaluation baseline remains unchanged.
Cross-platform CI and independent retesting remain pending.

## Development assistance

Qian Cao directed the improvements and executed local builds,
tests and visual checks. AI assistance supported implementation,
test drafting, debugging and documentation.
