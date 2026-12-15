# Goose Patrol — Presentation speaker notes

## Slide 1

30 seconds

We are Team 7, Nuketown. Our task was to extend the Goose Patrol game inherited from Team 2. Rather than replacing the original implementation, we retained its working foundations and developed additional gameplay, usability and software quality improvements. Our approach focused on preserving the non-violent campus theme while producing a more complete, testable and maintainable game.

## Slide 2

60 seconds

The expanded campus provides more space for exploration and tactical decisions. Players encounter different waves of geese depending on their chosen difficulty. Collectible items, spatial events and the supply station provide additional ways to manage resources.

We also introduced an interactive tutorial, improved radar feedback and an optional secret garden challenge. Scoring and achievements provide feedback on performance, while local leaderboards allow players to compare results across sessions.

These features extend the inherited requirements without changing the central objective of feeding geese. The screenshots show the actual version 1.7.3 executable. The additional mechanics are intended to support the original gameplay rather than replace it.

## Slide 3

50 seconds

We retained the existing Java and libGDX architecture, but extracted responsibilities where doing so improved testability. Scoring, achievements and round outcomes are separated from rendering. World boundaries and spawn validation are centralised, while feeding previews share targeting logic with actual item execution.

Leaderboard ranking is separated from local persistence. We also replaced injury-oriented mechanics with composure pressure to preserve the non-violent design.

GameScreen remains a substantial integration component. Further decomposition could improve maintainability, but extensive late refactoring would introduce regression risk. Our priority was targeted improvement rather than unnecessary architectural replacement.

## Slide 4

50 seconds

Version 1.7.3 passed all 732 automated tests, with 90.96 percent line coverage and 76.75 percent branch coverage.

An earlier regression run exposed two outdated interface assertions. We updated the expected tooltip and warning text following intentional interface changes, rather than deleting the failing tests.

GitHub Actions verifies builds and tests on Windows, macOS and Ubuntu using Java 17. The deployment pipeline also checks that the website distributes the approved release executable.

Coverage and passing tests provide useful evidence, but they do not establish complete requirement acceptance or guarantee the absence of runtime defects.

## Slide 5

60 seconds

Our formative evaluation combines observed gameplay with participant questionnaires. Five completed questionnaires are currently recorded. All five respondents were new to Goose Patrol and considered the difficulty appropriate.

Mean enjoyment was 4.6 out of five, but learning controls scored 3.4 and understanding item and event effects scored 3.0. These results suggest that onboarding and feedback remain important areas for improvement.

Two participants reported that interface elements obstructed the supply station. Version 1.7.3 therefore revised its placement and label while retaining the original resupply interaction.

The screenshot shows the revised tutorial placement. Developer visual checks and automated regression tests support the correction, but independent retesting is still required. Two participant records remain incomplete, and the precise patch versions used in evaluation require confirmation.

## Slide 6

50 seconds

The project now has an expanded playable game, a versioned executable, automated verification and supporting engineering documentation. The website distributes the same verified executable as the release.

Our principal engineering achievement is extending an inherited system while preserving its working foundations and making important gameplay logic easier to test.

There are still limitations. Independent usability acceptance, outstanding licensing obligations and sustained runtime verification require further work. Optional token purchasing was not implemented.

The project website provides access to the executable and supporting evidence. Our final priority is to complete the remaining acceptance activities and ensure that the submitted documents accurately represent the delivered system.

## Candidate update for rehearsal

The published v1.7.3 baseline achieved 90.96% line
coverage and 76.75% branch coverage. Candidate v1.7.4
retains 732 passing tests and achieves 91.53% line
and 76.82% branch coverage. Some improvement reflects
removal of unused legacy code. Published platform
verification must not be attributed to the candidate
until its own checks complete.
