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

    private float slotSize() {
        return Math.min(46f,
                Math.max(16f,
                    (UiScale.width() - 24f)
                    / columns() - 4f));
    }

    private float barWidth() {
        return columns() * (slotSize() + 4f) - 4f;
    }

    private float slotX(int index) {
        return (UiScale.width() - barWidth()) / 2f
                + (index % columns()) * (slotSize() + 4f);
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

        for (int i = 0; i < 10; i++) {
            float x = slotX(i);
            float y = slotY(i);

            boolean selected =
                    i == inventory.getSelectedIndex();

            rectangle(batch,
                    selected ? new Color(0.95f, 0.80f, 0.38f, 0.95f)
                             : new Color(0.72f, 0.76f, 0.70f, 0.45f),
                    x, y, size, size);

            rectangle(batch,
                    new Color(0.08f, 0.11f, 0.09f, 0.45f),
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
                    new Color(0.05f, 0.08f, 0.12f, 0.78f),
                    x, y, width, 110f);

            font.setColor(Color.GOLD);
            font.draw(batch, metadata.name(),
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
