# Tutorial improvements — 9 December 2026

## Motivation
Preliminary user evaluation identified unclear introductory guidance.
Developer observation identified poor visibility of the training goose.
The tutorial was expanded to demonstrate essential gameplay interactions.

## Changes
- Six sequential training stages: movement, selection, feeding,
  sprinting, collection and resupply.
- Nearby training targets with collision-aware placement.
- Feeding restricted to the appropriate training stage.
- Collection and resupply advance training through actual interactions.
- Existing three-second supply interaction retained.
- Competitive gameplay remains separate from training.
- Tutorial can be skipped using Escape.

## Verification
Automated regression tests executed before commit.
Manual usability acceptance and independent re-evaluation remain pending.

## Evaluation integrity
Version 1.7.0 remains the original evaluation baseline.
These changes are not evidence that previously identified usability
problems have already been resolved.

Implementation assisted by AI.

## Supply location refinement
The training supply station uses the same fixed location as normal
gameplay, rather than spawning near the player. The minimap becomes
visible during the resupply stage to teach navigation and resupply
together. This preserves spatial familiarity with the campus.

## Directional guidance and control visibility
- Added a player-relative directional arrow for feeding,
  collection and resupply objectives.
- Added a persistent training control panel with stage-specific
  highlights and live keyboard/mouse feedback.
- Retained the normal campus supply location.
- Allowed explicit mouse selection of the Oats inventory slot.
- Restricted training feeding to Oats.
- Directional guidance indicates bearing, not an obstacle-aware route.

Manual visual and usability verification remains pending.

## Visual refinement
Following developer visual inspection:
- Replaced the line-based directional arrow with pixel-art chevrons.
- Gave SHIFT a dedicated wide keycap with live pressed-state feedback.
- Relocated the radar to the lower-left corner.
- Reduced the tutorial panel size and separated it from the top HUD.
- Restricted aiming previews to the feeding stage during training.

Final layout and manual interaction verification remain pending.
