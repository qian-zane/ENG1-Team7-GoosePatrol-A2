# Requirements Specification Audit

Updated: 2026-12-08

Current working evidence for Req2 review. Historical versions remain in Git.

## requirements-register.csv

Records: 76

| ID | Priority | A1 Reported | A2 Decision |
| --- | --- | --- | --- |
| UR_AVATAR | Must | Yes | Retain |
| UR_GEESE | Must | Yes | Retain |
| UR_INVENTORY | Must | Yes | Extend |
| UR_FEED | Must | Yes | Retain |
| UR_GROUP | Must | Yes | Retain |
| UR_WIN_CONDITION | Must | Yes | Review |
| UR_TIMER | Must | Yes | Retain |
| UR_RESULT | Must | Yes | Extend |
| UR_PAUSE | Must | Yes | Retain |
| UR_COUNTERS | Must | Yes | Retain |
| UR_CONTROLS | Must | Yes | Review |
| UR_MAP | Must | Yes | Retain |
| UR_BOUNDS | Must | Yes | Retain |
| UR_EVENTS | Must | Yes | Extend |
| UR_WAVES | Must | Yes | Retain |
| UR_ACCESS | Must | Yes | Review |
| UR_NO_EXPERIENCE | Must | Yes | Review |
| UR_NONVIOLENT | Must | Yes | Retain |
| UR_PLAYABLE | Must | Yes | Verify |
| UR_NO_DATA | Must | Yes | Amend per CD01 |
| UR_THEME | Should | Yes | Retain |
| UR_MAINTENANCE | Should | Yes | Review |
| UR_RESTART | Should | No | Verify |
| UR_STATS | Should | No | Review |
| UR_DIFFICULTY | Should | No | Review |
| UR_SCORE | Must | No | Implement |
| UR_MAP_ITEMS | Must | No | Implement |
| UR_TOKENS | Could | No | Review |
| UR_MUSIC | Could | No | Review |
| FR_AVATAR | Must | Yes | Retain |
| FR_CONTROLS | Must | Yes | Review |
| FR_START_PAUSED | Must | Yes | Retain |
| FR_PAUSE_KEY | Must | Yes | Verify |
| FR_TIMER | Must | Yes | Retain |
| FR_COUNTERS | Must | Yes | Retain |
| FR_START_INVENTORY | Must | Yes | Extend |
| FR_SINGLE_TARGET | Must | Yes | Retain |
| FR_MULTI_TARGET | Must | Yes | Retain |
| FR_ENEMY | Must | Yes | Retain |
| FR_WAVES | Must | Yes | Retain |
| FR_WAVE_COMPLETE | Must | Yes | Verify |
| FR_JUDGEMENT | Must | Yes | Extend |
| FR_EVENTS | Must | Yes | Extend |
| FR_EVENT_EFFECT | Must | Yes | Extend |
| FR_EVENT_HINT | Should | No | Review |
| FR_CAMPUS_MAP | Must | Yes | Review |
| FR_POCKET_MAP | Should | No | Review |
| FR_REPLAY | Should | No | Verify |
| FR_PICKUP_ITEMS | Must | No | Implement |
| FR_SCORE | Must | No | Implement |
| FR_LEVELS | Should | No | Review |
| FR_GOOSE_VAR | Should | No | Review |
| FR_BOSS | Should | No | Implement |
| FR_TOKENS | Could | No | Review |
| FR_MUSIC | Could | No | Review |
| QR_PLATFORM | Must | Yes | Verify |
| QR_DEV_SOFTWARE | Must | Yes | Verify |
| QR_STABLE | Must | Yes | Verify |
| QR_NO_DATA | Must | Yes | Amend per CD01 |
| QR_LICENSING | Must | Yes | Review |
| QR_ALERT | Must | Yes | Verify |
| QR_ACCESS_CUES | Must | Yes | Verify |
| QR_NEWBIE | Must | Yes | Verify |
| QR_WINNABLE | Must | Yes | Verify |
| QR_AVOID_EXTREME | Must | Yes | Verify |
| QR_PROGRESSION | Must | Yes | Verify |
| QR_OBJECTIVES | Should | Yes | Verify |
| QR_OUT_OF_BOUNDS | Must | Yes | Verify |
| QR_COLLISION | Must | Yes | Verify |
| QR_THEMATIC | Should | Yes | Verify |
| QR_NO_HARM | Must | Yes | Verify |
| QR_EXTENSIBLE | Must | Yes | Review |
| QR_DOCUMENTATION | Must | Yes | Review |
| QR_BONUS_SCORE | Could | No | Review |
| FR_ACHIEVEMENTS | Must | N/A | Proposed |
| FR_LEADERBOARD | Must | N/A | Implement per CD01 |

