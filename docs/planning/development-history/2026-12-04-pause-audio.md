# Pause Menu and Audio Accessibility

## Problems identified during manual playtesting

- Difficulty label overlapped the Resume Game button.
- Feeding and attack sound effects were excessively loud.
- Audio preferences could not be adjusted during a round.
- Simultaneous feeding sounds could accumulate.

## Changes

- Expanded pause panel and separated heading and buttons.
- Added an in-game audio settings page.
- Added mouse-controlled music and sound volume sliders.
- Added keyboard volume adjustment and sound preview.
- Added mute and unmute controls.
- Routed goose sound effects through shared audio settings.
- Added minimum intervals between repeated sound effects.
- Retained round state while audio settings are open.

## Verification

Manual regression testing is required for layout,
audio levels, menu navigation and paused gameplay state.
