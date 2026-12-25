package ru.nsu.sshadrin2.markdown;


import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a blockquote in Markdown.
 */
public class Quote extends Element {

    private final List<Element> elements;

    private Quote(Builder builder) {
        this.elements = List.copyOf(builder.elements);
    }

    @Override
    public String toMarkdown() {
        if (elements.isEmpty()) {
            return ">";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < elements.size(); i++) {
            String rendered = elements.get(i).toMarkdown();
            String[] splitLines = rendered.split("\\R", -1);
            for (int j = 0; j < splitLines.length; j++) {
                sb.append("> ").append(splitLines[j]);
                if (j < splitLines.length - 1) {
                    sb.append("\n");
                }
            }
            if (i < elements.size() - 1) {
                sb.append("\n");
            }
        }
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
        Quote quote = (Quote) o;
        return Objects.equals(elements, quote.elements);
    }

    @Override
    public int hashCode() {
        return Objects.hash(elements);
    }

    /**
     * Builder for constructing immutable Quote instances.
     */
    public static class Builder {

        private final List<Element> elements = new ArrayList<>();

        /**
         * Adds a line or nested element to the quote.
         * Non-Element objects are automatically wrapped into a plain Text element.
         *
         * @param item the element, string, or object to add
         * @return this builder instance
         */
        public Builder addLine(Object item) {
            this.elements.add(Text.of(item));
            return this;
        }

        /**
         * Builds and returns a new Quote instance.
         *
         * @return constructed Quote
         */
        public Quote build() {
            return new Quote(this);
        }
    }
}