## requirement-links.csv

Records: 47

| System Requirement | Related User Requirements |
| --- | --- |
| FR_AVATAR | UR_AVATAR |
| FR_CONTROLS | UR_CONTROLS |
| FR_START_PAUSED | UR_PAUSE |
| FR_PAUSE_KEY | UR_PAUSE |
| FR_TIMER | UR_TIMER;UR_RESULT |
| FR_COUNTERS | UR_COUNTERS |
| FR_START_INVENTORY | UR_INVENTORY |
| FR_SINGLE_TARGET | UR_FEED |
| FR_MULTI_TARGET | UR_FEED;UR_GROUP |
| FR_ENEMY | UR_GEESE |
| FR_WAVES | UR_WAVES |
| FR_WAVE_COMPLETE | UR_WIN_CONDITION |
| FR_JUDGEMENT | UR_RESULT |
| FR_EVENTS | UR_EVENTS |
| FR_EVENT_EFFECT | UR_EVENTS |
| FR_EVENT_HINT | UR_EVENTS |
| FR_CAMPUS_MAP | UR_MAP;UR_THEME |
| FR_POCKET_MAP | UR_MAP |
| FR_REPLAY | UR_RESTART |
| FR_PICKUP_ITEMS | UR_MAP_ITEMS |
| FR_SCORE | UR_SCORE |
| FR_LEVELS | UR_DIFFICULTY |
| FR_GOOSE_VAR | UR_STATS |
| FR_BOSS | UR_STATS |
| FR_TOKENS | UR_TOKENS |
| FR_MUSIC | UR_MUSIC |
| QR_PLATFORM | UR_PLAYABLE |
| QR_DEV_SOFTWARE | UR_PLAYABLE |
| QR_STABLE | UR_PLAYABLE |
| QR_NO_DATA | UR_NO_DATA |
| QR_LICENSING | UR_PLAYABLE |
| QR_ALERT | UR_ACCESS |
| QR_ACCESS_CUES | UR_ACCESS |
| QR_NEWBIE | UR_NO_EXPERIENCE |
| QR_WINNABLE | UR_WIN_CONDITION |
| QR_AVOID_EXTREME | UR_WIN_CONDITION;UR_DIFFICULTY |
| QR_PROGRESSION | UR_WAVES;UR_WIN_CONDITION |
| QR_OBJECTIVES | UR_RESULT;UR_WIN_CONDITION |
| QR_OUT_OF_BOUNDS | UR_BOUNDS |
| QR_COLLISION | UR_BOUNDS |
| QR_THEMATIC | UR_THEME |
| QR_NO_HARM | UR_NONVIOLENT |
| QR_EXTENSIBLE | UR_INVENTORY;UR_EVENTS;UR_STATS |
| QR_DOCUMENTATION | UR_MAINTENANCE |
| QR_BONUS_SCORE | UR_SCORE |
| FR_ACHIEVEMENTS | UR_SCORE;UR_RESULT |
| FR_LEADERBOARD | UR_SCORE;UR_NO_DATA |

## traceability.csv

Records: 47

