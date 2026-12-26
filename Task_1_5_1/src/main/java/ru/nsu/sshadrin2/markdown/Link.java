package ru.nsu.sshadrin2.markdown;

import java.util.Objects;

/**
 * Represents a hyperlink in Markdown.
 */
public class Link extends Text {

    private final Text text;
    private final String url;

    /**
     * Constructs a new hyperlink with formatted Text as its label.
     *
     * @param text the link label
     * @param url  the target URL
     */
    public Link(Text text, String url) {
        this.text = text != null ? text : new Text("null");
        this.url = String.valueOf(url);
    }

    /**
     * Constructs a new hyperlink with a plain string as its label.
     *
     * @param text the link label string
     * @param url  the target URL
     */
    public Link(String text, String url) {
        this(new Text(text), url);
    }

    @Override
    public String toMarkdown() {
        return "[" + text.toMarkdown() + "](" + url + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Link link = (Link) o;
        return Objects.equals(text, link.text) && Objects.equals(url, link.url);
    }

    @Override
    public int hashCode() {
        return Objects.hash(text, url);
    }
}
