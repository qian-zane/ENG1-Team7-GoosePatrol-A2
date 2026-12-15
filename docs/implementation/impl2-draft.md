# Assessment 2 Implementation Report

## 3a. Implementation

The executable extends the inherited Java/libGDX game.
The implemented features and architectural changes are
documented in Change2, Req2 and Arch2.

The published v1.7.3 preview includes difficulty-specific
waves, expanded inventory, spatial hidden events, scoring,
achievements, persistent rankings, an interactive tutorial,
obstacle-aware navigation and intermittent weather. The v1.7.3 correction improves supply visibility while preserving the original resupply interaction.

New and modified production source files are identified
through A2 annotations and contextual Git differences.
Implementation review prioritises correct gameplay behaviour,
maintainability and stable execution. Optional additions must
not compromise existing functionality.

[Source repository](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2)

[Executable](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/GoosePatrol-1.7.3.jar)

## 3b. Third-party resources and implementation limitations

| Resource | Suitability and licence position |
|---|---|
| libGDX and LWJGL | Cross-platform Java game development; dependency notices retained. |
| JUnit and JaCoCo | EPL-licensed testing tools; repeatable automated testing and coverage measurement. |
| Tiled | Retained map-editing workflow and tile-map compatibility. |
| Ranitaya city assets | Campus expansion; CC BY 4.0 attribution recorded. |
| Cozy World Kit | Inherited visual consistency; standalone redistribution permission requires clarification. |
| VCR OSD Mono | Consistent pixel-art typography; redistribution permission requires confirmation. |
| Inherited sprites and audio | Preserve visual and audio continuity; individual provenance remains under review. |

The asset register records individual resources, origins,
licence evidence and outstanding obligations. Dependency
notices do not alone establish complete licence compliance.

FR_TOKENS, optional token-based purchasing, is not implemented.
The supply station provides an alternative resource-management
mechanism without introducing a purchasing economy.

Independent Easy-mode winnability evaluation (QR_WINNABLE),
remaining interactive platform checks and complete requirement
acceptance are outstanding verification activities rather
than confirmed missing implementations. Runtime stability,
resource disposal and sustained memory behaviour require
additional verification before final acceptance.

[Asset and dependency register](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/main/docs/licensing/asset-register.csv)

[Outstanding licensing review](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/issues/22)
