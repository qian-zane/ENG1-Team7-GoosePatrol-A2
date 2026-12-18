# Goose Patrol — Presentation speaker notes

Team 7 (Nuketown)

Planned speaking and demonstration sections: 250 seconds.
Additional contingency: 50 seconds.

## Section 1 — Product introduction

20 seconds

Imagine crossing a university campus where the biggest challenge is not your next lecture, but a hungry flock of geese.

We are Team 7, Nuketown. Goose Patrol turns a familiar campus into a playful, non-violent challenge built around exploration, resource management and tactical decisions.

## Section 2 — Gameplay experience

60 seconds

Players explore an expanded campus, collect supplies and feed increasingly challenging waves of geese.

Different difficulty settings offer different challenges. The interactive tutorial introduces the controls, while the radar and targeting feedback help players make decisions under pressure.

Hidden events, intermittent weather and the secret garden introduce variety beyond the main objective.

Scores, achievements and persistent local rankings encourage players to return and improve their performance.

These mechanics create a richer experience while preserving the original feeding-based gameplay.

## Section 3 — Architecture and extensibility

45 seconds

Our engineering approach was to extend the inherited system rather than rewrite it.

Scoring and achievements are separated from rendering, targeting logic is shared between previews and item execution, and leaderboard storage is separated from ranking.

These decisions make important behaviours easier to test and support future extensions, such as additional items and events.

We also replaced injury-oriented mechanics with composure pressure, preserving the non-violent theme without removing challenge. Some catalogue registration is still required when adding items.

## Section 4 — Engineering quality

45 seconds

Our version 1.7.4 candidate passed all 732 automated tests, with 91.57 percent line coverage and 76.93 percent branch coverage.

Java 17 automated checks passed on Windows, Intel macOS and Ubuntu. Eighteen manual acceptance cases were also reported as passed by a developer.

When interface changes caused two earlier tests to fail, we reviewed and corrected the obsolete assertions rather than removing the tests.

These results support confidence in the software, although complete requirement acceptance and independent runtime verification remain separate activities.

## Section 5 — User feedback

45 seconds

We used observed gameplay and questionnaires to understand the player experience.

Five completed questionnaires currently give an average enjoyment rating of 4.6 out of five. Controls and item effects received lower ratings.

Two participants reported that interface elements obstructed the supply station. We responded by revising its placement and moving the label.

Developer verification supports this correction, but independent retesting remains outstanding. Further participant evaluation is planned before submission.

## Section 6 — Product value and conclusion

35 seconds

Goose Patrol offers an accessible campus-themed experience with opportunities for exploration, mastery and repeat play.

Its modular gameplay systems provide a foundation for future content, while automated verification and controlled releases support continued development.

The published executable and supporting evidence are available through our project website.

Remaining acceptance and licensing limitations are documented. Our aim is a game that is enjoyable to play and practical to maintain.

Thank you.
