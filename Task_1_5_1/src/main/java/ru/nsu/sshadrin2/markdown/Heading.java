package ru.nsu.sshadrin2.markdown;

import java.util.Objects;

/**
 * Represents a heading in Markdown (levels 1 to 6).
 */
public class Heading extends Element {

    private final int level;
    private final Text content;

    /**
     * Constructs a new heading with the specified level and Text content.
     *
     * @param level   the heading level (must be between 1 and 6 inclusive)
     * @param content the text content of the heading
     * @throws IllegalArgumentException if level is less than 1 or greater than 6
     */
    public Heading(int level, Text content) {
        if (level < 1 || level > 6) {
            throw new IllegalArgumentException(
                    "Heading level must be between 1 and 6, got: " + level);
        }
        this.level = level;
        this.content = content != null ? content : new Text("null");
    }

    /**
     * Constructs a new heading with the specified level and plain string content.
     *
     * @param level the heading level (must be between 1 and 6 inclusive)
     * @param text  the string content of the heading
     * @throws IllegalArgumentException if level is less than 1 or greater than 6
     */
    public Heading(int level, String text) {
        this(level, new Text(text));
    }

    @Override
    public String toMarkdown() {
        return "#".repeat(level) + " " + content.toMarkdown();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Heading heading = (Heading) o;
        return level == heading.level && Objects.equals(content, heading.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(level, content);
    }
}