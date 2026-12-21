# Assessment 2 Implementation Report

## 3a. Implementation

The inherited Java/libGDX game is extended as documented in Change2, Req2 and Arch2.

The published v1.7.3 preview includes difficulty-specific
waves, expanded inventory, spatial hidden events, scoring,
achievements, persistent rankings, an interactive tutorial,
obstacle-aware navigation and intermittent weather. The v1.7.3 correction improves supply visibility while preserving the original resupply interaction. Candidate v1.7.4 corrects screenshot orientation, replaces legacy branding and flap audio, and removes unused template code.

A2 annotations and Git differences identify new and modified code. Regression verification supports maintainability and gameplay correctness.

[Source repository](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2)

[Candidate executable v1.7.4](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/GoosePatrol-1.7.4.jar)

[Historical v1.7.3 release](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/releases/tag/v1.7.3-delivery-review)

## 3b. Third-party resources and implementation limitations

| Resource | Suitability and licence position |
|---|---|
| libGDX 1.14.2 | Apache 2.0; Java rendering, input, audio and map support. |
| LWJGL 3.4.3 | BSD 3-Clause; configured desktop backend version constraint. |
| Native dependencies | GLFW, jemalloc and stb notices retained. FreeType 2.13.3: FTL; OpenAL Soft: LGPL. FreeType revision and LWJGL OpenAL sources archived; independent rebuild unverified. |
| JUnit 5.10.3; JaCoCo 0.8.13 | EPL 2.0; regression tests and coverage measurement. |
| Mockito 5.14.2 | MIT; isolates dependencies during testing. |
| Tiled; Construo 2.2.2 | Map editing and packaging; separate tool licensing review. |
| Ranitaya city assets | CC BY 4.0; attribution recorded. |
| Mini Nature Tileset | Inherited scenery; local redistribution terms reviewed. |
| Cozy World Kit; VCR OSD Mono | Cozy World permits game use but restricts standalone redistribution; AI-generated artwork disclosed. Font redistribution unresolved. |
| Sprites and audio | Three inherited sprites and six sounds have verified generation provenance. A2 flap audio and icons have recorded generators; revised goose artwork has team-confirmed authorship. |

The asset register records provenance and licence obligations. Native notices are bundled; relevant dependency sources are archived. LGPL compliance remains under review.

FR_TOKENS and its associated UR_TOKENS are not implemented.
QR_EXTENSIBLE is partially satisfied: item extensions may
require catalogue registration. Complete QR_DOCUMENTATION
and QR_LICENSING compliance is not established.
The supply station provides an alternative resource-management
mechanism without introducing a purchasing economy.

Independent winnability, platform acceptance, runtime stability and sustained memory behaviour remain unverified.

[Asset and dependency register](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/14b807f1ecb369155cad8d984f70dd751299d85a/docs/licensing/asset-register.csv)

[Outstanding licensing review](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/issues/22)

OpenAL sources and build instructions are archived. External loading passed; independent compilation failed. All 123 checked project classes and 71 direct game resources match the candidate JAR byte-for-byte. Full dependency correspondence and redistribution rights remain unverified.


[Development tool licensing review](https://qian-zane.github.io/ENG1-Team7-GoosePatrol-A2/development-tools.html)

On 21 December 2026, a build from the extracted review submission archive reproduced the submitted v1.7.4 JAR with an identical SHA256. All 123 project classes matched. The local Gradle dependency cache was available; this was not a clean-machine or independent third-party verification.
