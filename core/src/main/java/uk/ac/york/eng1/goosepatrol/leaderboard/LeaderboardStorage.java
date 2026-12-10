// A2: New source file introduced during Assessment 2.
package uk.ac.york.eng1.goosepatrol.leaderboard;

import com.badlogic.gdx.Preferences;
import uk.ac.york.eng1.goosepatrol.core.Difficulty;

/**
 * Stores only player-selected nicknames and scores locally.
 * Each difficulty has its own five ranking positions.
 */
public final class LeaderboardStorage {

    public static final String STORE_NAME =
            "goose-patrol-leaderboards-v1";

    private final Preferences preferences;

    public LeaderboardStorage(Preferences preferences) {
        this.preferences =
                java.util.Objects.requireNonNull(preferences);
    }

    private String key(Difficulty difficulty, int index) {
        return difficulty.name() + "." + index;
    }

    /** Restores valid entries, ignoring malformed records. */
    public void load(Difficulty difficulty, Leaderboard board) {
        for (int i = 0; i < Leaderboard.CAPACITY; i++) {
            String key = key(difficulty, i);
            try {
                String name = preferences.getString(
                        key + ".name", "");
                int score = preferences.getInteger(
                        key + ".score", -1);
                if (name.chars().anyMatch(Character::isISOControl)) {
                    continue;
                }
                board.submit(name, score);
            } catch (RuntimeException invalidEntry) {
                // A malformed entry must not prevent startup.
            }
        }
    }

    /** Saves the current ranking immediately. */
    public void save(Difficulty difficulty, Leaderboard board) {
        var entries = board.getEntries();

        for (int i = 0; i < Leaderboard.CAPACITY; i++) {
            String key = key(difficulty, i);

            if (i < entries.size()) {
                var entry = entries.get(i);
                preferences.putString(key + ".name", entry.name());
                preferences.putInteger(key + ".score", entry.score());
            } else {
                preferences.remove(key + ".name");
                preferences.remove(key + ".score");
            }
        }
        preferences.flush();
    }
}
