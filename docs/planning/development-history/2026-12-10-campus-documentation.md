# Campus documentation consolidation

Date: 10 December 2026

Developer: Qian Cao

## Scope

- Synchronised candidate reports with the expanded campus,
  spatial events and optional secret garden.
- Updated seven architecture diagrams and rendered images.
- Updated module interfaces and requirement traceability.
- Linked the latest 723-test regression evidence.
- Updated website interaction guidance.
- Regenerated nine report previews and checked formal page limits.

## Verification

Tested source commit: `ab10455`.

Local automated tests: 723 passed, zero failures, errors or skips.

Line coverage: 91.27%.
Branch coverage: 77.12%.
Instruction coverage: 90.96%.

The following CI runs verify the subsequent evidence checkpoint
`857ee81`:

- CI_TEST: https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/48463319270 (success)
- CI_PLATFORM: https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/48463319283 (success)
- CI_WEBSITE: https://github.com/qian-zane/ENG1-Team7-GoosePatrol-A2/actions/runs/48463319260 (success)

## Report page check

```
Arch2-preview.pdf         Total:  7  Excluding cover:  6
CI2-preview.pdf           Total:  3  Excluding cover:  2
Change2-preview.pdf       Total:  5  Excluding cover:  4
Eval2-preview.pdf         Total:  3  Excluding cover:  2
Impl2-preview.pdf         Total:  2  Excluding cover:  1
Plan2-preview.pdf         Total:  4  Excluding cover:  3
Req2-preview.pdf          Total:  5  Excluding cover:  4
Risk2-preview.pdf         Total:  7  Excluding cover:  6
Test2-preview.pdf         Total:  4  Excluding cover:  3
```

## Remaining acceptance work

Independent evaluation and real-game acceptance remain separate
from automated regression. Final visual PDF review, asset licensing
and submission approval remain outstanding.

The candidate remains on a draft pull request. The published
v1.7.0 baseline is unchanged.
