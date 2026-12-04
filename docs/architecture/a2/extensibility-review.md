# Item Extensibility Review

Date: 4 December 2026

Requirement: QR_EXTENSIBLE

## Existing strengths

Item defines a common abstraction for item behaviour.

Subclasses implement their own apply method while the
base class controls validation and consumption of uses.

Inventory accepts Item instances without depending on
specific subclasses in its storage and selection logic.

Feedable separates feeding behaviour from concrete
goose implementations.

## Remaining limitations

ItemCatalog uses explicit type-based metadata lookup.

Starting inventory and map pickup construction contain
explicit references to concrete item classes.

Consequently, introducing a fully integrated item with
custom metadata and spawn behaviour may require changes
outside the new subclass.

## Alternatives

1. Retain the existing explicit catalogue.
2. Move metadata ownership into item subclasses.
3. Introduce an extensible registration mechanism.

The existing approach is simple but has a measurable
extension cost. Further refactoring should be justified
against integration risk and remaining project time.

## Verification

ItemExtensionTest examines whether a previously unknown
subclass can be stored, selected, combined and used.

These tests cover the inventory extension mechanism,
not the entire process of adding a production item.

Full compliance with QR_EXTENSIBLE remains unconfirmed.
