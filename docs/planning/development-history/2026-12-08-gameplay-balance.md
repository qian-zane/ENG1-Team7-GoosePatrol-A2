# Gameplay balancing and UI refinement

Date: 2026-12-08
Contributor: Qian Cao
Branch: feature/gameplay-balance

## Motivation

Developer playtesting identified excessive item availability,
unclear targeting distances and distracting visual feedback.

## Gameplay changes

- Difficulty-specific starting inventory.
- Oats targeting radius increased to 70 world units.
- Bread radius adjusted to 100 units with a maximum of three targets.
- Targeted items limited to a 220-unit casting distance.
- Invalid casts do not consume inventory.
- Timed effects cannot be refreshed prematurely.
- Mystery Potion selects randomly from available inactive effects.
- Picnic Basket limited to three distinct geese.
- Lost Backpack reward reduced to five oats and two bread.
- Existing scoring formula retained.

## UI design iterations

The first targeting overlay used prominent range circles
and a distance information panel. Developer feedback
identified excessive visual obstruction.

The revised design removed the large information panel
and introduced lighter targeting outlines and concise
out-of-range feedback.

A further refinement introduced:

- Clearer casting boundaries and subtle targeting-area fill.
- Numerical feeding progress for normal and boss geese.
- Temporary selected-item names and descriptions.
- Consistent dark-green HUD backgrounds.
- A smaller radar with its existing toggle retained.

## Verification

Intermediate regression results:

- 541 tests passed after initial resource balancing.
- 548 tests passed after effect and feeding-zone updates.
- 553 tests executed with three outdated backpack assertions failing.
- A subsequent run retained one outdated bread assertion.
- Backpack expectations were corrected to match the new rewards.
- Additional input integration tests were introduced.
- 555 tests passed before the final UI refinement.

Final clean build:

- Tests: 555
- Failures: 0
- Errors: 0
- Skipped: 0
- Coverage: INSTRUCTION: 85.93%; BRANCH: 74.26%; LINE: 87.33%; COMPLEXITY: 69.93%; METHOD: 88.04%; CLASS: 93.18%
- JAR size: 22652074 bytes
- JAR SHA-256: 45128bec242626f30a7d433434df4adb58998aaa2f075715bbb0baf6733300bb

## Manual verification

On 2026-12-08, Qian Cao reported successful manual
acceptance of all five final UI improvements.

This is developer-reported macOS verification, not
independent participant evaluation.

## Remaining limitations

- Difficulty balance requires independent playtesting.
- Windows and Linux graphical verification remains outstanding.
- Cross-process leaderboard persistence requires manual confirmation.
- Asset licensing review remains incomplete.
- Scores obtained under different gameplay balancing versions
  may not be directly comparable.

## AI assistance

AI assisted with design discussion, implementation suggestions,
test generation, debugging and documentation.
Qian Cao executed the changes, reviewed results and performed
the reported manual verification.