| Requirement ID | Description | Baseline Status | Implementation Reference | Planned Test ID | Verification Status | A2 Implementation Status | Actual Test Evidence |
| --- | --- | --- | --- | --- | --- | --- | --- |
| FR_START_INVENTORY | Initial inventory | Partial | Inventory.java; ItemCatalog.java | TC001 | Partial verification; final acceptance pending | Five starting item types implemented | Automated tests available; final gameplay verification pending; Developer-reported integrated regression: REG03 |
| FR_PICKUP_ITEMS | Collectible map items | Partial | CollectibleManager; SpawnPositionFinder; GameScreen | TC002 | Partial verification; random placement criterion outstanding | Five additional collectible item types implemented | CollectibleManagerTest; SpawnPositionFinderTest; REG04 |
| FR_EVENTS | Hidden events | Partial | AdventureEvent.java; GameScreen.java | TC003 | Partial verification; final acceptance pending | Five distinct hidden events implemented | AdventureEventTest; EventInventoryIntegrationTest; Developer-reported integrated regression: REG05 |
| FR_EVENT_EFFECT | Beneficial and adverse effects | Partial | AdventureEvent.java; EffectManager.java; PlayerVitals.java | TC004 | Partial verification; final acceptance pending | Beneficial and adverse event effects implemented | AdventureEventTest; EventInventoryIntegrationTest; Developer-reported integrated regression: REG05 |
| FR_TIMER | Five-minute countdown | Implemented | GameTimer.java | TC005 | Partial verification | Retained | MT03; MT04; MT13 |
| FR_START_PAUSED | Initially paused game | Implemented | GameScreen.java | TC006 | Passed | Retained | MT02 |
| FR_PAUSE_KEY | Pause and resume | Implemented | GameScreen.java; PauseMenu.java; EffectManager.java | TC007 | Partial verification; final acceptance pending | Pause menu and gameplay-time effects implemented | MT03; MT04; EffectManager tests; Developer-reported integrated regression: REG09 |
| FR_WAVES | Goose wave progression | Implemented | GooseWaveManager.java | TC008 | Partial verification | Retained | MT07 |
| FR_WAVE_COMPLETE | Wave completion | Implemented | GooseWaveManager.java | TC009 | Passed | Retained | MT07 |
| FR_JUDGEMENT | Win and loss determination | Implemented | RoundOutcome.java; GameScreen.java; EndScreen.java | TC010 | Client clarification recorded; final acceptance pending | Victory, timeout and composure-depletion outcomes implemented | RoundOutcomeTest; REG12; CD07; CD08 |
| FR_SCORE | Final score calculation | Missing | ScoreCalculator.java; RoundStats.java; RoundResult.java; GameScreen.java; EndScreen.java | TC011 | Provisional implementation tested | Implemented with provisional rules | ScoreCalculatorTest; RoundResultTest; RoundBoundaryTest; MT09; MT14; Developer-reported integrated regression: REG12 |
| FR_ACHIEVEMENTS | Achievement system | Missing | AchievementManager.java; Achievement.java; RoundResult.java; EndScreen.java | TC012 | Provisional implementation tested | Implemented with provisional rules | AchievementManagerTest; RoundResultTest; RoundBoundaryTest; MT10; MT15; Developer-reported integrated regression: REG12 |
| FR_LEADERBOARD | Top-five leaderboard | Missing | Leaderboard.java; DifficultyLeaderboards.java; LeaderboardStorage.java; CoreMain.java; EndScreen.java | TC013 | Automated persistence tests passed; cross-process manual acceptance pending | Persistent local top-five rankings per difficulty | PR55; CD01; automated persistence regression; v1.6.0 automated suite |
| QR_PLATFORM | Cross-platform compatibility | Unverified | Gradle build; desktop launcher | TC014 | Three-platform automated build and test passed; interactive runtime verification incomplete | Executable JAR available | PR57 platform matrix; Ubuntu, Windows and macOS; Java 17; macOS developer runtime evidence |
| QR_STABLE | Gameplay stability | Unverified | Entire application | TC015 | Partial verification | Playable build available | MT01-MT15; Developer-reported integrated regression: REG01-REG16 |
| QR_NO_DATA | Privacy and data storage | Pending clarification | LeaderboardStorage; LeaderboardEntry; DifficultyLeaderboards | TC016 | Client conflict resolved; privacy verification partial | Local nickname and score persistence; no account registration required | CD01; PR55; persistence and malformed-data tests |
| QR_LICENSING | Third-party licence compliance | Partial | assets/licenses; docs/licensing/asset-register.csv | TC017 | Partial verification; final acceptance pending | Asset register prepared; licence review pending | Inherited notices and asset inventory |
| QR_ACCESS_CUES | Accessible gameplay cues | Unverified | StatusPanel; TacticalOverlay; InventoryView; GameScreen | TC018 | Developer UI review completed; full accessibility acceptance pending | Text labels, feeding counts, range feedback and HUD cues | PR56; developer-reported UI acceptance |
| QR_OUT_OF_BOUNDS | Map boundaries | Implemented | WorldBounds.java; GameScreen.java | TC019 | Passed for tested scenarios | Implemented and tested | WorldBoundsTest; MAP02-MAP05; Developer-reported integrated regression: REG10 |
| QR_COLLISION | Obstacle collision | Implemented | CollisionManager.java; GameScreen.java | TC020 | Passed for tested scenarios | Implemented and tested | CollisionManagerTest; MAP06; Developer-reported integrated regression: REG10 |
| QR_NO_HARM | Non-violent gameplay | Implemented | GameScreen; PlayerVitals; GoosePressure; GooseCharge | TC021 | Partial verification; final acceptance pending | Composure-based pressure mechanics implemented | Nonviolence review; pressure tests |
| QR_DOCUMENTATION | Code documentation | Unverified | Java source files | TC022 | Partial verification | Top-level declaration documentation audited | docs/testing/javadoc-audit.md |
| FR_AVATAR | Student avatar | Implemented | Player.java | TC023 | Not verified | Pending review |  |
| FR_CONTROLS | Keyboard and mouse controls | Implemented | KeyboardInput.java; MovementDirection.java; ItemInput.java | TC024 | Partial verification; final acceptance pending | Keyboard, mouse and normalised movement implemented | MovementDirectionTest; final keyboard verification pending |
| FR_COUNTERS | Item and event counters | Implemented | HUD.java | TC025 | Not verified | Pending review |  |
| FR_SINGLE_TARGET | Single goose feeding | Implemented | Oats.java | TC026 | Passed | Retained | InventoryTest.oatsFeedsNearest |
| FR_MULTI_TARGET | Group feeding | Implemented | Bread.java | TC027 | Passed | Retained | InventoryTest.breadFeedsGroupOnce |
| FR_ENEMY | Goose behaviour | Implemented | Geese.java | TC028 | Not verified | Pending review |  |
| FR_EVENT_HINT | Hidden event hints | Unverified | HiddenEvent.java | TC029 | Not verified | Pending review |  |
| FR_CAMPUS_MAP | Campus East map | Implemented | MapManager.java; WorldBounds.java | TC030 | Partially verified | Inherited map extended | MAP01; MAP07; static reachability analysis |
| FR_POCKET_MAP | Mini-map | Missing | TacticalOverlay.java; GameScreen.java | TC031 | Developer-reported graphical verification; independent evaluation pending | Toggleable tactical radar implemented | REG11; PR56; 2026-12-08 UI acceptance |
| FR_REPLAY | Restart game | Implemented | EndScreen.java | TC032 | Partial verification | Retained | MT11; MT12; Developer-reported integrated regression: REG14 |
| FR_LEVELS | Difficulty levels | Missing | Difficulty.java; MainMenuScreen.java; CoreMain.java | TC033 | Partial verification; final acceptance pending | Easy, Normal and Hard implemented | DifficultyTest; REG02; PR48; PR56; independent balance evaluation pending |
| FR_GOOSE_VAR | Goose variation | Partial | Geese.java; GoosePressure.java; GooseCharge.java | TC034 | Partial verification; final acceptance pending | Normal and charging goose behaviours implemented | Pressure regression tests; Developer-reported integrated regression: REG08 |
| FR_BOSS | Boss geese | Implemented | Geese; GooseWaveManager; Difficulty; GooseCharge | TC035 | Automated and developer-reported manual verification; independent evaluation pending | Boss feeding thresholds, final-wave spawning and increased pressure implemented; balance evaluation pending | PR48; PR51; PR56; boss regression tests; 2026-12-07 manual boss review |
| FR_TOKENS | Item purchase tokens | Missing | Not implemented | TC036 | Pending scope review | Not implemented |  |
| FR_MUSIC | Soundtrack and effects | Partial | GameAudio.java; assets/audio | TC037 | Partial verification; final acceptance pending | Background audio and sound effects implemented | Final audio and licence verification pending; Developer-reported integrated regression: REG15 |
| QR_DEV_SOFTWARE | Java 17 Gradle libGDX | Implemented | build.gradle | TC038 | Java 17 automated build and test verified | Java 17 CI configured | Build and Test workflow; PR32; PR33 |
| QR_ALERT | Goose approach warning | Unverified | GoosePressure.java; GooseCharge.java; TacticalOverlay.java | TC039 | Partial verification; final acceptance pending | Visual and audio approach warnings implemented | Pressure tests; user evaluation pending; Developer-reported integrated regression: REG08 |
| QR_NEWBIE | New player learnability | Unverified | Entire application | TC040 | Independent evaluation pending | Learnability features available |  |
| QR_WINNABLE | Easy mode win rate | Unverified | Difficulty; GooseWaveManager; RoundOutcome | TC041 | Independent win-rate verification pending | Difficulty settings implemented |  |
| QR_AVOID_EXTREME | Balanced event and item effects | Unverified | GameplayBalance; Bread; FeedingZone; ItemInput; AdventureEvent; EffectManager | TC042 | Partial automated verification; full numerical acceptance pending | Difficulty-specific inventory, target limits and effect restrictions implemented | PR56; balance regression tests |
| QR_PROGRESSION | Wave progression conditions | Implemented | GooseWaveManager.java | TC043 | Not verified | Pending review |  |
| QR_OBJECTIVES | Visible game objectives | Unverified | HUD.java | TC044 | Not verified | Pending review |  |
| QR_THEMATIC | University theme | Unverified | MapManager.java; assets | TC045 | Not verified | Pending review |  |
| QR_EXTENSIBLE | Extensible game systems | Unverified | Item; ItemCatalog; Inventory; EffectManager | TC046 | Partial verification; strict extension criterion not fully met | Extensible item behaviour with explicit registration | ItemExtensionTest |
| QR_BONUS_SCORE | Bonus scoring | Missing | AchievementManager.java; ScoreCalculator.java | TC047 | Partial verification; final acceptance pending | Achievement score bonuses implemented | AchievementManagerTest; ScoreCalculatorTest |

