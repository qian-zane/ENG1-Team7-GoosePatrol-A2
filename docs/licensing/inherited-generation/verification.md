# Inherited asset provenance verification

Verified on 15 December 2026 against v1.7.3.

## Sprite reproduction

- Backpack: exact RGBA pixel match.
- Duck: exact RGBA pixel match.
- Student: exact RGBA pixel match.
- Goose: original generator recovered; current sprite differs.
  Modification history includes ae4f415.

## Audio verification

Original audio introduced in 4e5d9e7.
Audio modifications recorded in 762cb23.

| Asset | Correlation | Gain | Maximum residual |
|---|---:|---:|---:|
| eat.wav | 0.99999997 | 0.14997 | 0.95 |
| event.wav | 1.00000000 | 0.29998 | 0.90 |
| honk.wav | 0.99999999 | 0.21996 | 1.03 |
| lose.wav | 0.99999999 | 0.29997 | 0.90 |
| wave.wav | 1.00000000 | 0.30000 | 0.90 |
| win.wav | 1.00000000 | 0.34997 | 1.00 |

Results are consistent with amplitude scaling and PCM rounding.
The original generators synthesise audio without external recordings.

Flap audio provenance remains unresolved.

## Dependency source headers

- JLayer 1.0.1-gdx: LGPL-2.0-or-later.
- JOrbis 0.0.17: LGPL-2.0-or-later.
- gdx-jnigen-loader 2.5.2: Apache-2.0.

Licence identification does not establish full redistribution
compliance. Corresponding source and relinking obligations
remain subject to review.
