package uk.ac.york.eng1.goosepatrol.hidden_event;

import java.util.List;
import java.time.Instant;
import java.lang.reflect.Field;
import org.junit.jupiter.api.Test;
import uk.ac.york.eng1.goosepatrol.geese.Geese;
import uk.ac.york.eng1.goosepatrol.item.*;
import uk.ac.york.eng1.goosepatrol.audio.GameAudio;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LegacyEventCoverageTest {
    private Field field(String name) throws Exception {
        Field f = HEGooseSpeed.class.getDeclaredField(name);
        f.setAccessible(true);
        return f;
    }

    @Test
    void speedEventBoostsAndRestoresEveryGoose() throws Exception {
        Geese a = mock(Geese.class);
        Geese b = mock(Geese.class);
        List<Geese> geese = List.of(a, b);

        try (var audio = mockStatic(GameAudio.class)) {
            HEGooseSpeed event = new HEGooseSpeed(10, 20);
            event.trigger(geese);
            assertTrue(event.getIsActivated());
            verify(a).SetGooseSpeed(1.3f);
            verify(b).SetGooseSpeed(1.3f);

            assertSame(geese, event.checkActive(geese));
            verify(a, never()).ResetGooseSpeed();

            field("activationTime").setLong(event, 0L);
            assertSame(geese, event.checkActive(geese));
            event.checkActive(geese);
            verify(a, times(1)).ResetGooseSpeed();
            verify(b, times(1)).ResetGooseSpeed();
        }
    }

    @Test
    void pauseAndResumePreserveRemainingDuration() throws Exception {
        try (var audio = mockStatic(GameAudio.class)) {
            HEGooseSpeed event = new HEGooseSpeed(10, 20);
            event.onPause();
            event.onResume();

            event.trigger(List.of(mock(Geese.class)));
            event.onPause();
            assertTrue(field("isPaused").getBoolean(event));
            long remaining =
                field("remainingWhenPaused").getLong(event);
            assertTrue(remaining > 0 && remaining <= 10);

            event.onPause();
            assertEquals(remaining,
                field("remainingWhenPaused").getLong(event));

            long before = Instant.now().getEpochSecond();
            event.onResume();
            assertFalse(field("isPaused").getBoolean(event));
            assertEquals(0L,
                field("remainingWhenPaused").getLong(event));
            assertTrue(field("activationTime").getLong(event)
                >= before + remaining);
            event.onResume();

            field("activationTime").setLong(event, 0L);
            event.onPause();
            assertFalse(field("isPaused").getBoolean(event));
        }
    }

    @Test
    void itemEventAddsBothFoodTypes() {
        Inventory bag = mock(Inventory.class);
        try (var audio = mockStatic(GameAudio.class)) {
            HEItems event = new HEItems(10, 20);
            event.trigger(bag);
            assertTrue(event.getIsActivated());
            verify(bag).addItem(isA(Bread.class));
            verify(bag).addItem(isA(Oats.class));
        }
    }
}
