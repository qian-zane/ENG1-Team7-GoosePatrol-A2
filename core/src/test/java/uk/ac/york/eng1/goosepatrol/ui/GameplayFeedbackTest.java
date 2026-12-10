package uk.ac.york.eng1.goosepatrol.ui;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.math.Rectangle;
import org.junit.jupiter.api.*;
import org.mockito.MockedConstruction;
import uk.ac.york.eng1.goosepatrol.item.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;

class GameplayFeedbackTest {
    private Graphics oldGraphics;
    private Input oldInput;
    private Graphics graphics;
    private Input input;
    private SpriteBatch batch;
    private BitmapFont font;
    private ItemIcons icons;
    private MockedConstruction<Pixmap> pixmaps;
    private MockedConstruction<Texture> textures;

    @BeforeEach
    void setup() {
        oldGraphics = Gdx.graphics;
        oldInput = Gdx.input;
        graphics = mock(Graphics.class);
        input = mock(Input.class);
        Gdx.graphics = graphics;
        Gdx.input = input;
        when(graphics.getWidth()).thenReturn(1280);
        when(graphics.getHeight()).thenReturn(720);
        batch = mock(SpriteBatch.class);
        font = mock(BitmapFont.class);
        icons = mock(ItemIcons.class);
        when(icons.get(any(Item.class)))
            .thenReturn(mock(Texture.class));
        pixmaps = mockConstruction(Pixmap.class);
        textures = mockConstruction(Texture.class);
    }

    @AfterEach
    void cleanup() {
        textures.close();
        pixmaps.close();
        Gdx.graphics = oldGraphics;
        Gdx.input = oldInput;
    }

    private void mouse(float x, float y) {
        doReturn(
            Math.round(x * UiScale.scale())).when(input).getX();
        doReturn(
            graphics.getHeight()
            - Math.round(y * UiScale.scale())).when(input).getY();
    }

    @Test
    void inventorySelectsSecondSlot() {
        Inventory bag = new Inventory(List.of());
        InventoryView view = new InventoryView(bag, icons);
        mouse((UiScale.width()-496)/2+70, 30);
        assertEquals(1, view.hoveredSlot());
        assertTrue(view.handleClick());
        assertEquals(1, bag.getSelectedIndex());
        view.dispose();
    }

    @Test
    void outsideInventoryDoesNotChangeSelection() {
        Inventory bag = new Inventory(List.of());
        InventoryView view = new InventoryView(bag, icons);
        mouse(0, 200);
        assertEquals(-1, view.hoveredSlot());
        assertFalse(view.handleClick());
        assertEquals(0, bag.getSelectedIndex());
        view.dispose();
    }

    @Test
    void availableItemDisplaysTooltip() {
        Inventory bag = new Inventory(List.of());
        InventoryView view = new InventoryView(bag, icons);
        mouse((UiScale.width()-496)/2+20, 30);
        view.draw(batch, font);
        verify(font).draw(eq(batch), eq("Oats  x20"),
            anyFloat(), anyFloat());
        verify(icons).get(bag.getItems().get(0));
        view.dispose();
    }

    @Test
    void depletedItemDisplaysUnavailable() {
        Inventory bag = mock(Inventory.class);
        Item oats = new Oats(0, 56);
        when(bag.getItems()).thenReturn(List.of(oats));
        InventoryView view = new InventoryView(bag, icons);
        mouse((UiScale.width()-496)/2+20, 30);
        view.draw(batch, font);
        verify(font).draw(eq(batch), eq("Unavailable"),
            anyFloat(), anyFloat(), anyFloat(),
            anyInt(), eq(true));
        view.dispose();
    }

    @Test
    void normalFeedingProgressClampsAboveOne() {
        TacticalOverlay overlay = new TacticalOverlay();
        overlay.drawFeedingProgress(batch,
            new Rectangle(10,20,40,40), 2f);
        verify(batch, times(2)).draw(any(Texture.class),
            eq(10f), eq(83f), eq(40f), eq(5f));
        overlay.dispose();
    }

    @Test
    void normalFeedingProgressClampsBelowZero() {
        TacticalOverlay overlay = new TacticalOverlay();
        overlay.drawFeedingProgress(batch,
            new Rectangle(10,20,40,40), -1f);
        verify(batch).draw(any(Texture.class),
            eq(10f), eq(83f), eq(0f), eq(5f));
        overlay.dispose();
    }

