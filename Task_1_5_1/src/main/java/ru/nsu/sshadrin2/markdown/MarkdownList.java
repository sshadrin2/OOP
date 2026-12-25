package ru.nsu.sshadrin2.markdown;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents an ordered or unordered list in Markdown.
 */
public class MarkdownList extends Element {

    private final boolean ordered;
    private final List<Element> items;

    private MarkdownList(Builder builder) {
        this.ordered = builder.ordered;
        this.items = List.copyOf(builder.items);
    }

    @Override
    public String toMarkdown() {
        if (items.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < items.size(); i++) {
            String prefix = ordered ? (i + 1) + ". " : "- ";
            String rendered = items.get(i).toMarkdown();
            String[] lines = rendered.split("\\R", -1);

            sb.append(prefix).append(lines[0]);
            for (int j = 1; j < lines.length; j++) {
                sb.append("\n    ").append(lines[j]);
            }

            if (i < items.size() - 1) {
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
        MarkdownList that = (MarkdownList) o;
        return ordered == that.ordered && Objects.equals(items, that.items);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ordered, items);
    }

    /**
     * Builder for constructing immutable MarkdownList instances.
     */
    public static class Builder {

        private boolean ordered = false;
        private final List<Element> items = new ArrayList<>();

        /**
         * Sets whether the list should be ordered (numbered) or unordered (bulleted).
         *
         * @param ordered true for numbered list, false for bulleted list
         * @return this builder instance
         */
        public Builder ordered(boolean ordered) {
            this.ordered = ordered;
            return this;
        }

        /**
         * Adds a single item to the list.
         * Non-Element objects are automatically wrapped into a plain Text element.
         *
         * @param item the item to add
         * @return this builder instance
         */
        public Builder addItem(Object item) {
            this.items.add(Text.of(item));
            return this;
        }

        /**
         * Builds and returns a new MarkdownList instance.
         *
         * @return constructed MarkdownList
         */
        public MarkdownList build() {
            return new MarkdownList(this);
        }
    }
}