## Source: acceptance-criteria.md

# Assessment 2 Acceptance Criteria

Project: Goose Patrol
Team: Team 7 (Nuketown)
Date: 2026-12-01
Status: Draft for team review

## Core Functional Requirements

| Requirement ID | Acceptance Criteria | Verification Method |
|---|---|---|
| FR_START_INVENTORY | A new game starts with at least five distinct usable item types | Automated test |
| FR_PICKUP_ITEMS | At least five additional distinct item types are available for collection; random placement must be verified | Integration and manual testing |
| FR_EVENTS | At least five distinct hidden event types can be triggered during gameplay | Automated and manual testing |
| FR_EVENT_EFFECT | Hidden events include beneficial and adverse effects that behave as specified | Automated test |
| FR_TIMER | The game starts with a five-minute countdown | Automated test |
| FR_START_PAUSED | The game initially remains paused until the player starts it | Integration test |
| FR_PAUSE_KEY | Pausing freezes the gameplay timer and active gameplay effects | Integration test |
| FR_WAVES | Goose waves progress according to the specified completion conditions | Automated test |
| FR_WAVE_COMPLETE | A completed wave advances the game correctly | Automated test |
| FR_JUDGEMENT | The game correctly determines and displays the win or loss outcome | Automated and manual testing |
| FR_SCORE | The final score reflects completion time, item use and hidden event management | Automated test |
| FR_ACHIEVEMENTS | Defined achievements are detected correctly and apply their specified score adjustments | Automated test |
| FR_LEADERBOARD | The leaderboard displays up to five highest scores per difficulty with player-chosen nicknames and persists between application sessions | Automated and manual testing |

