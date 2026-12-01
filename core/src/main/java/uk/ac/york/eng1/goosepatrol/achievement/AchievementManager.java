package uk.ac.york.eng1.goosepatrol.achievement;

import uk.ac.york.eng1.goosepatrol.score.RoundStats;
import java.util.EnumSet;
import java.util.Set;

/** A2: evaluates achievements independently of rendering. */
public final class AchievementManager {

    public Set<Achievement> evaluate(
            RoundStats stats,
            int totalEvents,
            int geeseRemaining) {

        if (totalEvents < 0 || geeseRemaining < 0) {
            throw new IllegalArgumentException(
                    "Invalid achievement statistics");
        }

        EnumSet<Achievement> unlocked =
                EnumSet.noneOf(Achievement.class);

        if (totalEvents > 0
                && stats.eventsTriggered() == totalEvents) {
            unlocked.add(Achievement.EVENT_EXPLORER);
        }

        if (!stats.won() && geeseRemaining == 1) {
            unlocked.add(Achievement.SO_CLOSE);
        }

        if (stats.won() && stats.remainingSeconds() >= 180) {
            unlocked.add(Achievement.SPEED_RUNNER);
        }

        return Set.copyOf(unlocked);
    }

    public int calculateBonus(Set<Achievement> achievements) {
        return achievements.stream()
                .mapToInt(Achievement::getBonus)
                .sum();
    }
}
