package uk.ac.york.eng1.goosepatrol.item;

/**
 * A2: Presentation information for inventory items.
 */
public record ItemMetadata(
        String name,
        String description,
        String iconPath,
        String usageHint
) {
}