## Quality Requirements

| Requirement ID | Acceptance Criteria | Verification Method |
|---|---|---|
| QR_PLATFORM | The executable JAR runs on Windows, macOS and Linux using the supported Java runtime | Cross-platform manual testing |
| QR_STABLE | A complete gameplay session finishes without unhandled exceptions | Integration and manual testing |
| QR_NO_DATA | Local leaderboard storage is limited to nicknames and scores under CD01; unrelated personal data is not required | Code review and testing |
| QR_LICENSING | All distributed third-party assets and dependencies have documented licence information | Licence audit |
| QR_ACCESS_CUES | Essential gameplay information is not communicated through colour or sound alone | Manual testing and user evaluation |
| QR_OUT_OF_BOUNDS | The player cannot move outside the permitted map boundaries | Automated and manual testing |
| QR_COLLISION | The player cannot pass through designated solid obstacles | Integration test |
| QR_NO_HARM | No gameplay animation depicts injury to any character | Manual testing |
| QR_DOCUMENTATION | Inherited and extended classes are reviewed against the agreed documentation standard | Code review |

## Verification Rules

- Each requirement must be linked to relevant test cases.
- Test results must record the expected and actual outcomes.
- Failed tests must be recorded and investigated.
- Inherited functionality must undergo regression testing.
- Proposed requirements must not be marked as verified without evidence.
- Client-dependent acceptance criteria remain provisional until clarified.

