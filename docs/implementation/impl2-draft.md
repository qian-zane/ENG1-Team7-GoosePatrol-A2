# Assessment 2 Implementation Report

Project: Goose Patrol
Team: Team 7 (Nuketown)
Date: 4 December 2026
Status: Working draft for team review

## Implementation overview

The implementation extends the inherited Team N
Java and libGDX project.

The original repository state is preserved through
the a1-baseline tag and inherited documentation.

The extended implementation includes:

- Five starting item types and five additional
  collectible item types.
- Collision-aware collectible placement.
- Inventory selection and graphical item feedback.
- Temporary gameplay effects and area-based items.
- Player health, stamina and sprinting.
- Normal and charging goose attacks.
- Five hidden events with positive and negative effects.
- Score calculation and gameplay achievements.
- Difficulty selection and session-based top-five rankings.
- Main menu, pause menu and audio settings.
- Tactical radar and improved gameplay feedback.
- Collision-safe movement and round outcome handling.

The implementation is available through PR #39.
Final acceptance remains subject to integrated testing,
team review and outstanding client decisions.

## Executable and source code

The Gradle wrapper builds the executable desktop JAR:

./gradlew lwjgl3:jar

The source repository contains the implementation,
automated tests, assets and build configuration.

The packaged JAR has been launched on macOS and
its archive integrity has been checked.

Java 17 runtime and additional operating-system
compatibility require final verification.

## Licensing and attribution

Inherited third-party libraries, assets and notices
are retained and reviewed against their licence terms.

The asset register identifies known sources and
outstanding redistribution obligations.

The Cozy World Kit licence restricts standalone
asset redistribution. Public source distribution
requires further clarification.

The Ranitaya asset licence and modified audio
provenance also require confirmation.

Additional item icons and music generation tooling
are retained as development evidence.

See docs/licensing/asset-register.csv and
docs/licensing/review.md for detailed evidence.

## Outstanding requirements and limitations

- Client approval of leaderboard privacy and scoring.
- Complete requirement-level acceptance verification.
- Cross-platform executable compatibility.
- Final asset licensing and redistribution review.
- Formal user evaluation and resulting improvements.

Session-based rankings do not establish persistent
leaderboard functionality across application restarts.

## Development assistance

AI-assisted programming, testing and documentation
support were used during development.

The final submission must accurately describe this
assistance in accordance with the module guidance.

## Evidence

Repository:
https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2

Integrated implementation:
https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/39
