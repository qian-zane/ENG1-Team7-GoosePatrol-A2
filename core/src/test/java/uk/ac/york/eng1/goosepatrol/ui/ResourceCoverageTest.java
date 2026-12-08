package uk.ac.york.eng1.goosepatrol.ui;

import com.badlogic.gdx.*;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.*;
import uk.ac.york.eng1.goosepatrol.item.Oats;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ResourceCoverageTest {
    private Graphics graphics;
    private Input input;
    private Files files;

    @BeforeEach
    void setup() {
        graphics = Gdx.graphics;
        input = Gdx.input;
        files = Gdx.files;
        Gdx.graphics = mock(Graphics.class);
        Gdx.input = mock(Input.class);
        Gdx.files = mock(Files.class);
    }

    @AfterEach
    void restore() {
        Gdx.graphics = graphics;
        Gdx.input = input;
        Gdx.files = files;
    }

    @Test
    void fullscreenRestoresPreviousWindowSize() {
        when(Gdx.graphics.getWidth()).thenReturn(1024);
        when(Gdx.graphics.getHeight()).thenReturn(768);
        when(Gdx.graphics.isFullscreen()).thenReturn(false, true);
        when(Gdx.input.isKeyJustPressed(Input.Keys.F11))
            .thenReturn(true);

        FullscreenToggle.update();
        verify(Gdx.graphics).setFullscreenMode(
            Gdx.graphics.getDisplayMode());

        FullscreenToggle.update();
        verify(Gdx.graphics).setWindowedMode(1024, 768);
    }

    @Test
    void existingIconIsCachedAndDisposed() {
        FileHandle file = mock(FileHandle.class);
        when(file.exists()).thenReturn(true);
        when(Gdx.files.internal(anyString())).thenReturn(file);

        try (var textures = mockConstruction(Texture.class)) {
            ItemIcons icons = new ItemIcons();
            Texture first = icons.get(new Oats(1, 30));
            assertSame(first, icons.get(new Oats(2, 30)));
            assertEquals(1, textures.constructed().size());
            verify(first).setFilter(
                Texture.TextureFilter.Nearest,
                Texture.TextureFilter.Nearest);
            icons.dispose();
            verify(first).dispose();
        }
    }

    @Test
    void missingIconUsesCachedFallback() {
        FileHandle file = mock(FileHandle.class);
        when(Gdx.files.internal(anyString())).thenReturn(file);

        try (var pixmaps = mockConstruction(Pixmap.class);
             var textures = mockConstruction(Texture.class)) {
            ItemIcons icons = new ItemIcons();
            Texture first = icons.get(new Oats(1, 30));
            assertSame(first, icons.get(new Oats(1, 30)));
            assertEquals(1, pixmaps.constructed().size());
            verify(pixmaps.constructed().get(0)).dispose();
            icons.dispose();
            verify(first).dispose();
        }
    }

    @Test
    void effectTexturesAreCachedAndReleased() {
        when(Gdx.files.internal(anyString()))
            .thenReturn(mock(FileHandle.class));

        try (var textures = mockConstruction(Texture.class)) {
            ItemIcons icons = new ItemIcons();
            Texture first = icons.getByPath("effect.png");
            assertSame(first, icons.getByPath("effect.png"));
            Texture second = icons.getByPath("other.png");
            assertNotSame(first, second);
            icons.dispose();
            verify(first).dispose();
            verify(second).dispose();
        }
    }
}
