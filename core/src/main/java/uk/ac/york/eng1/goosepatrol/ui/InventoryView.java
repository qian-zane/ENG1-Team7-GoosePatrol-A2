package uk.ac.york.eng1.goosepatrol.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import uk.ac.york.eng1.goosepatrol.item.Inventory;
import uk.ac.york.eng1.goosepatrol.item.Item;
import uk.ac.york.eng1.goosepatrol.item.ItemCatalog;

/** Renders inventory slots and item interaction feedback. */
public final class InventoryView {

    private final Inventory inventory;
    private final ItemIcons icons;
    private final Texture pixel;
    private int lastSelected = -1;
    private Item lastSelectedItem;
    private float selectionHintTime = 0f;

    public InventoryView(Inventory inventory, ItemIcons icons) {
        this.inventory = inventory;
        this.icons = icons;

        Pixmap p = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        p.setColor(Color.WHITE);
        p.fill();

        pixel = new Texture(p);
        p.dispose();
    }


    private int columns() {
        return UiScale.width() >= 460 ? 10 : 5;
    }

    private float categoryGap() {
        int food = inventory.getFoodCount();
        return food > 0 && food < inventory.getItems().size()
                && food % columns() != 0 ? 16f : 0f;
    }

    private float slotSize() {
        return Math.min(46f,
                Math.max(16f,
                    (UiScale.width() - 24f - categoryGap())
                    / columns() - 4f));
    }

    private float barWidth() {
        return columns() * (slotSize() + 4f) - 4f + categoryGap();
    }

    private float slotX(int index) {
        int boundary = inventory.getFoodCount() % columns();
        return (UiScale.width() - barWidth()) / 2f
                + (index % columns()) * (slotSize() + 4f)
                + (index % columns() >= boundary ? categoryGap() : 0f);
    }

    private float slotY(int index) {
        int rows = 10 / columns();
        return 12f + (rows - 1 - index / columns())
                * (slotSize() + 4f);
    }

    public int hoveredSlot() {
        float x = UiScale.mouseX();
        float y = UiScale.mouseY();

        for (int i = 0; i < 10; i++) {
            float sx = slotX(i);
            float sy = slotY(i);

            if (x >= sx && x < sx + slotSize()
                    && y >= sy && y < sy + slotSize()) {
                return i;
            }
        }

        return -1;
    }

    public boolean handleClick() {
        int index = hoveredSlot();

        if (index < 0) {
            return false;
        }

        inventory.select(index);

        return true;
    }

    private void rectangle(
            SpriteBatch batch, Color color,
            float x, float y, float w, float h) {

        batch.setColor(color);
        batch.draw(pixel, x, y, w, h);
        batch.setColor(Color.WHITE);
    }

    public void draw(SpriteBatch batch, BitmapFont font) {
        float size = slotSize();

        int selectedIndex = inventory.getSelectedIndex();

        Item currentItem = selectedIndex >= 0
                && selectedIndex < inventory.getItems().size()
                ? inventory.getItems().get(selectedIndex) : null;

        if (selectedIndex != lastSelected
                || currentItem != lastSelectedItem) {
            selectionHintTime = lastSelected == -1 ? 8f : 6f;
            lastSelected = selectedIndex;
            lastSelectedItem = currentItem;
        } else {
            selectionHintTime = Math.max(0f,
                    selectionHintTime - Gdx.graphics.getDeltaTime());
        }

        for (int i = 0; i < 10; i++) {
            float x = slotX(i);
            float y = slotY(i);

            boolean selected =
                    i == inventory.getSelectedIndex();

            rectangle(batch,
                    selected ? new Color(0.95f, 0.80f, 0.38f, 0.95f)
                             : (i < inventory.getFoodCount()
    ? new Color(0.82f, 0.72f, 0.43f, 0.65f)
    : new Color(0.72f, 0.76f, 0.70f, 0.45f)),
                    x, y, size, size);

            rectangle(batch,
                    new Color(0.07f, 0.13f, 0.10f, 0.68f),
                    x + 2, y + 2, size - 4, size - 4);

            font.draw(batch,
                    Integer.toString((i + 1) % 10),
                    x + 4, y + size - 3);

            if (i >= inventory.getItems().size()) {
                continue;
            }

            Item item = inventory.getItems().get(i);

            if (item.getUses() == 0) {
                batch.setColor(0.5f, 0.5f, 0.5f, 0.6f);
            }

            batch.draw(icons.get(item),
                    x + size * 0.23f,
                    y + size * 0.22f,
                    size * 0.54f,
                    size * 0.54f);

            batch.setColor(Color.WHITE);

            font.draw(batch,
                    Integer.toString(item.getUses()),
                    x + size * 0.58f, y + 13f);
        }

        int hover = hoveredSlot();

        if (hover < 0 && selectionHintTime > 0f
                && selectedIndex >= 0
                && selectedIndex < inventory.getItems().size()) {

            Item selectedItem = inventory.getItems().get(selectedIndex);
            var info = ItemCatalog.forItem(selectedItem);

            float width = Math.min(400f, UiScale.width() - 24f);
            float x = (UiScale.width() - width) / 2f;
            float y = slotY(0) + size + 8f;
            float alpha = Math.min(1f, selectionHintTime * 2f);

            rectangle(batch,
                    new Color(0.07f, 0.13f, 0.10f, 0.82f * alpha),
                    x, y, width, 94f);

            font.setColor(1f, 0.86f, 0.50f, alpha);
            font.draw(batch,
                    info.name() + "  x" + selectedItem.getUses(),
                    x + 6, y + 84f, width - 12f,
                    com.badlogic.gdx.utils.Align.center, false);

            font.setColor(1f, 1f, 1f, alpha);
            font.draw(batch,
                    selectedItem.getUses() > 0
                            ? info.description() : "Unavailable",
                    x + 8, y + 59f, width - 16f,
                    com.badlogic.gdx.utils.Align.center, true);

            font.setColor(0.75f,0.94f,0.75f,alpha);
            font.draw(batch,
                    selectedItem.getUses() > 0
                            ? info.usageHint()
                            : "Select another item.",
                    x + 8, y + 24f, width - 16f,
                    com.badlogic.gdx.utils.Align.center, true);

            font.setColor(Color.WHITE);
        }

        if (hover >= 0 && hover < inventory.getItems().size()) {
            Item item = inventory.getItems().get(hover);
            var metadata = ItemCatalog.forItem(item);

            float width = Math.min(
                    340f, UiScale.width() - 40f);

            float x = Math.max(8f, Math.min(
                    slotX(hover),
                    UiScale.width() - width - 8f));
            float y = slotY(0) + size + 12f;

            rectangle(batch,
                    new Color(0.07f, 0.13f, 0.10f, 0.90f),
                    x, y, width, 110f);

            font.setColor(Color.GOLD);
            font.draw(batch,
                    metadata.name() + "  x" + item.getUses(),
                    x + 10, y + 98);

            font.setColor(Color.WHITE);
            font.draw(batch, metadata.description(),
                    x + 10, y + 74,
                    width - 20, 8, true);

            font.draw(batch,
                    item.getUses() <= 0
                            ? "Unavailable"
                            : metadata.usageHint(),
                    x + 10, y + 32,
                    width - 20, 8, true);
        }
    }

    public void dispose() {
        pixel.dispose();
    }
}
