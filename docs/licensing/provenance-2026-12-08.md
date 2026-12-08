# Asset provenance verification

Date: 2026-12-08
Reviewer: Qian Cao
Related issue: #22

## Findings

- Git blob comparison confirms the inherited map definitions,
  Cozy World assets and original sprites remain unchanged.
- The seven original sound effects were modified during A2.
- Seven additional item icons and background music are A2 additions.
- Historical commit b75fb5d records generation of oats, bread
  and energy drink icons.
- Historical commit aad51a2 records map asset attribution.
- Ranitaya paths contain Unicode characters; the initial
  comparison produced misleading NEW classifications.

## Font correction

The bundled font is VCR OSD Mono 1.001, not Liberation Sans.
Local metadata identifies MrManet and the 2015 release.

Source: https://www.dafont.com/vcr-osd-mono.font

Author statement confirming commercial use:
https://www.dafont.com/font-comment.php?file=vcr_osd_mono

The statement is dated 24 February 2017.
Font-file redistribution permission remains unresolved.

## Map assets

- Ranitaya Studios:
  https://ranitaya-studios.itch.io/ranitayas-city-essential
- Previously recorded licence: CC BY 4.0.
- Current source confirms personal and commercial project use
  and modification. The precise redistribution terms require
  final verification.
- Cozy World Kit: raw asset redistribution remains unresolved.
- Mini Nature: inherited local redistribution terms retained.

## Runtime dependencies

The executable contains eight inherited licence notices.
FreeType native binaries are also included.
FreeType notices and LGPL source and replacement obligations
require further review.

## Decision

No game assets or gameplay were modified during this audit.
No full compliance claim is made.
Issue #22 remains open.


## Additional verified evidence

- All five Ranitaya building images match the A1 baseline.
  Unicode-aware Git comparison corrected the earlier result.
- Commit 762cb23 records the new background music and
  modification of seven inherited sound effects.
- Commit bdd7698 records seven new item icons and their
  generation script.
- CoreMain.java loads font/font.ttf.
- The legacy Main.java references libgdx.png.
  Removal requires checking entry points and legacy tests.
- The Mini Nature local licence explicitly permits
  redistribution and requires no attribution.
- Cozy World permits project use but prohibits standalone
  asset redistribution and AI model training.