This document records planned acceptance criteria, not completed test results.

## Additional Inherited Requirements

| Requirement ID | Acceptance Criteria | Verification Method |
|---|---|---|
| FR_AVATAR | A controllable University of York student avatar is displayed | Manual testing |
| FR_CONTROLS | WASD moves the player and mouse input activates selected items | Integration testing |
| FR_COUNTERS | Item use and triggered event counters reflect actual gameplay actions | Automated and manual testing |
| FR_SINGLE_TARGET | At least one item satisfies a single goose | Automated testing |
| FR_MULTI_TARGET | At least one item satisfies multiple geese within its effective area | Automated testing |
| FR_ENEMY | Hungry geese approach the player | Integration testing |
| FR_EVENT_HINT | If implemented, hints do not reveal the hidden event effect before activation | Manual testing |
| FR_CAMPUS_MAP | The map resembles Campus East and supports the required gameplay | Manual testing |
| FR_POCKET_MAP | If implemented, the mini-map accurately represents the playable area | Manual testing |
| FR_REPLAY | Restarting after a win or loss resets the game state | Integration testing |
| FR_LEVELS | If implemented, difficulty selection changes the specified gameplay parameters | Automated and manual testing |
| FR_GOOSE_VAR | If implemented, goose types have distinct documented characteristics | Automated testing |
| FR_BOSS | If implemented, boss geese have higher specified statistics | Automated testing |
| FR_TOKENS | If implemented, valid token purchases unlock items and deduct tokens correctly | Automated testing |
| FR_MUSIC | Sound effects and any implemented soundtrack fit the game theme | Manual testing |
| QR_DEV_SOFTWARE | The project builds and runs with JDK 17 using Gradle and libGDX | CI and manual testing |
| QR_ALERT | Every threatening goose approach covered by the warning requirement is preceded by a visual marker and sound | Manual testing |
| QR_NEWBIE | All inexperienced testers win on easy mode within two attempts | User evaluation |
| QR_WINNABLE | The observed easy-mode win rate exceeds 80% | Gameplay testing |
| QR_AVOID_EXTREME | Adverse event effects do not exceed the specified 50% limit and one item use clears at most ten geese | Automated testing |
| QR_PROGRESSION | Waves spawn only when the configured goose count or countdown condition is satisfied | Automated testing |
| QR_OBJECTIVES | Remaining waves and geese are displayed in bold text above font size 15 | Manual testing |
| QR_THEMATIC | Game sprites and environments reflect the university theme | Manual review |
| QR_EXTENSIBLE | A new item can be introduced through one new class without changing existing classes | Code review and extension exercise |
| QR_BONUS_SCORE | If implemented, better item use and defined bonus actions increase the score under comparable conditions | Automated testing |

