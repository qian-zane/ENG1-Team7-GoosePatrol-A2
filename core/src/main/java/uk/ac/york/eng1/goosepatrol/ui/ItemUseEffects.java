package uk.ac.york.eng1.goosepatrol.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import uk.ac.york.eng1.goosepatrol.item.Item;
import uk.ac.york.eng1.goosepatrol.item.ItemInput;

import java.util.ArrayList;
import java.util.List;

/** A2: Visual feedback for successful and unsuccessful item use. */
public final class ItemUseEffects {

    private static final float DURATION = 2.0f;

    private final Texture pixel;
    private final ItemIcons icons;
    private final List<Animation> animations = new ArrayList<>();

    private static final class Animation {
        final ItemInput.UseFeedback feedback;
        float age;

        Animation(ItemInput.UseFeedback feedback) {
            this.feedback = feedback;
        }
    }

    public ItemUseEffects(ItemIcons icons) {
        this.icons = icons;

        Pixmap p = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        p.setColor(Color.WHITE);
        p.fill();

        pixel = new Texture(p);
        p.dispose();
    }

    public void add(ItemInput.UseFeedback feedback) {
        if (feedback != null && feedback.item() != null) {
            animations.add(new Animation(feedback));
        }
    }

    public void update(float delta) {
        for (Animation animation : animations) {
            animation.age += delta;
        }

        animations.removeIf(a -> a.age >=
                (a.feedback.successful() ? 1.2f : DURATION));
    }

    private Color color(Item item) {
        return switch (item.getName()) {
            case "Oats" -> Color.TAN;
            case "Bread" -> Color.GOLD;
            case "Energy Drink" -> Color.LIME;
            case "Rubber Duck" -> Color.YELLOW;
            case "Frozen Peas" -> Color.CYAN;
            case "Golden Corn" -> Color.ORANGE;
            case "Umbrella" -> Color.VIOLET;
            case "Time Watch" -> Color.SKY;
            case "Picnic Basket" -> Color.GREEN;
            case "Mystery Potion" -> Color.MAGENTA;
            default -> Color.WHITE;
        };
    }

    public void drawRing(SpriteBatch batch, float x, float y,
                         float radius, Color color, float alpha) {
        batch.setColor(color.r, color.g, color.b, alpha);

        for (int i = 0; i < 64; i++) {
            double angle = i * Math.PI * 2 / 64;

            float px = x + (float) Math.cos(angle) * radius;
            float py = y + (float) Math.sin(angle) * radius;

            batch.draw(pixel, px - 1, py - 1, 3, 3);
        }

        batch.setColor(Color.WHITE);
    }

    public void draw(SpriteBatch batch) {
        for (Animation animation : animations) {
            var f = animation.feedback;
            float t = animation.age /
                    (f.successful() ? 1.2f : DURATION);
            float alpha = 1f - t;

            Color color = f.successful()
                    ? color(f.item()) : Color.RED;

            float radius = 8f + t * 65f;

            drawRing(batch, f.x(), f.y(), radius, color, alpha);

            if (f.successful()) {
                int count = switch (f.item().getName()) {
                    case "Bread", "Picnic Basket" -> 16;
                    case "Golden Corn", "Mystery Potion" -> 12;
                    default -> 8;
                };

                batch.setColor(color.r, color.g, color.b, alpha);

                for (int i = 0; i < count; i++) {
                    double angle = i * Math.PI * 2 / count + t;

                    float px = f.x() + (float) Math.cos(angle) * radius;
                    float py = f.y() + (float) Math.sin(angle) * radius;

                    batch.draw(pixel, px, py, 4f, 4f);
                }

                batch.setColor(1, 1, 1, alpha);

                batch.draw(icons.get(f.item()),
                        f.x() - 12,
                        f.y() + 12 + t * 30,
                        24, 24);
            }

            batch.setColor(Color.WHITE);
        }
    }

    public void drawStatus(SpriteBatch batch, BitmapFont font,
                           float x, float y) {
        if (animations.isEmpty()) return;

        Animation latest = animations.get(animations.size() - 1);

        font.setColor(latest.feedback.successful()
                ? Color.GREEN : Color.SALMON);

        font.draw(batch,
                latest.feedback.item().getName()
                + " " + latest.feedback.message(),
                x, y);

        font.setColor(Color.WHITE);
    }

    public void dispose() {
        animations.clear();
        pixel.dispose();
    }
}
