// A2: New source file introduced during Assessment 2.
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
        return 12f + (index == inventory.getSelectedIndex() ? 6f : 0f)
                + (rows - 1 - index / columns())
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

        for (int i = 0; i < 10; i++) {
            float x = slotX(i);
            float y = slotY(i);

            boolean selected =
                    i == inventory.getSelectedIndex();

            rectangle(batch,
                    selected ? new Color(0.95f, 0.80f, 0.38f, 0.95f)
                             : (i < inventory.getFoodCount()
    ? new Color(0.82f, 0.72f, 0.43f, 0.65f)
    : new Color(0.43f, 0.69f, 0.85f, 0.65f)),
                    x, y, size, size);

            rectangle(batch,
                    new Color(0.07f, 0.13f, 0.10f, 0.68f),
                    x + 2, y + 2, size - 4, size - 4);

            if (i < inventory.getItems().size()) {
                rectangle(batch,
                        i < inventory.getFoodCount()
                            ? Color.GOLD : Color.SKY,
                        x+2f,y+size-4f,size-4f,2f);
            }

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

        if (hover < 0 && selectedIndex >= 0
                && selectedIndex < inventory.getItems().size()) {
            Item item = inventory.getItems().get(selectedIndex);
            var info = ItemCatalog.forItem(item);

            float width = Math.min(270f,UiScale.width()-16f);
            float x = Math.max(8f,Math.min(
                    slotX(selectedIndex),
                    UiScale.width()-width-8f));
            float y = slotY(0)+size+14f;

            rectangle(batch,Color.valueOf("B6A365"),
                    x,y,width,46f);
            rectangle(batch,Color.valueOf("172B20"),
                    x+1f,y+1f,width-2f,44f);

            batch.draw(icons.get(item),x+6f,y+8f,30f,30f);

            font.setColor(Color.GOLD);
            font.draw(batch,info.name(),x+42f,y+38f);
            font.setColor(Color.WHITE);

            font.draw(batch,
                    item.getUses()==0 ? "Empty" : compactEffect(item),
                    x+42f,y+17f);
        }

        if (hover >= 0 && hover < inventory.getItems().size()) {
            Item item = inventory.getItems().get(hover);
            var metadata = ItemCatalog.forItem(item);

            float width = Math.min(
                    340f, UiScale.width() - 40f);

            float x = Math.max(8f, Math.min(
                    slotX(hover),
                    UiScale.width() - width - 8f));
            float y = slotY(0) + size + 14f;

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

    private String compactEffect(Item item) {
        return switch (ItemCatalog.forItem(item).name()) {
            case "Oats" -> "+1 feed / 1 goose";
            case "Bread" -> "+1 each / max 3 geese";
            case "Golden Corn" -> "+3 feeds / 1 goose";
            case "Energy Drink" -> "Speed +50% | 8s";
            case "Frozen Peas" -> "Slow 50% | 6s";
            case "Time Watch" -> "Freeze | 4s";
            case "Rubber Duck" -> "Decoy | 8s";
            case "Umbrella" -> "Repel | 6s";
            case "Picnic Basket" -> "3 geese | 6s";
            case "Mystery Potion" -> "? Random effect";
            default -> "Click to use";
        };
    }

    public void dispose() {
        pixel.dispose();
    }
}
