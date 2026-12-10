package uk.ac.york.eng1.goosepatrol.hidden_event;

import java.util.Random;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PersistentWeatherTest {

    private PersistentWeather weather() {
        var weather = new PersistentWeather(new Random(42));
        weather.initialise(2048f,1536f);
        return weather;
    }

    @Test
    void noCloudAtRoundStart() {
        assertTrue(weather().clouds().isEmpty());
    }

    @Test
    void firstThirtySecondsRemainClear() {
        var weather = weather();

        for (int i=0;i<299;i++) {
            weather.update(0.1f);
            assertTrue(weather.clouds().isEmpty());
        }
    }

    @Test
    void cloudAppearsWithinFirstMinute() {
        var weather = weather();
        boolean appeared = false;

        for (int i=0;i<601;i++) {
            weather.update(0.1f);

            if (!weather.clouds().isEmpty()) {
                appeared = true;
                break;
            }
        }

        assertTrue(appeared);
    }

    @Test
    void cloudMovesDuringActiveTime() {
        var weather = weather();

        while (weather.clouds().isEmpty())
            weather.update(0.1f);

        var before = weather.clouds().get(0);
        weather.update(0.5f);
        var after = weather.clouds().get(0);

        assertNotEquals(before,after);
    }

    @Test
    void zeroDeltaFreezesWeather() {
        var weather = weather();

        while (weather.clouds().isEmpty())
            weather.update(0.1f);

        var before = weather.clouds();
        weather.update(0f);

        assertEquals(before,weather.clouds());
    }

    @Test
    void cloudEventuallyDisappears() {
        var weather = weather();

        while (weather.clouds().isEmpty())
            weather.update(0.1f);

        boolean disappeared = false;

        for (int i=0;i<260;i++) {
            weather.update(0.1f);

            if (weather.clouds().isEmpty()) {
                disappeared = true;
                break;
            }
        }

        assertTrue(disappeared);
    }

    @Test
    void repeatedWeatherStaysWithinMap() {
        var weather = weather();
        int appearances = 0;
        boolean previouslyActive = false;

        for (int i=0;i<18000;i++) {
            weather.update(0.1f);
            var clouds = weather.clouds();

            assertTrue(clouds.size() <= 1);

            if (!clouds.isEmpty()) {
                var cloud = clouds.get(0);

                assertTrue(cloud.x() >= 120f);
                assertTrue(cloud.x() <= 1928f);
                assertTrue(cloud.y() >= 120f);
                assertTrue(cloud.y() <= 1416f);

                if (!previouslyActive)
                    appearances++;
            }

            previouslyActive = !clouds.isEmpty();
        }

        assertTrue(appearances > 1);
    }

    @Test
    void rejectsInvalidTime() {
        var weather = weather();

        assertThrows(IllegalArgumentException.class,
                () -> weather.update(-1f));

        assertThrows(IllegalArgumentException.class,
                () -> weather.update(Float.NaN));
    }

    @Test
    void newRoundResetsWeather() {
        var weather = weather();

        while (weather.clouds().isEmpty())
            weather.update(0.1f);

        weather.initialise(2048f,1536f);

        assertTrue(weather.clouds().isEmpty());
    }
}
