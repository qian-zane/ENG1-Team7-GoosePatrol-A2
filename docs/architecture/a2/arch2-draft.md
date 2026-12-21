# Assessment 2 Architecture

## 1. Architectural baseline

The inherited architecture separates player control,
game world, game logic and user feedback, coordinated
by the game manager.

Assessment 2 retains Java 17, Gradle, libGDX and the
existing application structure. Incremental extension
avoids unnecessary replacement of working components.

## Architectural style and abstraction

The implementation uses an object-oriented modular architecture
within an event-driven libGDX application lifecycle. Screen-level
coordination integrates gameplay services, domain state and
presentation components. This is not a strictly layered or
fully implemented MVC architecture.

The component view describes subsystem responsibilities and
dependencies. Class views describe implementation-level types
and relationships. Behavioural views describe control flow
and runtime interactions. These abstraction levels serve
different purposes and should not be interpreted interchangeably.

The design favours separation of concerns, cohesion and reduced
coupling while retaining inherited integration interfaces.
GameScreen remains a significant coupling point.

## 2. Architectural responsibilities

| Subsystem | Principal responsibilities |
|---|---|
| Game management | Screen transitions, round lifecycle and outcomes |
| Player control | Input, movement, stamina and composure |
| Game world | Map boundaries, collisions, pickups and goose behaviour |
| Gameplay logic | Inventory, item effects, events and gameplay timing |
| Round results | Statistics, scoring, achievements and rankings |
| User feedback | Menus, status indicators, tactical radar and audio |

The accompanying component and class diagrams describe
the principal dependencies rather than every Java class.

## 3. Significant design decisions

### Separation of deterministic logic

RoundOutcome, RoundStats, RoundResult, ScoreCalculator
and AchievementManager separate gameplay calculations
from rendering. This enables repeatable automated tests
without requiring a graphical application.

### Map and collectible integration

WorldBounds centralises playable dimensions.
SpawnPositionFinder separates valid placement from
rendering and uses bounded attempts to avoid unbounded
spawn searches.

### Item and effect management

The existing Item and Feedable abstractions are retained.
ItemCatalog supplies metadata, EffectManager manages
temporary effects and GameplayBalance centralises stock
and targeting rules.

The design supports additional item behaviour, but catalogue
registration means the strict single-new-class extensibility
criterion is not fully satisfied.

### Non-contact pressure and difficulty

PlayerVitals represents stamina and composure.
GoosePressure and GooseCharge coordinate avoidable
threatening behaviour without injury-oriented outcomes.

Boss behaviour reuses configurable Geese instances instead
of introducing a separate boss subclass. Difficulty controls
feeding requirements and gameplay balance.

### Persistent leaderboard

ADR023 supersedes session-only storage under ADR019.
DifficultyLeaderboards coordinates separate ranking instances.
LeaderboardStorage uses local libGDX Preferences to persist
nicknames and scores under customer decision CD01.

Ranking logic remains separate from persistence and
presentation. Save failure handling restores the previous
in-memory ranking but does not guarantee atomic disk writes.

### Navigation and usability

ObstacleSteering provides bounded A* searches and throttled
visibility checks. SafeMovement remains responsible for
collision-safe movement. Navigation optimisation reduces
temporary allocations and repeated visibility calculations.

TutorialProgress tracks onboarding objectives independently
of rendering. SupplyStation manages resupply progress and
cooldown. PlayerAnimation separates animation state from
player rendering. TacticalOverlay projects world obstacles,
geese, pickups and supply locations onto the radar.

FeedingTargets centralises target selection for both item
execution and visual previews. This prevents inconsistent
targeting rules. ItemInput separates selection from use so
tutorial restrictions apply to the newly selected item.

The tutorial contains seven training stages, including
both cyclic selection directions, collection and resupply.
GameScreen remains the principal integration point. In v1.7.3, tutorial and normal gameplay share the expanded-campus supply placement logic. The existing SupplyStation progress and cooldown interfaces are retained.

### Campus expansion and secret garden

The expanded 64 x 48 tile map retains the existing collision and navigation interfaces. GameScreen coordinates the optional GardenArena, while SecretGardenChallenge manages discovery, completion and one-time rewards. The arena uses temporary inventory and the shared round timer. CampusEventZones manages local rain, ambush and recovery effects independently of global item effects. EventFeedback provides visual notices. Garden completion adds SECRET_GARDEN_CONQUEROR to the round achievements, then recalculates the score through AchievementManager and ScoreCalculator. The optional challenge does not replace the main wave objective.

### Weather architecture

PersistentWeather encapsulates round-owned weather scheduling,
random generation, cloud movement and boundary handling.
GameScreen coordinates active-time updates, rendering and
mutual exclusion with CampusEventZones.

CampusEventZones retains the original spatial hazard and
puddle slowdown responsibilities. Weather is disabled in training.
The design introduces no external asset dependency.

### Extension points

| To add | Required change | Registration still needed |
|---|---|---|
| Item type | Subclass Item; implement its effect, using FeedingTargets for targeting | ItemMetadata entry in ItemCatalog and stock in GameplayBalance |
| Achievement | New Achievement enum constant with its bonus | Condition in AchievementManager |
| Hidden event | New AdventureEvent.Type constant and its effect | Placement in CampusEventZones and feedback in EventFeedback |
| Goose behaviour | Configure Geese parameters through GooseWaveManager and GameplayBalance | Wave schedule entry per difficulty |

Each extension is localised, but none is fully plug-in: a central
list must be edited. This is why QR_EXTENSIBLE's single-new-class
criterion is only partly met (CD11 pending).

## 4. Behavioural architecture

Rounds begin paused and update gameplay only while running.
Round outcomes trigger statistics capture, achievement
evaluation and score calculation.

The results screen supports qualifying nickname submission
and local ranking persistence. Restarting resets round-specific
state without discarding persistent rankings.

Figures 5-8 show these interactions in UML 2.5 notation [1]:
activity diagrams use an initial node, decision diamonds with
guards in square brackets and a final node; sequence diagrams show
lifelines for the participating classes and messages in call order.
The class views (Figures 2-4) show only classes and relationships
needed to explain the architecture; fields and methods are omitted
deliberately so that the diagrams describe structure rather than
low-level design.

## 5. Architectural evaluation

The architecture improves testability by extracting
deterministic responsibilities. GameScreen remains a
substantial integration component and further decomposition
could improve maintainability.

Additional refactoring before evaluation would introduce
regression risk. Current priorities are stable integration,
independent evaluation and evidence-based corrections.

The diagrams incorporate v1.7.2 navigation and weather and usability components alongside persistent
storage and centralised gameplay balance. Successful rendering
does not constitute complete source-level diagram validation.

## 6. Supporting evidence

- [Design decisions](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/architecture/a2/design-decisions.md)
- [Module interfaces](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/architecture/a2/module-interfaces.md)
- [Architecture traceability](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/architecture/a2/architecture-traceability.csv)
- [Persistent leaderboard PR55](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/55)
- [Gameplay balance PR56](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/pull/56)

## Maintainability and runtime stability

The final architecture review prioritises consistency with
the implemented system, component responsibilities and
resource ownership. Further redesign is justified only where
it addresses a demonstrated defect or maintenance problem.

Resource disposal, repeated screen transitions and sustained
runtime behaviour require verification. Architecture diagrams
alone do not establish the absence of memory leaks.

## References

1. Object Management Group, Unified Modeling Language (UML) Specification, version 2.5.1, 2017. https://www.omg.org/spec/UML/2.5.1/
2. Team 2, Arch1: System Architecture, ENG1 Assessment 1. https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/docs/Arch1.pdf
