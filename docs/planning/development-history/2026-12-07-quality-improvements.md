# A2 quality improvements - 7 December 2026

## Baseline
- Commit: 8dbf3340d73a8e1cef6d95b5f83c16b81d2b4750
- Java 17
- 398 passing tests
- Line coverage: 29.60%
- Branch coverage: 30.15%

## Changes
- Aligned Golden Corn, Time Watch and Frozen Peas descriptions
  with their existing behaviour.
- Added seven targeted regression tests covering boss spawning,
  collision bounds, effect interactions and feeding behaviour.
- Integrated development release checks into CI.
- Preserved gameplay balance and the evaluation baseline.

## Verified results
- 405 tests passed; zero failures, errors or skipped tests.
- Line coverage: 29.80%.
- Branch coverage: 30.70%.
- Method coverage: 44.24%.
- JAR archive integrity passed.
- Development release checks reported zero errors.

## Limitations
- Graphical integration coverage remains limited.
- Licensing findings require separate resolution.
- Independent user evaluation remains outstanding.
- Remote CI verification is pending.
- Changes were AI-assisted and executed locally by Qian Cao.


## Second quality improvement batch

### Implementation
- Centralised boss feeding requirements in Difficulty.
- Added an optional metadata extension hook to Item.
- Preserved existing catalogue behaviour and gameplay settings.
- Prevented integer overflow in item quantities.
- Added six targeted extension and integration tests.

### Actual verification
- Java 17 clean build.
- Tests: 411
- Failures: 0
- Errors: 0
- Skipped: 0
- Development release checks passed.
- JAR SHA-256: `63d05aee6f66ae51b0b254a088a441c8001650cf5bb29cf602dbda7c51b00825`

### Coverage
- INSTRUCTION: 28.83%
- BRANCH: 30.93%
- LINE: 29.96%
- COMPLEXITY: 32.48%
- METHOD: 44.35%
- CLASS: 63.53%

### Limitations
- Metadata extensibility improved; complete one-class integration
  across icons, pickups and rendering is not yet demonstrated.
- Graphical runtime integration and independent evaluation remain pending.
- Licensing findings remain unresolved.
- AI-assisted implementation executed locally by Qian Cao.
- Remote CI and peer review remain pending.
