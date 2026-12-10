package uk.ac.york.eng1.goosepatrol.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import uk.ac.york.eng1.goosepatrol.mechanics.PlayerVitals;

/** A2: Compact graphical status indicators. */
public final class StatusPanel {

    private final Texture pixel;

    private static final Color PANEL =
            new Color(0.07f, 0.13f, 0.10f, 0.76f);

    private static final Color TRACK =
            new Color(0.20f, 0.23f, 0.21f, 1f);

    private static final Color COMPOSURE =
            new Color(0.20f, 0.72f, 0.85f, 1f);

    private static final Color STAMINA =
            new Color(0.42f, 0.74f, 0.39f, 1f);

    private static final Color GOLD =
            new Color(0.95f, 0.76f, 0.31f, 1f);

    private static final Color CAUTION =
            Color.valueOf("F5AE42");

    private static final Color DANGER =
            Color.valueOf("FF514D");

    public static int composureWarningLevel(int composure) {
        return composure <= 15 ? 2 : composure <= 30 ? 1 : 0;
    }

    public StatusPanel() {
        Pixmap p = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        p.setColor(Color.WHITE);
        p.fill();
        pixel = new Texture(p);
        p.dispose();
    }

    private void rect(SpriteBatch batch, float x, float y,
                      float w, float h, Color color) {
        batch.setColor(color);
        batch.draw(pixel, x, y, w, h);
        batch.setColor(Color.WHITE);
    }

    public void bar(SpriteBatch batch, float x, float y,
                    float width, float height,
                    float fraction, Color color) {

        fraction = Math.max(0f, Math.min(1f, fraction));

        rect(batch, x, y, width, height, TRACK);
        rect(batch, x, y, width * fraction, height, color);
    }


    public void drawPlayer(SpriteBatch batch, BitmapFont font,
                           PlayerVitals vitals, float height,
                           int seconds, int items, int events) {

        float x = 10f;
        float y = height - 96f;

        rect(batch, x, y, 210f, 86f, PANEL);

        font.setColor(Color.WHITE);

        font.draw(batch, "CALM", x + 8, y + 77);

        int warning = composureWarningLevel(vitals.getComposure());
        Color calmColor = warning == 2 ? DANGER
                : warning == 1 ? CAUTION : COMPOSURE;

        bar(batch, x + 60, y + 62, 142, 12,
                vitals.getComposure() / 100f, calmColor);

        font.draw(batch, vitals.getComposure() + "/100",
                x + 95, y + 75);

        font.draw(batch, "STA", x + 8, y + 55);

        bar(batch, x + 60, y + 40, 142, 12,
                vitals.getStamina() / 100f, STAMINA);

        font.draw(batch, (int) vitals.getStamina() + "/100",
                x + 95, y + 53);

        String time = String.format("%02d:%02d",
                seconds / 60, seconds % 60);

        font.draw(batch, time, x + 8, y + 30);

        bar(batch, x + 72, y + 17, 130, 8,
                seconds / 300f, GOLD);

        if (warning > 0) {
            rect(batch,x,y-30f,210f,26f,PANEL);
            font.setColor(calmColor);
            font.draw(batch,
                    warning == 2 ? "DANGER! Move away!"
                                 : "Low calm! Move away",
                    x+8f,y-11f);
            font.setColor(Color.WHITE);
        }

        if (warning == 2) {
            float w = UiScale.width();
            Color edge = new Color(1f,0.12f,0.08f,0.25f);
            Color inner = new Color(1f,0.12f,0.08f,0.08f);

            rect(batch,0,0,w,5f,edge);
            rect(batch,0,height-5f,w,5f,edge);
            rect(batch,0,5f,5f,height-10f,edge);
            rect(batch,w-5f,5f,5f,height-10f,edge);

            rect(batch,5f,5f,w-10f,8f,inner);
            rect(batch,5f,height-13f,w-10f,8f,inner);
            rect(batch,5f,13f,8f,height-26f,inner);
            rect(batch,w-13f,13f,8f,height-26f,inner);
        }
    }

    public void drawCounters(SpriteBatch batch, BitmapFont font,
                             float width, float height,
                             int items, int events) {

        float x = width / 2f - 90f;

        rect(batch, x, height - 38f, 180f, 28f, PANEL);

        font.setColor(Color.WHITE);
        font.draw(batch,
                "Items " + items + "  Events " + events,
                x + 8, height - 17f);
    }

    public void drawWaves(SpriteBatch batch, BitmapFont font,
                          float width, float height,
                          int wave, int total, int remaining) {

        float x = width - 150f;
        float y = height - 72f;

        rect(batch, x, y, 140f, 62f, PANEL);

        font.setColor(Color.WHITE);
        font.draw(batch, "Wave " + wave + "/" + total,
                x + 8, y + 53);

        float segment = 124f / Math.max(1, total);

        for (int i = 0; i < total; i++) {
            Color color = i + 1 < wave ? STAMINA
                    : i + 1 == wave ? GOLD : TRACK;

            rect(batch, x + 8 + i * segment,
                    y + 28, segment - 3, 7, color);
        }

        font.draw(batch, "Geese: " + remaining,
                x + 8, y + 21);
    }

    public void drawEffect(SpriteBatch batch, BitmapFont font,
                           Texture icon, String name,
                           float remaining, float duration,
                           float x, float y) {

        rect(batch, x, y, 184f, 44f, PANEL);

        if (icon != null) {
            batch.draw(icon, x + 6, y + 7, 30, 30);
        }

        font.setColor(Color.WHITE);
        font.draw(batch,
                name + " " + (int) Math.ceil(remaining) + "s",
                x + 42, y + 36);

        bar(batch, x + 42, y + 8, 130, 7,
                remaining / Math.max(0.01f, duration), GOLD);
    }

    public void dispose() {
        pixel.dispose();
    }
}
