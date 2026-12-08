# Usability and resource balance

Date: 8 December 2026
Contributor: Qian Cao
Development branch: feature/v1.7-usability-polish

## Design decisions

- Provide an optional interactive tutorial before difficulty selection.
- Allow players to replay training through How to Play.
- Separate feeding items from utility items visually.
- Increase Hard starting food to 18 oats and 8 bread.
- Retain continuous wave progression without mandatory breaks.
- Introduce a fixed supply station instead of automatic wave rewards.
- Require three seconds of stationary interaction using R.
- Award five oats and two bread per successful interaction.
- Apply a twenty-second cooldown.
- Interrupt resupply on movement, damage, key release or leaving range.
- Keep the round timer and goose behaviour active during resupply.

## Rationale

The supply station introduces a trade-off between time,
positioning, resource availability and goose pressure.
Utility items can help players create opportunities to resupply.
Automatic wave rewards and mandatory preparation breaks were
rejected to preserve continuous gameplay.

## Automated verification

- Tests: 580
- Failures: 0
- Errors: 0
- Skipped: 0

## Manual verification

The interactive tutorial was accepted during developer playtesting.
Supply station placement, interaction feedback, radar accuracy
and Hard difficulty completion remain subject to manual verification.

The published v1.6.0 evaluation baseline remains separate.
Independent participant evaluation is not claimed here.
