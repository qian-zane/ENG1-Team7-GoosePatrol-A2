# Assessment 2 Requirements Specification

Project: Goose Patrol
Team: Team 7 (Nuketown)
Status: Working draft

## 1. Scope

Assessment 2 extends the inherited Team N requirements
to address the full Goose Patrol product brief.

The original requirements remain available in Req1.pdf.

## 2. Requirements management

Original requirement identifiers and baseline statuses
are retained to support change tracking.

New requirements and revised acceptance criteria
are recorded in the updated requirements register.

User, functional and quality requirements are
distinguished using their existing identifiers.

## 3. Principal extensions

The extended product includes:

- Expanded starting inventory.
- Additional collectible map items.
- Additional hidden events.
- Score calculation and achievements.
- Top-five leaderboard functionality.
- Additional gameplay and interface features.

Implementation does not by itself establish client
approval or complete requirement satisfaction.

## 4. Prioritisation

The inherited MoSCoW prioritisation approach is
retained.

Changes to priority or scope require justification
and appropriate team or client agreement.

## 5. Verification

Acceptance criteria define observable conditions
for requirement satisfaction.

The traceability matrix connects requirements,
implementation references and verification evidence.

Partial and outstanding verification are recorded
explicitly.

## 6. Outstanding decisions

The client decision register records unresolved
questions concerning item types, scoring,
achievements, victory conditions and privacy.

Proposed decisions are not treated as confirmed
client requirements.

## Supporting evidence

- requirements-register.csv
- acceptance-criteria.md
- requirement-links.csv
- traceability.csv
- change-log.md
- client-decisions.md

## 7. Consolidated requirements

The following statements summarise the inherited
requirements and proposed A2 extensions.

A1 status records the inherited team's reported status.
A2 decisions describe planned treatment, not verified
implementation or confirmed client approval.


### User requirements

| ID | Requirement | Priority | A1 | A2 decision |
|---|---|---|---|---|
| UR_AVATAR | Control an avatar representing a University of York student. | Must | Yes | Retain |
| UR_GEESE | Deal with hungry geese approaching the player. | Must | Yes | Retain |
| UR_INVENTORY | Use inventory items during gameplay to disperse geese. | Must | Yes | Extend |
| UR_FEED | Feed geese to satisfy their hunger. | Must | Yes | Retain |
| UR_GROUP | Interact with individual geese and groups. | Must | Yes | Retain |
| UR_WIN_CONDITION | Satisfy all required geese within the time limit. | Must | Yes | Review |
| UR_TIMER | View the remaining time of the five-minute session. | Must | Yes | Retain |
| UR_RESULT | Receive a win or loss outcome within five minutes. | Must | Yes | Extend |
| UR_PAUSE | Pause gameplay at any time and start in a paused state. | Must | Yes | Retain |
| UR_COUNTERS | View item-use and triggered-event counts. | Must | Yes | Retain |
| UR_CONTROLS | Control the avatar using keyboard and mouse. | Must | Yes | Review |
| UR_MAP | Explore a map resembling Campus East. | Must | Yes | Retain |
| UR_BOUNDS | Remain within map boundaries and respect solid obstacles and geese. | Must | Yes | Retain |
| UR_EVENTS | Discover hidden events affecting the player or geese. | Must | Yes | Extend |
| UR_WAVES | Experience multiple waves of geese. | Must | Yes | Retain |
| UR_ACCESS | Understand gameplay without relying solely on colour or sound. | Must | Yes | Review |
| UR_NO_EXPERIENCE | Complete the game without prior genre experience. | Must | Yes | Review |
| UR_NONVIOLENT | Interact with geese without violence. | Must | Yes | Retain |
| UR_PLAYABLE | Play on Windows, macOS and Linux without obvious defects. | Must | Yes | Verify |
| UR_NO_DATA | Avoid saving or transmitting personal data; inherited requirement excludes leaderboards. | Must | Yes | Pending clarification |
| UR_THEME | Experience a humorous, family-friendly university theme. | Should | Yes | Retain |
| UR_MAINTENANCE | Support maintenance and patches after release. | Should | Yes | Review |
| UR_RESTART | Restart after winning or losing. | Should | No | Verify |
| UR_STATS | Encounter geese with different characteristics. | Should | No | Review |
| UR_DIFFICULTY | Start at low difficulty with possible higher-level unlocking. | Should | No | Review |
| UR_SCORE | Receive a score after each game. | Must | No | Implement |
| UR_MAP_ITEMS | Collect usable items from the map. | Must | No | Implement |
| UR_TOKENS | Optionally receive tokens for purchasing items. | Could | No | Review |
| UR_MUSIC | Experience appropriate music and sound effects. | Could | No | Review |

