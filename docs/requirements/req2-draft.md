# Assessment 2 Requirements Specification

## Scope and baseline

This specification extends the inherited Team 2 requirements
while preserving existing identifiers and reported A1 status.

The register contains 76 requirements: 29 user requirements,
28 functional requirements and 19 quality requirements.

Priorities retain the inherited Must, Should and Could
classification. A1 reported status describes the inherited
documentation rather than independently verified behaviour.

## Customer clarification

CD01 confirms persistent local leaderboards.
CD07 confirms composure as an acceptable gameplay mechanic.
CD08 permits early victory or defeat, including defeat
through composure depletion.

CD02-CD06 and CD09-CD11 remain pending. Implemented
interpretations must not be represented as customer-approved
requirements without supporting evidence.

## Requirements elicitation and validation

Requirements were derived from the inherited specification,
customer clarifications, implementation inspection and observed
usability problems. These sources have different authority:
customer decisions establish confirmed changes, whereas developer
observations and participant feedback identify candidate refinements.

MoSCoW priorities preserve the inherited classification.
Stable identifiers support traceability and impact analysis.
Acceptance criteria operationalise requirements through observable
behaviour. Ambiguous, conflicting and unconfirmed requirements
remain subject to review rather than silent reinterpretation.

**Presentation.** Requirements are presented as tables with a
stable identifier, statement, MoSCoW priority, A1 status and A2
decision, because tabular identifiers make change impact and
test mapping easy to follow. User requirements state needs in the
player's or customer's terms; system requirements are split into
functional requirements (what the game does) and quality
requirements (how well, e.g. platform, stability, licensing,
documentation), following the usual distinction between
functional and non-functional requirements [1]. Quality
requirements carry measurable fit criteria (for example
QR_WINNABLE's Easy-mode win rate) so that verification can be
objective. Constraints (Java 17, Gradle, libGDX: QR_DEV_SOFTWARE)
are kept as quality requirements to preserve the inherited
identifiers.

## Detailed requirements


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
| UR_NO_DATA | Avoid collecting unrelated personal data; permit local leaderboard nickname and score storage under CD01. | Must | Yes | Amend per CD01 |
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
| FR_START_INVENTORY | Provide at least five initial item types. | Must | Yes | Extend |
| FR_SINGLE_TARGET | Provide an item that satisfies one goose. | Must | Yes | Retain |
| FR_MULTI_TARGET | Provide an item that satisfies multiple geese. | Must | Yes | Retain |
| FR_ENEMY | Simulate hungry geese approaching the player for food. | Must | Yes | Retain |
| FR_WAVES | Provide a predetermined number of goose waves. | Must | Yes | Retain |
| FR_WAVE_COMPLETE | Detect when all geese in a wave are satisfied. | Must | Yes | Verify |
| FR_JUDGEMENT | Display victory when the objective is met or defeat when time expires or composure is depleted; early outcomes are permitted under CD07 and CD08. | Must | Yes | Extend |
| FR_EVENTS | Provide at least five distinct hidden events. | Must | Yes | Extend |
| FR_EVENT_EFFECT | Provide beneficial and adverse hidden-event effects. | Must | Yes | Extend |
| FR_EVENT_HINT | Allow hints without revealing the event effect. | Should | No | Review |
| FR_CAMPUS_MAP | Provide a map resembling Campus East. | Must | Yes | Review |
| FR_POCKET_MAP | Display a mini-map. | Should | No | Review |
| FR_REPLAY | Allow another game after a win or loss. | Should | No | Verify |
| FR_PICKUP_ITEMS | Provide randomly spawned collectible items, including at least five additional types. | Must | No | Implement |
| FR_SCORE | Calculate a score using remaining time, item use and event management. | Must | No | Implement |
| FR_LEVELS | Provide selectable difficulty levels. | Should | No | Review |
| FR_GOOSE_VAR | Vary goose speed, hunger, size and resistance. | Should | No | Review |
| FR_BOSS | Provide geese with substantially higher statistics. | Should | No | Implement |
| FR_TOKENS | Optionally provide tokens that unlock items. | Could | No | Review |
| FR_MUSIC | Provide playful music and sound effects. | Could | No | Review |
| FR_ACHIEVEMENTS | Detect defined achievements and apply specified score adjustments. | Must | N/A | Implement |
| FR_LEADERBOARD | Display and persist up to five highest scores and player-selected nicknames for each difficulty across application sessions. | Must | N/A | Implement per CD01 |

### Quality requirements

| ID | Requirement | Priority | A1 | A2 decision |
|---|---|---|---|---|
| QR_PLATFORM | Run from one executable JAR on Windows, macOS and Linux. | Must | Yes | Verify |
| QR_DEV_SOFTWARE | Use JDK 17, Gradle and libGDX. | Must | Yes | Verify |
| QR_STABLE | Complete normal gameplay without crashing. | Must | Yes | Verify |
| QR_NO_DATA | Limit persistent leaderboard data to player-selected nicknames and scores; no networked leaderboard or account registration. | Must | Yes | Amend per CD01 |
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


## Traceability and acceptance

### System-to-user requirement traceability

Each system requirement (FR or QR) traces to at least one user requirement. The table is generated from requirement-links.csv.

| User requirement | Satisfied by system requirements |
|---|---|
| UR_AVATAR | FR_AVATAR |
| UR_GEESE | FR_ENEMY |
| UR_INVENTORY | FR_START_INVENTORY, QR_EXTENSIBLE |
| UR_FEED | FR_SINGLE_TARGET, FR_MULTI_TARGET |
| UR_GROUP | FR_MULTI_TARGET |
| UR_WIN_CONDITION | FR_WAVE_COMPLETE, QR_WINNABLE, QR_AVOID_EXTREME, QR_PROGRESSION, QR_OBJECTIVES |
| UR_TIMER | FR_TIMER |
| UR_RESULT | FR_TIMER, FR_JUDGEMENT, QR_OBJECTIVES, FR_ACHIEVEMENTS |
| UR_PAUSE | FR_START_PAUSED, FR_PAUSE_KEY |
| UR_COUNTERS | FR_COUNTERS |
| UR_CONTROLS | FR_CONTROLS |
| UR_MAP | FR_CAMPUS_MAP, FR_POCKET_MAP |
| UR_BOUNDS | QR_OUT_OF_BOUNDS, QR_COLLISION |
| UR_EVENTS | FR_EVENTS, FR_EVENT_EFFECT, FR_EVENT_HINT, QR_EXTENSIBLE |
| UR_WAVES | FR_WAVES, QR_PROGRESSION |
| UR_ACCESS | QR_ALERT, QR_ACCESS_CUES |
| UR_NO_EXPERIENCE | QR_NEWBIE |
| UR_NONVIOLENT | QR_NO_HARM |
| UR_PLAYABLE | QR_PLATFORM, QR_DEV_SOFTWARE, QR_STABLE, QR_LICENSING |
| UR_NO_DATA | QR_NO_DATA, FR_LEADERBOARD |
| UR_THEME | FR_CAMPUS_MAP, QR_THEMATIC |
| UR_MAINTENANCE | QR_DOCUMENTATION |
| UR_RESTART | FR_REPLAY |
| UR_STATS | FR_GOOSE_VAR, FR_BOSS, QR_EXTENSIBLE |
| UR_DIFFICULTY | FR_LEVELS, QR_AVOID_EXTREME |
| UR_SCORE | FR_SCORE, QR_BONUS_SCORE, FR_ACHIEVEMENTS, FR_LEADERBOARD |
| UR_MAP_ITEMS | FR_PICKUP_ITEMS |
| UR_TOKENS | FR_TOKENS |
| UR_MUSIC | FR_MUSIC |


All 29 user requirements are linked to system requirements.
All 47 system requirements have acceptance criteria and
planned test mappings.

The current published delivery-review baseline is v1.7.3. Earlier v1.7.0, v1.7.1 and v1.7.2 baselines are retained for historical comparison. Automated verification,
developer-reported checks and independent acceptance are
recorded separately.

On 19 December 2026 the v1.7.4 Java 17 candidate passed 732 tests with no failures, errors or skips (line coverage 91.51%, branch coverage 76.89%; the 16 December checkpoint recorded 91.57% and 76.93%). Exact passing test methods cover 36 of 47 system requirements. All 18 planned manual checks were developer-reported as passed, directly supporting 16 system requirements; the two sets overlap and are not added together. This does not establish full acceptance of all 76 requirements.
Initial usability results are available. QR_NEWBIE and QR_WINNABLE remain unverified because attempt-level data and exact participant revisions are incomplete.

FR_TOKENS and UR_TOKENS are not implemented. Five starting item types, five additional collectible item types, five hidden events and score-affecting achievements are Product Brief obligations and are implemented; the pending customer decisions (CD02-CD05) concern interpretation details such as distinctness and the scoring formula, not whether these features are required. Strict
single-class item extensibility, complete documentation,
licensing and independent graphical platform corroboration remain open.

## Additional usability refinements

The published v1.7.3 preview includes an optional interactive tutorial,
difficulty-specific wave counts, tactical resupply, improved
obstacle navigation, grouped inventory and expanded radar feedback.

These refinements support existing gameplay and usability
requirements. They do not establish independent acceptance
of QR_NEWBIE or QR_WINNABLE.

## Supporting records

- [Requirements register](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/requirements/requirements-register.csv)
- [User requirement links](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/requirements/requirement-links.csv)
- [Acceptance criteria](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/requirements/acceptance-criteria.md)
- [Test traceability](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/requirements/traceability.csv)
- [Customer decisions](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/requirements/client-decisions.md)

## v1.7.2 weather acceptance criteria

Introduced in v1.7.2 and retained in v1.7.3, ambient weather
must not activate during the first 30 seconds of active gameplay.
At most one storm cloud should be rendered at a time.
Weather should pause with gameplay and remain within map bounds.
Ambient weather is visual only; the original hidden rain event
retains its local puddle slowdown.

These are candidate design refinements, not newly confirmed
client requirements. Independent acceptance remains pending.

## Final requirement acceptance

Implementation status and verification status are distinct.
A requirement is not accepted solely because a related class
or candidate test has been identified. Acceptance requires
evidence that the expected behaviour has been demonstrated.

Mandatory functionality takes priority over optional additions.
Incomplete or partially verified requirements remain explicitly
identified until supported by appropriate evidence.

## Candidate acceptance evidence

The 47-row system requirement acceptance register links
the inherited verification record to the 18 developer-reported
manual checks. Historical results are preserved. Partial
criteria, customer-dependent decisions and independent
acceptance remain explicitly distinguished.

## References

1. I. Sommerville, Software Engineering, 10th ed. Harlow: Pearson, 2016, ch. 4 (requirements engineering: functional and non-functional requirements, requirements validation).
2. Team 2, Req1: Requirements, ENG1 Assessment 1. https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/docs/Req1.pdf
