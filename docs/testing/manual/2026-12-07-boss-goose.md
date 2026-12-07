# Boss gameplay verification

## 2026-12-07: Boss geese and gameplay balancing

Developer: Qian Cao (qian-zane)

Implementation commit: 1ebaab6e11d83c0e94d860d4fe45877e2de9907b

### Implemented changes

- Added a larger boss goose to the final wave.
- Boss feeding requirements: Easy 6, Normal 10, Hard 15.
- Preserved the three-feed requirement for ordinary geese.
- Added feeding progress indicators for all geese.
- Added a distinctive boss label and gold border.
- Adjusted goose movement multipliers to 0.90, 1.10 and 1.35.
- Corrected world camera aspect ratio during resizing and fullscreen.
- Replaced shared goose pressure immunity with independent attack timing.
- Enabled cumulative pressure from multiple geese.
- Increased boss approach pressure by 50%.
- Increased boss charge pressure by 100%.
- Enabled boss charging behaviour.
- Added cumulative CALM loss feedback.

### Design rationale

The boss provides a distinct final-wave challenge without increasing
the number of geese in the wave. Feeding indicators communicate
progress. Independent attacks make surrounding geese meaningful.
Camera resizing preserves world-space proportions.

### Development iterations

The first boss overlay patch accidentally removed two Java
statements, causing compilation errors. Both were restored.
Normal goose indicators were subsequently added following
developer feedback.

The original global pressure cooldown test failed after the
intentional behaviour change. It was replaced with tests for
independent attacks, while existing PlayerVitals cooldown
tests were retained.

### Verification

- Java 17 clean test and build: successful.
- Automated tests: 398 passed, 0 failures, 0 errors, 0 skipped.
- Developer-reported macOS gameplay checks: successful.
- Fullscreen aspect ratio correction: developer-confirmed.
- Feeding indicators, movement and stacked pressure:
  developer-confirmed.
- Independent user evaluation remains outstanding.
- Windows and Linux graphical verification remains outstanding.

### Remaining considerations

Boss feeding counts and pressure multipliers are proposed
balancing parameters, not confirmed client decisions.
Formal user evaluation is needed to assess accessibility
and difficulty.

Golden Corn retains its existing three-feed behaviour.
Boss-specific item interactions and final-wave integration
require further targeted verification.

Implementation and documentation were AI-assisted and
executed and reviewed by Qian Cao.
