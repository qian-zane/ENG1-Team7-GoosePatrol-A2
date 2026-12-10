# A2 Module Interface Specification

Status: Proposed for team review
Version: 0.1

## Shared conventions

- Java 17 and existing libGDX dependencies.
- Preserve existing package structure where practical.
- Use gameplay delta time for temporary effects.
- Keep scoring and achievement logic independent of rendering.
- Avoid introducing unnecessary global state.
- Reset all round-specific state when restarting.

## Module contracts

| Producer | Consumer | Shared information |
|---|---|---|
| Inventory | Score System | Successful item uses |
| Goose System | Score System | Satisfied geese and completed waves |
| Hidden Event System | Score System | Triggered events and outcomes |
| GameTimer | Score System | Remaining gameplay time |
| Collectible System | Inventory | Collected item and quantity |
| Game Environment | Collectible System | Valid spawn positions |
| RoundStats | Achievement System | Final round statistics |
| Score System | EndScreen | Final score and score breakdown |
| Achievement System | EndScreen | Unlocked achievements |
| Leaderboard | EndScreen | Ranked top-five entries |

## Round lifecycle

1. Initialise inventory, timer, waves and round statistics.
2. Start in the paused state.
3. Update gameplay only while running.
4. Record successful gameplay actions.
5. Determine victory or defeat.
6. Evaluate achievements and calculate the final score once.
7. Display the final result.
8. Update the leaderboard according to the agreed privacy policy.
9. Reset round-specific state when restarting.

## Integration rules

- Existing successful item-use behaviour must be preserved.
- A collectible must not be collected more than once.
- A hidden event must not award repeated activation bonuses.
- Pausing must freeze gameplay and temporary effects.
- Final scoring must not execute repeatedly across render frames.
- Leaderboard storage follows CD01: persistent local nickname and score rankings per difficulty.

## Proposed new packages

- collectible
- score
- achievement
- leaderboard

Exact Java method signatures will be agreed after reviewing
the existing classes and their dependencies.

## Implemented interface review

Date: 4 December 2026
Source baseline: d7f3241

| Provider | Consumer | Implemented interface | Status |
|---|---|---|---|
| MapManager | GameScreen | getWorldBounds() | Implemented |
| MapManager | GameScreen | getCollisionManager() | Implemented |
| MapManager | Collectible system | createSpawnPositionFinder(Random) | Integrated in PR #39 |
| WorldBounds | GameScreen | clampX(), clampY() | Implemented |
| WorldBounds | GameScreen | cameraX(), cameraY() | Implemented |
| CollisionManager | SpawnPositionFinder | collidesWith(Rectangle) | Implemented |
| WorldBounds | SpawnPositionFinder | contains(Rectangle) | Implemented |
| Inventory | GameScreen | getUsed() | Implemented |
| GooseWaveManager | GameScreen | getGeeseSatisfied(), getWaveCount() | Implemented |
| GameTimer | GameScreen | getRemaining() | Implemented |
| GameScreen | RoundResult | calculate(...) | Implemented |
| RoundResult | AchievementManager | evaluate(), calculateBonus() | Implemented |
| RoundResult | ScoreCalculator | calculate(...) | Implemented |
| GameScreen | CoreMain | showEndScreen(RoundResult) | Implemented |
| CoreMain | Leaderboard UI | getLeaderboard() | Backend and UI integrated |
| Leaderboard | Leaderboard UI | qualifies(), submit(), getEntries() | UI integrated; privacy acceptance pending |

The implemented interfaces were reviewed against the Java
source signatures. Proposed interfaces remain subject to
implementation and team review.

## Boss and round timing interfaces

- GameTimer: active elapsed round duration.
- RoundResult: elapsed duration transferred to EndScreen.
- GooseWaveManager: final-wave boss configuration.
- Geese: configurable feeding capacity and boss identification.
- GoosePressure: independently timed approach pressure.
- GooseCharge: boss-specific charge pressure.
- PlayerVitals: independently timed goose pressure application.
- TacticalOverlay: normal and boss feeding indicators.


## Interface update — 8 December 2026

LeaderboardStorage loads and saves difficulty-specific
rankings through libGDX Preferences. DifficultyLeaderboards
coordinates the ranking instances and storage callbacks.
Leaderboard remains responsible for ranking logic.

GameplayBalance centralises starting stock, casting distance
and targeting rules. TacticalOverlay and InventoryView
present targeting, feeding and item-selection feedback.

These interfaces are implemented in PR55 and PR56.
Cross-process persistence acceptance remains outstanding.

## Interface update: 9 December 2026

| Provider | Consumer | Interface |
|---|---|---|
| FeedingTargets | Food items and GameScreen | select(Item, float, float, List) |
| ItemInput | GameScreen | updateSelection(); useSelected(boolean, float, float) |
| TutorialProgress | GameScreen | observeSwitch(boolean, boolean) |
| TutorialProgress | Training controls | previousDemonstrated(); nextDemonstrated() |
| SpawnPositionFinder | GameScreen | findNearby(Rectangle, float, float, List) |

These interfaces were introduced during v1.7.1 development and retained in v1.7.2. Cross-platform automated verification passed; independent interactive acceptance remains pending.

## Campus expansion interfaces

| Component | Responsibility | Integration |
|---|---|---|
| GardenArena | Optional challenge rendering and gameplay | GameScreen, shared GameTimer, temporary Inventory |
| SecretGardenChallenge | Discovery, challenge state and reward eligibility | GardenArena, Inventory, PlayerVitals |
| CampusEventZones | Spatial event activation, duration and local modifiers | AdventureEvent, GameScreen |
| EventFeedback | Event notices and visual feedback | GameScreen |
| Expanded campus TMX | Additional paths, exploration areas and obstacles | MapManager, CollisionManager, WorldBounds |

The garden returns an outcome to GameScreen. Rewards are applied through
SecretGardenChallenge, and the main round resumes unless its timer has expired.
The garden achievement is included during final score calculation.

Spatial events are updated during active gameplay. Their effects are distinct
from the global timed effects associated with inventory items.

The map expansion retains the existing map-loading and collision interfaces.
Real-map traversal and independent usability acceptance remain separate
from automated verification.

## Dynamic weather interface

| Module | Responsibility | Interface |
|---|---|---|
| PersistentWeather | Random weather scheduling and movement | initialise(width,height); update(delta); clouds() |
| GameScreen | Round lifecycle, rendering and activation coordination | drawPersistentWeather; drawStormCloud |
| CampusEventZones | Hidden rain and local movement effects | rain(); puddles(); playerMultiplier() |
