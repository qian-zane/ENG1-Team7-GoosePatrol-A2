# User Evaluation Report

## 5a. Evaluation method and justification

**Purpose.** The evaluation asked whether first-time players can understand the objective, use the controls and items, read on-screen information and enjoy a round. These properties relate to UR_NEWBIE, QR_NEWBIE, QR_WINNABLE and QR_ACCESS_CUES, and automated testing cannot assess them.

**Participants and sessions.** Seven students from other ENG1 teams took part, meeting the paper's requirement of one user per team member for a seven-person team. Seven electronic informed-consent responses are recorded. Sessions were held on 9 December (P01-P04, v1.7.2), 14 December (P05, v1.7.3) and 18 December 2026 (P06-P07, v1.7.4). No participant had played Goose Patrol before. Self-reported gaming frequency ranged from occasional to daily. Two evaluators and three observers ran the sessions. Not every team member took part in running them.

**Method.** Each session combined observed, task-based play with a short post-session questionnaire. Observation shows where players actually struggle; the questionnaire captures how they experienced it. Using both avoids relying on either opinion or developer interpretation alone. The protocol listed ten tasks (UE01-UE10, from starting on Easy to submitting a nickname). The questionnaire contained eight five-point ratings (objectives, controls, inventory, screen information, goose warnings, item and event effects, menus and pause, enjoyment), open questions, and the participant's own severity rating for their most significant problem on a 0-4 scale (0 = not a problem, 4 = usability catastrophe) adapted from Nielsen [1]. Observer notes were kept separately, because an observer's view is not a participant rating.

**Why this design.** With a small sample, the aim is to discover problems, not to measure statistically. Small formative tests find many of the most frequent problems [2]. A standardised questionnaire such as SUS would allow comparison with other systems, but it does not ask about game-specific elements such as goose warnings or item effects, so we wrote targeted items instead.

**Limitations.** (1) The sample is a convenience sample of computing students, likely more experienced with games than the general target audience. (2) Participants played different versions and chose different difficulties (four Easy, two Normal, one Hard), so the two later sessions cannot show that a change caused an improvement. (3) Task-level completion, errors, assistance and timings were planned but not reliably recorded. Spreadsheet durations were ambiguous and are excluded, and scores are missing for P05-P07. (4) The exact executable checksum used in each session was not recorded; only the version number. (5) Ratings are ordinal, so means are used only for description. Only anonymised summaries are published; consent records and raw questionnaires remain private.

<!-- pagebreak -->

## 5b. Usability problems, severity and outcomes

| ID | Version | Problem or comment (participant's words, summarised) | Participant severity (0-4) | Classification |
|---|---|---|---|---|
| P01 | 1.7.2 | Health (composure) indicator unclear | 1 | Problem |
| P02 | 1.7.2 | Map obscures supply station; reload/cooldown concern; trackpad aiming hard | 2 (one rating for all) | Problem |
| P03 | 1.7.2 | Problem indicated but not described | 0 | Inconsistent response, retained |
| P04 | 1.7.2 | Minimap obscures supply station | 3 | Problem |
| P05 | 1.7.3 | Simpler control instructions | 0 | Suggestion |
| P06 | 1.7.4 | Increase difficulty | 0 | Balance suggestion |
| P07 | 1.7.4 | Clarify "Map = Tab" tutorial step and overall objective | 0 | Suggestion |

Observers separately noted (no severity assigned): the tutorial could not be exited early (P01), the initial oats were hard to find (P02), and there was too little time to read item effects (P03).

| Rating (1-5) | P01-P05 (n=5) | P06-P07 (n=2) | All (n=7) |
|---|---:|---:|---:|
| Objectives | 4.40 | 4.50 | 4.43 |
| Controls | 3.40 | 5.00 | 3.86 |
| Inventory | 3.80 | 4.50 | 4.00 |
| Screen information | 3.80 | 3.50 | 3.71 |
| Goose warnings | 4.40 | 5.00 | 4.57 |
| Item and event effects | 3.00 | 4.00 | 3.29 |
| Menus and pause | 4.20 | 4.50 | 4.29 |
| Enjoyment | 4.60 | 5.00 | 4.71 |

**Outcomes.** Five of seven recorded rounds were wins. Three of the four Easy players won on their first recorded attempt and one on the third. Six players rated the difficulty "about right" and one "slightly too easy". This supports, but does not establish, QR_WINNABLE, because earlier attempts were not systematically recorded.

**Interpretation and action.** The most severe problem (P04, severity 3; also P02) was the supply station hidden behind the minimap. It was fixed in v1.7.3 (commit 0f0dac7: unified placement, label moved below the crate). Neither v1.7.4 participant reported it again, which is limited supporting evidence rather than proof. "Item and event effects" (3.29) and "screen information" (3.71) were the weakest ratings and match the observer notes about reading time. A related developer code review found that the TimeWatch HUD label "Time freeze" actually describes a 4-second goose freeze while the round timer continues, a likely source of confusion. This is our own hypothesis, not a participant report. Recommended next changes are a clearer label (e.g. "Geese frozen (4s)"), longer-lasting item-effect notices, an early tutorial exit and an explicit objective line in the tutorial. A follow-up study should record task completion and timings per participant on a single fixed build.

[Anonymised evaluation summary](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/evaluation/index.html)

## References

1. J. Nielsen, "Severity Ratings for Usability Problems", Nielsen Norman Group, 1994. https://www.nngroup.com/articles/how-to-rate-the-severity-of-usability-problems/
2. J. Nielsen, "Why You Only Need to Test with 5 Users", Nielsen Norman Group, 2000. https://www.nngroup.com/articles/why-you-only-need-to-test-with-5-users/
