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

## User requirement traceability review

Registered user requirements: 29
Indirectly mapped: 29
Mapping gaps: 0

| User requirement | Related system requirements | Planned tests |
|---|---|---|
| UR_AVATAR | FR_AVATAR | TC023 |
| UR_GEESE | FR_ENEMY | TC028 |
| UR_INVENTORY | FR_START_INVENTORY; QR_EXTENSIBLE | TC001; TC046 |
| UR_FEED | FR_MULTI_TARGET; FR_SINGLE_TARGET | TC026; TC027 |
| UR_GROUP | FR_MULTI_TARGET | TC027 |
| UR_WIN_CONDITION | FR_WAVE_COMPLETE; QR_AVOID_EXTREME; QR_OBJECTIVES; QR_PROGRESSION; QR_WINNABLE | TC009; TC041; TC042; TC043; TC044 |
| UR_TIMER | FR_TIMER | TC005 |
| UR_RESULT | FR_ACHIEVEMENTS; FR_JUDGEMENT; FR_TIMER; QR_OBJECTIVES | TC005; TC010; TC012; TC044 |
| UR_PAUSE | FR_PAUSE_KEY; FR_START_PAUSED | TC006; TC007 |
| UR_COUNTERS | FR_COUNTERS | TC025 |
| UR_CONTROLS | FR_CONTROLS | TC024 |
| UR_MAP | FR_CAMPUS_MAP; FR_POCKET_MAP | TC030; TC031 |
| UR_BOUNDS | QR_COLLISION; QR_OUT_OF_BOUNDS | TC019; TC020 |
| UR_EVENTS | FR_EVENTS; FR_EVENT_EFFECT; FR_EVENT_HINT; QR_EXTENSIBLE | TC003; TC004; TC029; TC046 |
| UR_WAVES | FR_WAVES; QR_PROGRESSION | TC008; TC043 |
| UR_ACCESS | QR_ACCESS_CUES; QR_ALERT | TC018; TC039 |
| UR_NO_EXPERIENCE | QR_NEWBIE | TC040 |
| UR_NONVIOLENT | QR_NO_HARM | TC021 |
| UR_PLAYABLE | QR_DEV_SOFTWARE; QR_LICENSING; QR_PLATFORM; QR_STABLE | TC014; TC015; TC017; TC038 |
| UR_NO_DATA | FR_LEADERBOARD; QR_NO_DATA | TC013; TC016 |
| UR_THEME | FR_CAMPUS_MAP; QR_THEMATIC | TC030; TC045 |
| UR_MAINTENANCE | QR_DOCUMENTATION | TC022 |
| UR_RESTART | FR_REPLAY | TC032 |
| UR_STATS | FR_BOSS; FR_GOOSE_VAR; QR_EXTENSIBLE | TC034; TC035; TC046 |
| UR_DIFFICULTY | FR_LEVELS; QR_AVOID_EXTREME | TC033; TC042 |
| UR_SCORE | FR_ACHIEVEMENTS; FR_LEADERBOARD; FR_SCORE; QR_BONUS_SCORE | TC011; TC012; TC013; TC047 |
| UR_MAP_ITEMS | FR_PICKUP_ITEMS | TC002 |
| UR_TOKENS | FR_TOKENS | TC036 |
| UR_MUSIC | FR_MUSIC | TC037 |

Mappings are derived from existing requirement links.
Indirect traceability does not establish acceptance.
Unmapped requirements require explicit review.