### Functional requirements

| ID | Requirement | Priority | A1 | A2 decision |
|---|---|---|---|---|
| FR_AVATAR | Provide a controllable character avatar. | Must | Yes | Retain |
| FR_CONTROLS | Support WASD movement and mouse-based item use. | Must | Yes | Review |
| FR_START_PAUSED | Start each session paused until the player is ready. | Must | Yes | Retain |
| FR_PAUSE_KEY | Provide a pause control that freezes gameplay and its timer. | Must | Yes | Verify |
| FR_TIMER | Display a five-minute countdown. | Must | Yes | Retain |
| FR_COUNTERS | Display the number of items used and events triggered. | Must | Yes | Retain |
| FR_START_INVENTORY | Provide at least five initial item types under the proposed A2 extension. | Must | Yes | Extend |
| FR_SINGLE_TARGET | Provide an item that satisfies one goose. | Must | Yes | Retain |
| FR_MULTI_TARGET | Provide an item that satisfies multiple geese. | Must | Yes | Retain |
| FR_ENEMY | Simulate hungry geese approaching the player for food. | Must | Yes | Retain |
| FR_WAVES | Provide a predetermined number of goose waves. | Must | Yes | Retain |
| FR_WAVE_COMPLETE | Detect when all geese in a wave are satisfied. | Must | Yes | Verify |
| FR_JUDGEMENT | Display victory when the objective is met or defeat when time expires; early composure-based defeat requires review. | Must | Yes | Extend |
| FR_EVENTS | Provide at least five distinct hidden events under the proposed A2 extension. | Must | Yes | Extend |
| FR_EVENT_EFFECT | Provide beneficial and adverse hidden-event effects. | Must | Yes | Extend |
| FR_EVENT_HINT | Allow hints without revealing the event effect. | Should | No | Review |
| FR_CAMPUS_MAP | Provide a map resembling Campus East. | Must | Yes | Review |
| FR_POCKET_MAP | Display a mini-map. | Should | No | Review |
| FR_REPLAY | Allow another game after a win or loss. | Should | No | Verify |
| FR_PICKUP_ITEMS | Provide randomly spawned collectible items, including at least five additional types under the proposed A2 extension. | Must | No | Implement |
| FR_SCORE | Calculate a score using remaining time, item use and event management. | Must | No | Implement |
| FR_LEVELS | Provide selectable difficulty levels. | Should | No | Review |
| FR_GOOSE_VAR | Vary goose speed, hunger, size and resistance. | Should | No | Review |
| FR_BOSS | Provide geese with substantially higher statistics. | Should | No | Review |
| FR_TOKENS | Optionally provide tokens that unlock items. | Could | No | Review |
| FR_MUSIC | Provide playful music and sound effects. | Could | No | Review |
| FR_ACHIEVEMENTS | Detect defined achievements and apply specified score adjustments. | Must | N/A | Proposed |
| FR_LEADERBOARD | Display the five highest scores and player-selected names, subject to privacy clarification. | Must | N/A | Pending clarification |

### Quality requirements

