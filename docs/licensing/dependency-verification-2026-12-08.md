# Runtime dependency licence verification

Date: 2026-12-08
Reviewer: Qian Cao
Issue: #22

## Verified Maven metadata

| Component | Version | Declared licence |
|---|---|---|
| libGDX | 1.14.2 | Apache-2.0 |
| gdx-freetype | 1.14.2 | Apache-2.0 |
| gdx-freetype-platform | 1.14.2 | Apache-2.0 |
| LWJGL OpenAL binding | 3.4.3 | BSD-3-Clause |
| JLayer | 1.0.1-gdx | LGPL-2.1 |
| JOrbis | 0.0.17 | LGPL; exact version pending |

Evidence: local Gradle Maven POM metadata and cached archives.

## Upstream references

- https://github.com/libgdx/libgdx
- https://github.com/LWJGL/lwjgl3
- https://github.com/libgdx/jlayer-gdx
- https://www.jcraft.com/jorbis/
- https://freetype.org/
- https://openal-soft.org/

## Distribution obligations

The Java wrapper licence does not establish the licence
of every bundled native library.

The current executable includes eight inherited licence
notices. FreeType and OpenAL native notices require
separate verification.

Matching JLayer and JOrbis source archives are present
in the local Gradle cache. Their availability alone does
not establish compliance for recipients of the executable.

Corresponding source availability, applicable notices
and library replacement obligations remain under review.

No full distribution compliance claim is made.
