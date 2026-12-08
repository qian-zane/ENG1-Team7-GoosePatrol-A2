# Navigation, animation and usability refinement

Date: 8 December 2026
Contributor: Qian Cao

## Implemented changes

- Footprint-aware A-star goose navigation.
- Local crowd avoidance and collision protection.
- Throttled route planning and visibility checks.
- Movement-driven player animation using existing sprite frames.
- Player visual scale increased to 140%, preserving collision geometry.
- Radar displays actual map collision geometry.
- Corrected radar marker projection.
- Supply station availability and cooldown displayed on radar.
- Optional F3 frame-rate and maximum frame-time diagnostics.
- Animation logic separated from rendering for independent testing.

## Automated verification

- tests: 592
- failures: 0
- errors: 0
- skipped: 0
- INSTRUCTION coverage: 83.26%
- BRANCH coverage: 71.14%
- LINE coverage: 84.60%
- COMPLEXITY coverage: 66.86%
- METHOD coverage: 87.63%
- CLASS coverage: 93.75%

## Developer playtesting

- Improved goose navigation accepted after manual playtesting.
- Reduced perceived frame drops after throttling navigation.
- Player animation and increased visual size accepted.
- Updated radar and diagnostics accepted in developer review.

## Outstanding verification

- Quantitative frame-rate measurements.
- Full Hard difficulty victory.
- Independent participant evaluation.
- Cross-platform visual verification.

The stable v1.6 evaluation release remains unchanged.
