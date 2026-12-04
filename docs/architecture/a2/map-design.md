# A2 Map and Spawn Architecture

Contributor: Qian Cao (qian-zane)
Date: 4 December 2026
Related issue: #18

## Inherited design

MapManager loads and renders the campus map.
CollisionManager detects overlap with rectangular
obstacles defined in the TMX collision layer.

The inherited GameScreen used fixed world dimensions
for player movement and camera positioning.

## A2 changes

### WorldBounds

Centralises playable world dimensions, rectangle
containment, movement clamping and camera constraints.

World dimensions are derived from TMX map properties
rather than duplicated numeric constants.

### SpawnPositionFinder

Provides bounded random position selection for
future collectible items.

Candidate rectangles are checked against:

- World boundaries.
- Map collision areas.
- Occupied rectangles supplied by the caller.

The service returns Optional.empty() if no valid
position is found within the attempt limit.

Randomness is injected to support repeatable tests.

### CollisionManager

Retains inherited rectangle collision detection.

Missing collision-layer data is treated as an invalid
map configuration rather than silently disabling
collision detection.

## Dependencies

GameScreen -> MapManager
MapManager -> WorldBounds
MapManager -> CollisionManager
MapManager -> SpawnPositionFinder
SpawnPositionFinder -> WorldBounds
SpawnPositionFinder -> CollisionManager

The future collectible manager can use the spawn
service without depending directly on rendering.

## Design rationale

Centralising boundary rules reduces duplicated
constants and improves maintainability.

Separating spawn selection from rendering allows
headless automated tests.

Bounded attempts prevent unbounded spawn loops.

## Limitations

A geometrically valid position is not necessarily
reachable from the player's starting position.

Actual collectible placement and collection require
integration with the future collectible module.

Full gameplay regression testing and team review
remain outstanding.
