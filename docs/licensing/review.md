# A2 Asset Licensing Review

Date: 4 December 2026
Reviewer: Qian Cao
Status: Preliminary review

## Cozy World Kit

Source: inherited Team N assets.
Creator: VibeForge (Hun AI Lab).
Evidence: assets/maps/cozy_world_kit_32_free/LICENSE.txt

Personal and commercial game use and modification are permitted.
Standalone asset redistribution and AI training are prohibited.

The creator discloses the use of PixelLab generative AI.

Action required:
Confirm whether distribution of raw assets within the public
source repository is permitted under the supplied licence.

## Mini Nature Tileset

Author: Anonymous.
Evidence: local readme.txt.txt.

Personal and commercial use, modification and redistribution
are permitted. Attribution is not required.

## Ranitaya City Essential Assets

Inherited building textures.
Original licence terms require confirmation.

## A2 Item Icons

Seven additional item icons were generated using the
project's tools/generate_item_icons.py script.

Development involved AI-assisted programming.
The generation script is retained as provenance evidence.

## A2 Audio

Background music generation tooling is retained in
tools/generate_background_music.py.

The provenance of modified sound effects must be checked
against their inherited versions and generation history.

## Dependencies

Existing third-party notices are retained in assets/licenses.
Dependency versions, copyright notices and applicable
redistribution obligations require final verification.

## Conclusion

The asset inventory has been established.
Full licence compliance has not yet been confirmed.

## Inherited implementation evidence

Source: docs/assessment1/Impl1.pdf.

The inherited team reported the following:

- Liberation Sans: SIL OFL 1.1.
- libGDX and StartupHelper: Apache 2.0.
- LWJGL: BSD 3-Clause.
- GLFW: zlib.
- jemalloc: BSD 2-Clause.
- stb: MIT or Unlicense.
- OpenAL Soft: LGPL 2.0.
- JLayer and JOrbis: LGPL 2.0 or later.
- Player, item and event graphics were produced
  using AI-assisted Python generation scripts.
- Six original sound effects were generated
  mathematically without external recordings.

These are inherited provenance statements,
not independent verification of every current file.

## Distribution review

The Cozy World licence permits integration into
games but prohibits standalone asset redistribution.

The treatment of raw assets in a public source
repository requires clarification.

The Mini Nature local licence explicitly permits
use, modification and redistribution.

Ranitaya original licence verification remains pending.

LGPL source availability and replacement obligations
must be reviewed before final distribution.

QR_LICENSING remains partially verified.

## Release licensing decision checklist

### Cozy World Kit

The inherited local licence permits commercial and
personal project use and modification.

Standalone redistribution and redistribution as part
of another asset pack are restricted.

The public source repository contains individual
asset files. Permission for this distribution context
requires clarification.

Status: unresolved.

### Ranitaya City Essential Assets

The inherited implementation report identifies the
asset pack. Original licence terms and applicable
redistribution permissions require confirmation.

Status: unresolved.

### Mini Nature Tileset

The inherited local readme provides licence evidence.
Retain the original readme and attribution information.

### Generated assets

A2 generation scripts provide provenance for the
background music and seven item icons.

Provenance alone does not establish that every
licensing and academic integrity obligation is met.

### Runtime dependencies

The runtime dependency tree and inherited licence
notices have been retained.

Review LGPL distribution obligations and confirm
that required notices accompany the executable.

### Release decision

Do not describe QR_LICENSING as fully satisfied
until outstanding obligations have been reviewed.
