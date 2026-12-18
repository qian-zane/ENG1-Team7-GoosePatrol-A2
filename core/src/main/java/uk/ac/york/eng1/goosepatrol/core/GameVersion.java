// A2: New source file introduced during Assessment 2.
package uk.ac.york.eng1.goosepatrol.core;

import java.io.InputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/** Reads the version generated from the Gradle project configuration. */
public final class GameVersion {
    private GameVersion() {}

    public static final String VERSION = load();

    private static String load() {
        try (InputStream input = GameVersion.class.getResourceAsStream(
                "/goose-patrol-version.txt")) {
            return input == null ? "development"
                    : new String(input.readAllBytes(),
                            StandardCharsets.UTF_8).trim();
        } catch (IOException e) {
            return "development";
        }
    }
}