Optional requirements remain subject to scope review.
All inherited numerical criteria remain provisional until reviewed by the team.

## Source: client-decisions.md

# Client Decisions and Open Questions

Project: Goose Patrol
Team: Team 7 (Nuketown)
Date: 2026-12-01
Status: Draft for team review

## Open Questions

| ID | Related Requirements | Question | Proposed Resolution | Status |
|---|---|---|---|---|
| CD01 | UR_NO_DATA, QR_NO_DATA, FR_LEADERBOARD | How should the leaderboard comply with inherited privacy requirements? | Store player-chosen nicknames and scores locally, without collecting other personal information | Confirmed — 2026-12-08 |
| CD02 | FR_START_INVENTORY | Must the five initial items be distinct item types? | Provide five distinct item types | Pending |
| CD03 | FR_PICKUP_ITEMS | Must the five additional collectible items be distinct from the initial items? | Provide five additional distinct item types | Pending |
| CD04 | FR_SCORE | How should time, item use and event management affect the score? | Define a transparent scoring formula with measurable inputs | Pending |
| CD05 | FR_ACHIEVEMENTS | Which achievements should affect the final score? | Use measurable achievements based on gameplay outcomes | Pending |
| CD06 | UR_WIN_CONDITION | How many geese must be dispersed to win? | Retain the inherited wave-based objective unless agreed otherwise | Pending |

## Confirmed Decisions

No new Assessment 2 client decisions have been recorded yet.

## Decision Recording Procedure

For each confirmed decision, record:

- Decision ID
- Date
- Source and supporting evidence
- Agreed outcome
- Affected requirements
- Required implementation and testing changes

Proposed resolutions must not be represented as confirmed
client decisions until supporting evidence is available.

## Additional acceptance questions

| ID | Related requirements | Question | Proposed resolution | Status |
|---|---|---|---|---|
| CD07 | UR_NONVIOLENT, QR_NO_HARM | Is non-contact composure pressure acceptable? | Retain family-friendly interactions without injury | Confirmed — 2026-12-08 |
| CD08 | FR_JUDGEMENT | May composure exhaustion end a round early? | Review early defeat against the inherited outcome rules | Confirmed — 2026-12-08 |
| CD09 | UR_DIFFICULTY, FR_LEVELS | Must higher difficulty levels be unlocked? | Retain selectable levels pending confirmation | Pending |
| CD10 | FR_PICKUP_ITEMS | Must all collectible positions be randomised? | Use valid random positions within the playable area | Pending |
| CD11 | QR_EXTENSIBLE | Does adding a production item require zero changes to existing classes? | Review catalogue registration and metadata design | Pending |

## 2026-12-08 — Persistent leaderboards

