# Gameplay and UI Development History

Date: 4 December 2026
Contributor: Qian Cao (qian-zane)
Branch: feature/expanded-items
Implementation checkpoint: bdd7698

## Development iterations

| Stage | Change | Rationale |
|---|---|---|
| 1 | Expanded item system to ten item types | Increase gameplay variety and strategic choices |
| 2 | Item icons and hover descriptions | Improve discoverability and reduce learning effort |
| 3 | Target indicators and item-use feedback | Communicate targeting and action outcomes |
| 4 | Player health and damage feedback | Introduce readable consequences for goose attacks |
| 5 | Sprinting and stamina management | Enable tactical escape without unlimited sprinting |
| 6 | Graphical health, stamina and timer bars | Reduce reliance on textual information |
| 7 | Smaller, more transparent HUD panels | Reduce obstruction of the game world |
| 8 | Bottom-centred inventory hotbar | Improve screen organisation and item selection |
| 9 | Responsive UI scaling and F11 fullscreen | Support different display sizes |
| 10 | Increased HUD and inventory scale | Improve readability following developer review |
| 11 | Goose attack warnings and charge effects | Improve enemy behaviour and attack readability |
| 12 | Graphical timed-effect indicators | Communicate active effects and remaining durations |

## Design alternatives

- Text-only status display was replaced by graphical bars.
- Large opaque panels were replaced by compact translucent panels.
- The two-row inventory was replaced by a horizontal hotbar.
- Fixed-size interface elements were replaced by responsive scaling.
- Unlimited sprinting was avoided through stamina consumption and recovery.
- Charge attacks include warning and recovery states.

## Verification evidence

Local automated test results:
- Total: 187
- Failures: 0
- Errors: 0
- Skipped: 0

The implementation checkpoint was successfully pushed
to the remote feature branch.

## Outstanding verification

- Actual wing-spread attack sprites.
- Charge collision and movement edge cases.
- Stamina consumption when movement is obstructed.
- Fullscreen targeting and interface interaction.
- Gameplay difficulty and balance.
- Formal user evaluation.
- Team review and acceptance of additional gameplay mechanics.
- Final asset licensing and AI-assistance documentation.

Developer observations are not formal user evaluation results.
Passing automated tests does not establish that every
graphical or gameplay requirement has been satisfied.

## Related documentation

- docs/architecture/a2/item-system.md
- docs/testing/expanded-items-2026-12-04.md
- docs/contributions/qian-cao.md
- assets/assets.txt

## Screenshot evidence tooling

- Added F12 screenshot capture.
- Timestamped PNG filenames prevent accidental overwrites.
- Local screenshots are excluded from version control.
- Selected evidence is retained under docs/evidence/ui.
- Manual verification is pending.
