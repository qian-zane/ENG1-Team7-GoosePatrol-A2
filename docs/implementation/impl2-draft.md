# Assessment 2 Implementation Report

## 3a. Implementation

The executable extends the inherited Java/libGDX game.
The implemented features and architectural changes are
documented in Change2, Req2 and Arch2.

The published v1.7.3 preview includes difficulty-specific
waves, expanded inventory, spatial hidden events, scoring,
achievements, persistent rankings, an interactive tutorial,
obstacle-aware navigation and intermittent weather. The v1.7.3 correction improves supply visibility while preserving the original resupply interaction. Candidate v1.7.4 corrects screenshot orientation, replaces legacy branding and flap audio, and removes unused template code.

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
| libGDX 1.14.2 | Apache 2.0; Java rendering, input, audio and map support. |
| LWJGL 3.4.3 | BSD 3-Clause; configured desktop backend version constraint. |
| Native dependencies | GLFW, jemalloc and stb notices retained. FreeType 2.13.3: FTL; OpenAL Soft: LGPL. Exact FreeType source revision and upstream licences archived. | Release-specific LWJGL-3.4.3 source and build configuration are archived; independent rebuild remains unverified.
| JUnit 5.10.3; JaCoCo 0.8.13 | EPL 2.0; regression tests and coverage measurement. |
| Mockito 5.14.2 | MIT; isolates dependencies during testing. |
| Tiled; Construo 2.2.2 | Map editing and desktop packaging tools; tool and distributed-resource obligations distinguished. |
| Ranitaya city assets | CC BY 4.0; attribution recorded. |
| Mini Nature Tileset | Inherited scenery; local redistribution terms reviewed. |
| Cozy World Kit; VCR OSD Mono | Cozy World permits game use but restricts standalone redistribution; AI-generated artwork disclosed. Font redistribution unresolved. |
| Sprites and audio | Three inherited sprites and six sounds have verified generation provenance. A2 flap audio and icons have recorded generators; revised goose artwork has team-confirmed authorship. |

The asset register records individual resources, origins,
licence evidence and outstanding obligations. FreeType and OpenAL notices are bundled in the candidate. JLayer, JOrbis and jnigen-loader sources are archived. LGPL source correspondence and replacement obligations remain under review.

FR_TOKENS and its associated UR_TOKENS are not implemented.
QR_EXTENSIBLE is partially satisfied: item extensions may
require catalogue registration. Complete QR_DOCUMENTATION
and QR_LICENSING compliance is not established.
The supply station provides an alternative resource-management
mechanism without introducing a purchasing economy.

Independent Easy-mode winnability evaluation (QR_WINNABLE),
independent corroboration of reported platform checks and complete requirement
acceptance remain outstanding verification activities rather
than confirmed missing implementations. Runtime stability,
resource disposal and sustained memory behaviour require
additional verification before final acceptance.

[Asset and dependency register](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/main/docs/licensing/asset-register.csv)

[Outstanding licensing review](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/issues/22)

OpenAL Soft 1.25.2 upstream source is archived. External
native-path initialization passed; independent compilation
failed on the current Apple SDK. Exact build correspondence
and outstanding font and tileset redistribution rights
remain unresolved.
