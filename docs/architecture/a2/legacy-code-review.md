# Legacy Code Review

## Identified concerns

- PlayerMovement.quickUse always returns false.
- PlayerMovement.dropItem reassigns a local inventory
  reference rather than clearly modifying the caller.
- HEGooseSpeed uses wall-clock timing.
- HEItems does not independently prevent repeated
  activation.
- TargetedFood requires usage verification.

## Current implementation

The integrated game creates five AdventureEvent
instances.

MovementDirection and SafeMovement provide newer
movement and collision-handling mechanisms.

## Review strategy

Confirm actual runtime call paths before modifying
or removing inherited components.

Avoid unnecessary regression risk immediately
before independent user evaluation.

No legacy component is classified as unreachable
solely because a direct constructor call is absent.
