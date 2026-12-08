# v1.7 final developer acceptance

Date: 8 December 2026
Contributor: Qian Cao (Zane)

## Developer gameplay verification

Hard mode was completed successfully on macOS.

- Score: 4795
- Time played: 02:18
- Geese fed: 30
- Waves completed: 5/5
- Items used: 78
- Hidden events triggered: 5
- Time remaining displayed: 161 seconds
- Achievements: Duck Discoverer and Event Explorer
- Score submission succeeded.

These results were observed in the developer's victory screenshot.
This was developer acceptance, not independent user evaluation.

## Performance

Earlier manual observations showed approximately 100-120 FPS,
with occasional stuttering. An Easy-mode screenshot showed
120 FPS and a maximum sampled frame interval of 14 ms.

Navigation optimisation was attempted to reduce allocation
and visibility-check overhead. The developer subsequently
reported successful gameplay and Hard-mode completion.

No controlled post-optimisation frame-time benchmark was recorded.
The earlier FPS observation is not a cross-platform guarantee.

## Documentation and regression

The How to Play screen now documents resupply, radar,
performance monitoring, fullscreen and screenshot controls.

Final local regression evidence is stored in:
docs/testing/evidence/2026-12-08-v1.7-final/

The previous cross-platform CI results apply to the earlier
revision. The final changes require fresh CI verification.

## Outstanding

- Independent user evaluation and ethical approval confirmation.
- Cross-process leaderboard persistence verification.
- Website and report alignment with the final implementation.
- Asset licensing review and team approval before release.

AI assistance was used for implementation and test preparation.

### Version and persistence verification

On 8 December 2026, Qian Cao manually relaunched the
v1.7.0 executable on macOS and confirmed the menu version,
retained Hard-mode leaderboard score of 4795, and normal
operation. This is developer-reported cross-process
persistence evidence, not independent user evaluation.
