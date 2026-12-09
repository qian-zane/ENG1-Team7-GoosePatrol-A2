# Gameplay feedback improvements — 9 December 2026

## Motivation
Preliminary evaluation identified insufficient low-composure
warnings, short item-description display times and aiming
difficulties when using a trackpad.

## Implementation
- Added composure warning thresholds at 30 and 15.
- Added persistent text warnings and a subtle static danger border.
- Extended initial inventory guidance to eight seconds.
- Extended subsequent selection guidance to six seconds.
- Included item quantities and usage instructions.
- Improved targeting crosshair contrast and out-of-range feedback.

No changes were made to damage, item effects, cast range,
difficulty settings or target-selection rules.

## Verification
Added regression tests for warning thresholds and recovery.
Automated verification is required before commit.
Manual usability acceptance and independent re-evaluation
remain pending.

Implementation assisted by AI.

## Regression test maintenance
The initial test run completed 645 tests with two failures.
Both failures concerned outdated expected UI strings:
the inventory tooltip now includes item quantity, and the
out-of-range warning now reads "Move closer".
The corresponding assertions were updated without removing
tests or weakening their expected output checks.