| ID | Requirement | Priority | A1 | A2 decision |
|---|---|---|---|---|
| QR_PLATFORM | Run from one executable JAR on Windows, macOS and Linux. | Must | Yes | Verify |
| QR_DEV_SOFTWARE | Use JDK 17, Gradle and libGDX. | Must | Yes | Verify |
| QR_STABLE | Complete normal gameplay without crashing. | Must | Yes | Verify |
| QR_NO_DATA | Avoid save files and network connections containing user data; leaderboard reconciliation remains pending. | Must | Yes | Pending clarification |
| QR_LICENSING | Use properly licensed third-party assets. | Must | Yes | Review |
| QR_ALERT | Provide visual and audible warnings before threatening goose approaches; revised terminology requires review. | Must | Yes | Verify |
| QR_ACCESS_CUES | Communicate important cues using at least two of colour, sound and text. | Must | Yes | Verify |
| QR_NEWBIE | Enable inexperienced players to win easy mode within two attempts. | Must | Yes | Verify |
| QR_WINNABLE | Achieve an observed easy-mode win rate above 80 percent. | Must | Yes | Verify |
| QR_AVOID_EXTREME | Limit adverse event effects to 50 percent and single item use to at most ten geese. | Must | Yes | Verify |
| QR_PROGRESSION | Advance waves after clearance or a specified countdown. | Must | Yes | Verify |
| QR_OBJECTIVES | Display remaining waves and geese in bold text above font size 15. | Should | Yes | Verify |
| QR_OUT_OF_BOUNDS | Prevent movement beyond the playable area. | Must | Yes | Verify |
| QR_COLLISION | Prevent movement through buildings, obstacles and geese. | Must | Yes | Verify |
| QR_THEMATIC | Maintain university-themed sprites and environments. | Should | Yes | Verify |
| QR_NO_HARM | Ensure no animation depicts injury to any character. | Must | Yes | Verify |
| QR_EXTENSIBLE | Support new items, events and goose types; adding an item should require only one new class. | Must | Yes | Review |
| QR_DOCUMENTATION | Document classes and methods using Javadoc, with class headers for all classes. | Must | Yes | Review |
| QR_BONUS_SCORE | Reward effective item and event use, combinations, early completion and wave clearance. | Could | No | Review |


### 2026-12-07 gameplay update

FR_BOSS implementation added; client approval and formal acceptance remain pending.

Implementation commit: `1ebaab6e11d83c0e94d860d4fe45877e2de9907b`.

See `docs/planning/development-history/2026-12-07-boss-goose.md`.

## Evaluation baseline requirements review

Baseline: `442c5b69434f9f1975c2c854f96a2297be3b065e`.

FR_BOSS is implemented in PR 48.
Boss geese require 6, 10 or 15 feeding actions according
to difficulty, compared with 3 for ordinary geese.
Boss approach pressure is increased by 50 percent and
charge pressure by 100 percent.

These parameters remain subject to acceptance and balancing.
The original requirement approval fields are preserved.
The active round timer supports evaluation data collection.


### Latest verified development baseline (8 December 2026)

- Integrated baseline: `48b084d` (PR #52).
- Java 17 regression: 531 tests passed, with zero failures,
  errors or skipped tests.
- JaCoCo line coverage: 88.42%.
- Instruction coverage: 87.90%.
- Branch coverage: 76.22%.
- Five PR CI checks passed, including automated verification
  on Windows, macOS and Linux.
- Executable JAR integrity checks passed.
- Post-merge deployment and independent graphical runtime
  verification remain subject to confirmation.
- Asset licensing and independent user evaluation remain open.

These results supersede earlier verification snapshots for
the current development baseline. Historical results remain
valid for their respective versions.

Automated verification supports implementation evidence but does not constitute customer acceptance. Outstanding customer decisions and user-based quality requirements remain unresolved.


## 2026-12-08 — Leaderboard update

CD01, CD07 and CD08 are confirmed. Reconcile inherited privacy requirements with local leaderboard persistence.


### 2026-12-08 gameplay balance update

Targeting limits, difficulty-specific inventory and item descriptions were refined. Independent usability and difficulty acceptance remain pending.

Evidence: `docs/planning/development-history/2026-12-08-gameplay-balance.md`.


### 2026-12-08 version management

The intended current evaluation baseline is v1.6.0.
Earlier version references describe historical builds.
Release-specific verification and independent evaluation
must be recorded against the actual version tested.

Evidence: `docs/planning/development-history/2026-12-08-version-management.md`.


### 2026-12-08 maintenance reconciliation

Current game baseline: v1.6.0.
PR55 implements persistent local rankings under CD01.
PR56 provides balancing and interface improvements.
CI configuration and requirement/architecture traceability
have been updated. Licensing, independent evaluation and
final acceptance remain open.

Evidence: `docs/planning/development-history/2026-12-08-ci-traceability.md`.


### 2026-12-08 licensing evidence update

Asset provenance and runtime dependency metadata were
reviewed against Git history, local licences and Maven POMs.
The actual bundled font is VCR OSD Mono.
Website attribution and the asset register were updated.

QR_LICENSING remains partially verified. Outstanding
distribution obligations are recorded under issue #22.

Evidence: `docs/licensing/` and
`docs/planning/development-history/2026-12-08-licensing-review.md`.
