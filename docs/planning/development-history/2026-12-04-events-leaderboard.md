# Hidden Events and Leaderboard Development

Date: 4 December 2026
Contributor: Qian Cao (qian-zane)

## Implementation changes

- Added session-only leaderboard interaction.
- Distinguished health depletion from timeout.
- Added health restoration.
- Added a temporary goose speed multiplier.
- Expanded two inherited event types into five distinct types.
- Integrated hidden events with the shared EffectManager.
- Added single-use event activation.
- Added event notification state.
- Added automated regression tests.

## Design rationale

Gameplay-time effects replace the inherited wall-clock
speed-event timing to improve pause consistency.

The leaderboard uses temporary session storage to minimise
privacy risks while client requirements remain unresolved.

## Outstanding work

- Verify leaderboard interaction on desktop.
- Verify all event locations and effects.
- Render event notifications in the HUD.
- Integrate secret duck achievement and score bonus.
- Verify goose boost status indicator.
- Confirm gameplay balance and client acceptance.
- Record actual automated and manual test results.

## Verified intermediate checkpoint

- Automated tests: 214
- Failures: 0
- Errors: 0
- Skipped: 0
- Gradle exit status: 0

## Subsequent development

- Added the DUCK_DISCOVERER achievement.
- Added a provisional 250-point discovery bonus.
- Preserved existing achievement and scoring interfaces.
- Connected duck discovery to round completion.
- Added a dedicated goose boost indicator.
- Added hidden event notifications.
- Added five achievement regression tests.
- Fixed test evidence collection on Apple Silicon.

Subsequent changes require a fresh build and verification.