### Customer clarification
- CD01: Leaderboards must persist across game sessions.
  This supersedes the inherited prohibition on storing data
  specifically for leaderboard functionality.
- CD07: Composure is an acceptable gameplay mechanic.
- CD08: Rounds may end before five minutes through victory
  or defeat, including composure depletion.

### Implementation
- Local persistent top-five rankings for each difficulty.
- Only player-selected nicknames and scores are stored.
- No network transmission or online account required.
- Rankings are restored when the application starts.
- Invalid stored entries are skipped.
- Failed saves restore the previous in-memory ranking.
- Updated player-facing storage information.

### Verification
- Java 17: 541 automated tests passed.
- Zero failures, errors or skipped tests.
- Nine additional persistence and failure-handling tests.
- Developer reported successful manual gameplay verification.
- Independent user evaluation and cross-platform graphical
  verification remain outstanding.
- Save failure handling is not a guarantee of atomic disk writes.

### Contribution
Qian Cao implemented and tested the changes with AI assistance.

## Source: change-log.md

# Assessment 2 Requirements Change Log

Project: Goose Patrol
Team: Team 7 (Nuketown)
Date: 2026-12-01
Status: Draft for team review

## Baseline

- Inherited project: Team 2 (Team N)
- Baseline tag: a1-baseline
- Original specification: docs/assessment1/Req1.pdf
- Primary source: ENG1 Product Brief

## Proposed Changes

| Requirement ID | Change | Rationale | Status |
|---|---|---|---|
| FR_START_INVENTORY | Increase initial items from two to at least five | Full product brief | Proposed |
| FR_PICKUP_ITEMS | Provide at least five additional collectible items | Full product brief | Proposed |
| FR_EVENTS | Increase hidden event types from two to at least five | Full product brief | Proposed |
| FR_EVENT_EFFECT | Define beneficial and adverse event effects | Gameplay and testability | Proposed |
| FR_SCORE | Include completion time, item use and event management | Full product brief | Proposed |
| UR_SCORE | Display the final score | Full product brief | Proposed |
| FR_ACHIEVEMENTS | Introduce achievements that can affect the final score | Full product brief | Proposed |
| FR_LEADERBOARD | Display the five highest scores and associated names | Full product brief | Pending clarification |
| UR_NO_DATA | Reconcile inherited privacy requirements with the leaderboard | Conflicting requirements | Pending clarification |
| QR_NO_DATA | Review permitted data storage | Conflicting requirements | Pending clarification |
| QR_LICENSING | Verify asset and dependency licences | Distribution compliance | Pending verification |
| QR_DOCUMENTATION | Review documentation of inherited and extended code | Maintainability | Pending verification |

## Change Control

Each proposed change must be reviewed by the team.
Unresolved client requirements must remain explicitly identified.
Implementation status must be supported by code and test evidence.
Original Assessment 1 documents must remain unchanged.

## 2026-12-07 gameplay requirements update

FR_BOSS implementation is now available.
Feeding indicators and independent goose pressure improve
gameplay feedback and challenge.
Active playtime supports user evaluation.
Client approval and formal acceptance are not assumed.


## 2026-12-08 requirements reconciliation

- CD01 resolves the leaderboard storage conflict.
- CD07 confirms composure-based gameplay is acceptable.
- CD08 confirms that victory or defeat may occur before
  the five-minute limit.
- PR55 implements persistent local rankings.
- PR56 implements balancing and interface improvements.
- PR57 establishes the v1.6.0 evaluation candidate.

The original proposals above are retained as historical records.
Independent evaluation and final acceptance remain pending.


## v1.7 verification supplement

PR63 introduces additional usability and navigation refinements.
The final gameplay revision passed 641 automated tests, with
90.87% line coverage and 77.23% branch coverage.

Developer Hard-mode completion provides evidence of feasibility,
but does not establish QR_NEWBIE or QR_WINNABLE acceptance.
The existing requirement identifiers and priorities are retained.
See traceability.csv for updated implementation evidence.
