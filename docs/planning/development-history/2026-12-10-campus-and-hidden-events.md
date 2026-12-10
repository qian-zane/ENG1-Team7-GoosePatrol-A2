# Campus expansion and hidden event improvements

Date: 10 December 2026

Developer: Qian Cao

Source commit: `23d5c62180adce67a348fb0c570ea4910f339635`

## Motivation

The original campus became crowded as additional events,
collectibles and exploration mechanics were introduced.
Developer playtesting also identified unclear event feedback,
HUD obstruction and inconsistent targeting in the secret arena.

## Implemented changes

- Expanded the campus from 50 x 40 to 64 x 48 tiles.
- Increased the world area by 53.6%.
- Added woodland and lakeside exploration areas using existing assets.
- Connected six road seams using 18 additional path tiles.
- Introduced a secret garden challenge with temporary inventory.
- Added a secret garden achievement and reward mechanism.
- Reused targeting previews and player animation in the garden.
- Introduced spatial ambush, rain and quiet-corner mechanics.
- Improved event feedback and affected-goose highlighting.
- Relocated the supply station away from the campus edge.
- Restored the original local supply progress presentation.
- Decoupled the gameplay camera scale from the expanded map size.

## Design decisions

The main round duration and wave sizes were retained.
Ambushes reuse existing geese rather than increasing wave totals.
The secret arena uses a separate temporary inventory.
Existing artwork was reused rather than introducing new assets.

## Verification

Local automated regression results:

- Tests: 696
- Failures: 0
- Errors: 0
- Skipped: 0

### Coverage

- INSTRUCTION: 78.17%
- BRANCH: 68.75%
- LINE: 80.33%
- COMPLEXITY: 65.38%
- METHOD: 88.22%
- CLASS: 94.39%

Raw evidence:
`docs/testing/evidence/2026-12-10-campus-garden-checkpoint/`

Developer playtesting confirmed entry into the secret garden
and feeding interactions. The developer also accepted the
revised camera scale and supply station presentation.

## Outstanding verification

- Natural secret garden discovery without the debug shortcut.
- Complete treasure reward and campus return sequence.
- Expanded-map navigation and performance across platforms.
- Camera behaviour after window resizing and fullscreen changes.
- Difficulty and food balance through complete rounds.
- Independent user evaluation of the revised mechanics.
- Updated architecture and requirements traceability.
- Final licensing and submission review.

This checkpoint is not a public release or independent
user evaluation result.
