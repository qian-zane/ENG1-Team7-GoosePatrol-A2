# Implementation

## 3a. Implementation

The code is in the [repository](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2) and the submitted executable is `GoosePatrol-1.7.4.jar` (SHA256 52ce1790...). The `a1-baseline` tag marks the inherited Team 2 code. A2 code is identified by an "A2" Javadoc marker and listed in a [source index](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/implementation/a2-source-index.csv) (62 new, 24 modified, 1 removed Java file). All 123 compiled project classes in the JAR are byte-identical to a fresh compile of the submitted source (a rebuild used a populated local Gradle cache, so it was not a clean-machine build).

## 3b. Third-party resources, licences and incomplete features

| Resource | Type | Licence | Use and position |
|---|---|---|---|
| libGDX 1.14.2 (incl. FreeType extension) | Runtime library | Apache-2.0 | Rendering, input, audio, Tiled maps; notice bundled |
| LWJGL 3.4.3 with GLFW, OpenGL, jemalloc, stb | Runtime native | BSD-3 / zlib / BSD-2 / MIT | Desktop backend; notices bundled in the JAR |
| FreeType 2.13.3 | Runtime native | FTL | Font rasterisation; licence and source revision archived |
| OpenAL Soft 1.25.2 | Runtime native | LGPL-2.0 | Audio. Source for the shipped revision, LWJGL build patch and relinking instructions archived; replacement by an external library tested. An independent native rebuild failed on the local SDK |
| JLayer 1.0.1-gdx, JOrbis 0.0.17 | Runtime library | LGPL | MP3/Ogg decoding; replaceable on the classpath (tested) |
| JUnit 5.10.3, Mockito 5.14.2, JaCoCo 0.8.13, Gradle; Tiled, Construo, Graphviz | Build, test and development tools | EPL-2.0 / MIT / EPL-2.0 / Apache-2.0; various | Not shipped in the JAR |
| Ranitaya City Essentials | Inherited art | CC BY 4.0 | Attribution bundled |
| Mini Nature Tileset | Inherited art | Bundled readme | Use, modification and redistribution permitted |
| Cozy World Kit 32 | Inherited art | Author licence | Game use and modification permitted; standalone redistribution prohibited; the author discloses AI-assisted creation. Whether publishing raw files in the public source counts as "standalone" is unresolved |
| VCR OSD Mono font | Inherited font | Author terms | Commercial game use reported as permitted; raw font redistribution unconfirmed |
| Sprites, icons, sounds, music | Generated / team-made | Provenance recorded | Generation records or team authorship recorded for each file |

The 75-entry [asset register](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/blob/52b5ef0fdf58fdb242ee8846e73a2d368ed1f1e0/docs/licensing/asset-register.csv) records the origin and obligations of each file. QR_LICENSING is not claimed as met until the Cozy World and font questions ([issue #22](https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/issues/22)) are answered by their authors.

**Not implemented or not fully met.** **FR_TOKENS/UR_TOKENS** (Could): token purchasing is not implemented; the supply station gives limited resupply instead. **QR_EXTENSIBLE**: a new item needs a subclass plus a catalogue entry, not a single class (CD11 pending). **QR_DOCUMENTATION**: all 88 main source files have class-level Javadoc, but only 89 of 375 public methods do (scripted count, 21 December 2026). **QR_WINNABLE, QR_NEWBIE, QR_STABLE**: implemented but not fully verified (too little attempt data; no 30-minute endurance run; see Test2, Eval2).
