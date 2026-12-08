# Coverage improvements - 7 December 2026

## Changes
- Added targeted movement, keyboard input and UI scaling tests.
- Corrected directional key mapping in parameterised tests.
- Updated test dependencies.
- No production gameplay changes.

## Local verification
- Java 17.
- 441 tests passed.
- Zero failures, errors or skipped tests.
- Instruction coverage: 31.36%.
- Branch coverage: 33.13%.
- Line coverage: 33.15%.
- Method coverage: 49.08%.
- PlayerMovement line coverage: 65.85%.
- KeyboardInput line coverage: 81.25%.
- UiScale line coverage: 100%.

## Development history
Four directional-key tests initially failed because
the test key conversion returned an invalid keycode.
Explicit libGDX key constants resolved the failures.

## Limitations
Remote CI verification remains pending.
Automated coverage does not replace graphical
integration testing or independent user evaluation.

AI-assisted development executed and verified
locally by Qian Cao.
