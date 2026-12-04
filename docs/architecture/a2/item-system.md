# A2 Expanded Item System

Contributor: Qian Cao (qian-zane)

## Design

The expanded item system separates item behaviour,
temporary effects, collectible management and presentation.

| Component | Responsibility |
|---|---|
| Inventory | Item quantities, selection and successful use count |
| ItemCatalog | Shared presentation metadata |
| EffectManager | Gameplay-time effect durations |
| AreaEffects | World-space effect areas |
| FeedingZone | Periodic feeding and distinct-target limit |
| CollectibleManager | Pickup placement and collection |
| SpawnPositionFinder | Collision-aware random placement |
| ItemIcons | Texture loading, caching and disposal |
| InventoryView | Visual inventory and contextual descriptions |
| ItemInput | Keyboard selection and world item input |

## Design rationale

Separating gameplay rules from rendering allows automated
testing without a graphical application.

Pickup placement reuses the existing collision-aware
spawn infrastructure.

Shared metadata reduces inconsistency between inventory
descriptions and world pickup icons.

Inventory clicks are separated from world item actions
to avoid accidental consumption.

## Remaining verification

- Local effect radius and valid placement.
- Final item artwork and asset provenance.
- Gameplay balance and user evaluation.
- Actual graphical behaviour on supported platforms.
- Final requirement and architecture traceability.

This is a development document, not final assessment evidence.
