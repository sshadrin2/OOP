package ru.nsu.sshadrin2.markdown;

/**
 * Base abstract class representing a generic Markdown element.
 */
public abstract class Element {

    /**
     * Serializes the current element into a Markdown-formatted string.
     *
     * @return a string representation of the element in Markdown syntax
     */
    public abstract String toMarkdown();

    /**
     * Returns the Markdown representation of the element.
     *
     * @return Markdown-formatted string
     */
    @Override
    public String toString() {
        return toMarkdown();
    }

    @Override
    public abstract boolean equals(Object obj);

    @Override
    public abstract int hashCode();

}