# Assessment 2 Implementation Report

Project: Goose Patrol
Team: Team 7 (Nuketown)
Date: 4 December 2026
Status: Working draft

## Implementation status

The inherited Team N implementation has been extended
with the following functionality:

- Five distinct starting item types.
- Five additional collectible item types.
- Five hidden event types.
- Player health, stamina and sprinting.
- Goose attack and charge behaviour.
- Three difficulty settings.
- Score calculation and achievements.
- Difficulty-specific top-five leaderboards.
- Expanded inventory, menus and gameplay feedback.
- Collision-aware movement and collectible placement.
- Audio controls and temporary gameplay effects.

The integrated implementation is available in PR #39.

## Verification

The clean-build verification at revision 537e5bc recorded 377 passing automated tests, with no failures, errors or skipped tests.

Developer-reported manual regression testing covers
16 integrated gameplay scenarios.

The executable JAR has been built and its archive
integrity checked.

## Outstanding limitations

- Client confirmation of scoring and privacy decisions.
- Independent user evaluation and gameplay balancing.
- Windows and Linux runtime compatibility.
- Final Java 17 runtime verification.
- Final dependency and asset licensing review.
- Complete requirement acceptance and integration review.

Leaderboards currently use session-only storage.

## Third-party software and assets

Inherited attribution and licence notices are retained.

The updated asset register and preliminary licensing
review are available under docs/licensing.

New item icon and background music generation scripts
are retained under tools.

AI-assisted development must be disclosed accurately
in accordance with the assessment requirements.

Final licensing compliance remains subject to review.
