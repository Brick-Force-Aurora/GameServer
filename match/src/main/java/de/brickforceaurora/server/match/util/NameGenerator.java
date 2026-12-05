package de.brickforceaurora.server.match.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Random;

import me.lauriichan.snowframe.SnowFrame;

public final class NameGenerator {

    private static NameGenerator instance;

    public static void init(SnowFrame<?> snowFrame) {
        new NameGenerator(snowFrame);
    }

    public static String newName() {
        return instance.generate();
    }

    public static String newName(String separator) {
        return instance.generate(separator);
    }

    private final Random random = new Random(System.currentTimeMillis());
    private final String[] nouns, adjectives;

    private NameGenerator(SnowFrame<?> snowFrame) {
        if (instance != null) {
            throw new UnsupportedOperationException();
        }
        instance = this;
        this.nouns = read(snowFrame, "jar://words/nouns.txt");
        this.adjectives = read(snowFrame, "jar://words/adjectives.txt");
    }

    private String[] read(SnowFrame<?> snowFrame, String path) {
        try (BufferedReader reader = snowFrame.resource(path).openReader(StandardCharsets.UTF_8)) {
            return reader.lines().map(str -> Character.toUpperCase(str.charAt(0)) + str.substring(1)).toArray(String[]::new);
        } catch (IOException e) {
            snowFrame.logger().error("Failed to read words from '{0}'", e, path);
            return new String[0];
        }
    }

    public String generate() {
        return adjectives[random.nextInt(adjectives.length)] + nouns[random.nextInt(nouns.length)];
    }

    public String generate(String separator) {
        return adjectives[random.nextInt(adjectives.length)] + separator + nouns[random.nextInt(nouns.length)];
    }

}
