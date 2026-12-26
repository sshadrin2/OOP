package ru.nsu.sshadrin2.markdown;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a fenced code block in Markdown.
 */
public class CodeBlock extends Element {

    private final String language;
    private final List<String> lines;

    private CodeBlock(Builder builder) {
        this.language = builder.language;
        this.lines = List.copyOf(builder.lines);
    }

    @Override
    public String toMarkdown() {
        StringBuilder sb = new StringBuilder();
        sb.append("```").append(language).append("\n");
        for (String line : lines) {
            sb.append(line).append("\n");
        }
        sb.append("```");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CodeBlock codeBlock = (CodeBlock) o;
        return Objects.equals(language, codeBlock.language)
                && Objects.equals(lines, codeBlock.lines);
    }

    @Override
    public int hashCode() {
        return Objects.hash(language, lines);
    }

    /**
     * Builder for constructing immutable CodeBlock instances.
     */
    public static class Builder {

        private String language = "";
        private final List<String> lines = new ArrayList<>();

        /**
         * Sets the programming language identifier for syntax highlighting.
         *
         * @param language the language name (if null, defaults to empty string)
         * @return this builder instance
         */
        public Builder withLanguage(String language) {
            this.language = language != null ? language : "";
            return this;
        }

        /**
         * Appends a single line of code to the block.
         *
         * @param line the line of code (if null, converted to "null")
         * @return this builder instance
         */
        public Builder addLine(String line) {
            this.lines.add(String.valueOf(line));
            return this;
        }

        /**
         * Appends multiple lines of code to the block.
         *
         * @param lines the lines of code to add
         * @return this builder instance
         */
        public Builder addLines(String... lines) {
            if (lines != null) {
                for (String line : lines) {
                    addLine(line);
                }
            }
            return this;
        }

        /**
         * Builds and returns a new CodeBlock instance.
         *
         * @return constructed CodeBlock
         */
        public CodeBlock build() {
            return new CodeBlock(this);
        }
    }
}