// A2: New source file introduced during Assessment 2.
package uk.ac.york.eng1.goosepatrol.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import uk.ac.york.eng1.goosepatrol.item.Item;
import uk.ac.york.eng1.goosepatrol.item.ItemCatalog;

import java.util.HashMap;
import java.util.Map;

/** Manages textures used to display item icons. */
public final class ItemIcons {
    private final java.util.Map<String, Texture> effectTextures =
            new java.util.HashMap<>();


    private final Map<String, Texture> textures = new HashMap<>();

    public Texture get(Item item) {
        String path = ItemCatalog.forItem(item).iconPath();

        return textures.computeIfAbsent(path, this::load);
    }

    private Texture load(String path) {

        if (!path.isBlank() && Gdx.files.internal(path).exists()) {
            Texture texture = new Texture(Gdx.files.internal(path));

            texture.setFilter(
                    Texture.TextureFilter.Nearest,
                    Texture.TextureFilter.Nearest);

            return texture;
        }

        Pixmap pixmap = new Pixmap(
                32, 32, Pixmap.Format.RGBA8888);

        pixmap.setColor(Color.CLEAR);
        pixmap.fill();

        pixmap.setColor(Color.DARK_GRAY);
        pixmap.fillRectangle(3, 3, 26, 26);

        pixmap.setColor(Color.GOLD);
        pixmap.drawRectangle(3, 3, 26, 26);

        pixmap.fillCircle(16, 16, 6);

        Texture texture = new Texture(pixmap);
        pixmap.dispose();

        return texture;
    }

    public void dispose() {
        effectTextures.values().forEach(Texture::dispose);
        effectTextures.clear();

        textures.values().forEach(Texture::dispose);
        textures.clear();
    }

    /** Returns a cached icon for a timed effect. */
    public Texture getByPath(String path) {
        return effectTextures.computeIfAbsent(path, key -> {
            Texture texture = new Texture(Gdx.files.internal(key));
            texture.setFilter(
                    Texture.TextureFilter.Nearest,
                    Texture.TextureFilter.Nearest);
            return texture;
        });
    }
}