    @Test
    void bossDisplaysLabelAndHalfProgress() {
        TacticalOverlay overlay = new TacticalOverlay();
        overlay.drawBossProgress(batch,font,
            new Rectangle(10,20,60,60), 0.5f);
        verify(batch).draw(any(Texture.class),
            eq(10f), eq(103f), eq(30f), eq(6f));
        verify(font).draw(eq(batch), eq("BOSS"),
            anyFloat(), anyFloat(), eq(60f),
            anyInt(), eq(false));
        overlay.dispose();
    }

    @Test
    void radarDisplaysPlayerGeeseAndItems() {
        TacticalOverlay overlay = new TacticalOverlay();
        overlay.drawMap(batch,font,10,20,200,160,
            1600,1280,new Rectangle(100,100,32,32),
            List.of(new Rectangle(300,400,40,44)),
            List.of(new Rectangle(600,700,20,20)));
        for (String label : List.of(
                "RADAR [TAB]", "You", "Geese", "Items")) {
            verify(font).draw(eq(batch),eq(label),
                anyFloat(),anyFloat());
        }
        overlay.dispose();
    }

    @Test
    void chargeWarningDrawsEightSegmentsAndArrowhead() {
        TacticalOverlay overlay = new TacticalOverlay();
        overlay.drawChargeWarning(batch,10,20,1,0,100);
        verify(batch,times(10)).draw(any(Texture.class),
            anyFloat(),anyFloat(),anyFloat(),anyFloat(),
            anyFloat(),anyFloat(),anyFloat(),anyFloat(),
            anyFloat(),anyInt(),anyInt(),anyInt(),anyInt(),
            anyBoolean(),anyBoolean());
        overlay.dispose();
    }

    @Test
    void successfulItemFeedbackExpires() {
        ItemUseEffects effects = new ItemUseEffects(icons);
        Item oats = new Oats(1,56);
        effects.add(new ItemInput.UseFeedback(
            oats,100,100,true));
        effects.draw(batch);
        effects.drawStatus(batch,font,10,20);
        verify(font).draw(batch,"Oats used!",10f,20f);
        verify(icons).get(oats);

        clearInvocations(font,batch);
        effects.update(1.2f);
        effects.draw(batch);
        effects.drawStatus(batch,font,10,20);
        verifyNoInteractions(font,batch);
        effects.dispose();
    }

    @Test
    void failedItemUseDisplaysFailureWithoutIcon() {
        ItemUseEffects effects = new ItemUseEffects(icons);
        Item oats = new Oats(1,56);
        effects.add(new ItemInput.UseFeedback(
            oats,100,100,false));
        effects.draw(batch);
        effects.drawStatus(batch,font,10,20);
        verify(font).draw(batch,"Oats not used",10f,20f);
        verifyNoInteractions(icons);
        effects.dispose();
    }

    @Test
    void nullFeedbackProducesNoAnimation() {
        ItemUseEffects effects = new ItemUseEffects(icons);
        effects.add(null);
        effects.add(new ItemInput.UseFeedback(
            null,0,0,false));
        effects.update(0.5f);
        effects.draw(batch);
        effects.drawStatus(batch,font,10,20);
        verifyNoInteractions(batch,font,icons);
        effects.dispose();
    }

    @Test
    void breadUsesSixteenParticles() {
        ItemUseEffects effects = new ItemUseEffects(icons);
        Item bread = new Bread(1,130);
        effects.add(new ItemInput.UseFeedback(
            bread,100,100,true));
        effects.draw(batch);
        verify(batch,times(16)).draw(any(Texture.class),
            anyFloat(),anyFloat(),eq(4f),eq(4f));
        effects.dispose();
    }

    @Test
    void goldenCornUsesTwelveParticles() {
        ItemUseEffects effects = new ItemUseEffects(icons);
        Item corn = new GoldenCorn(1);
        effects.add(new ItemInput.UseFeedback(
            corn,100,100,true));
        effects.draw(batch);
        verify(batch,times(12)).draw(any(Texture.class),
            anyFloat(),anyFloat(),eq(4f),eq(4f));
        effects.dispose();
    }
}
