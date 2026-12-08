package uk.ac.york.eng1.goosepatrol.leaderboard;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * A2: Maintains the five highest scores in memory.
 * Equal scores retain their original submission order.
 */
public final class Leaderboard {

    public static final int CAPACITY = 5;

    private final List<LeaderboardEntry> entries =
            new ArrayList<>();


    private Runnable onChanged = () -> {};

    void setOnChanged(Runnable listener) {
        onChanged = java.util.Objects.requireNonNull(listener);
    }

    public boolean submit(String name, int score) {
        LeaderboardEntry entry =
                new LeaderboardEntry(name, score);

        if (!qualifies(score)) {
            return false;
        }

        var previousEntries = List.copyOf(entries);
        entries.add(entry);
        entries.sort(Comparator.comparingInt(
                LeaderboardEntry::score).reversed());

        if (entries.size() > CAPACITY) {
            entries.remove(entries.size() - 1);
        }

        try {
            onChanged.run();
        } catch (RuntimeException failure) {
            entries.clear();
            entries.addAll(previousEntries);
            throw new IllegalStateException(
                    "Could not save leaderboard. Please try again.",
                    failure);
        }
        return true;
    }

    public boolean qualifies(int score) {
        if (score < 0) {
            return false;
        }

        return entries.size() < CAPACITY
                || score > entries.get(
                        entries.size() - 1).score();
    }

    public List<LeaderboardEntry> getEntries() {
        return List.copyOf(entries);
    }
}
