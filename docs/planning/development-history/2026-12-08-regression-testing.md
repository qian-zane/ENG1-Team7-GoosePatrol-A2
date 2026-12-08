# Targeted regression testing

Date: 8 December 2026
Contributor: Qian Cao

## Changes
- Added 22 targeted regression tests.
- Verified goose movement, collision safety and rendering.
- Verified player animation frames, visual scaling and disposal.
- Verified map dimensions and resource lifecycle.
- Verified performance diagnostics and composure-based defeat.
- No production code changes.

## Verified results

| Metric | Before | After |
|---|---:|---:|
| Tests | 592 | 614 |
| Instruction | 83.26% | 87.33% |
| Branch | 71.14% | 74.56% |
| Line | 84.60% | 88.34% |
| Complexity | 66.86% | 70.58% |
| Method | 87.63% | 91.04% |
| Class | 93.75% | 95.83% |

All 614 tests passed, with no failures, errors or skipped tests.

Mock-based rendering tests verify application behaviour,
not actual GPU output or cross-platform visual correctness.

## Second regression batch

- Added 15 tactical overlay regression tests.
- Verified radar geometry, boundary clipping, supply status,
  charge warnings, targeting feedback and feeding progress.
- All 629 tests passed without failures, errors or skipped tests.
- TacticalOverlay line coverage: 68.09% to 94.33%.

| Metric | Result |
|---|---:|
| Instruction | 88.89% |
| Branch | 75.47% |
| Line | 89.37% |
| Complexity | 71.36% |
| Method | 91.40% |
| Class | 95.83% |

No production code changes.
