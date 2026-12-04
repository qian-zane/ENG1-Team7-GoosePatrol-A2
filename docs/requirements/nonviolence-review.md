# Non-violence Compliance Review

Date: 4 December 2026
Status: Corrective development proposed

## Baseline constraint

The inherited UR_NONVIOLENT and QR_NO_HARM
requirements prohibit violent interactions and
animations depicting injury.

Arch1 explicitly records the removal of player
damage and health loss from its earlier design.

## Identified discrepancy

The initial A2 extension introduced health,
damage and attack mechanics that may conflict
with the inherited client constraint.

## Proposed corrective action

- Replace physical damage with non-contact pressure.
- Represent player composure rather than health.
- Retain avoidable goose approach behaviour.
- Remove visual representations of injury.
- Represent early defeat as becoming overwhelmed.
- Preserve the inherited non-violence requirements.
- Repeat automated and manual regression testing.

## Acceptance

Compliance requires verification of gameplay,
animations, interface terminology and round outcomes.

This review does not constitute client approval
or completed requirement verification.
