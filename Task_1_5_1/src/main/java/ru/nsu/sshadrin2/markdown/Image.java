package ru.nsu.sshadrin2.markdown;

import java.util.Objects;

/**
 * Represents an image in Markdown.
 */
public class Image extends Element {

    private final String altText;
    private final String url;

    /**
     * Constructs a new image element.
     *
     * @param altText the alternative text description for the image
     * @param url     the image source URL
     */
    public Image(String altText, String url) {
        this.altText = String.valueOf(altText);
        this.url = String.valueOf(url);
    }

    @Override
    public String toMarkdown() {
        return "![" + altText + "](" + url + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Image image = (Image) o;
        return Objects.equals(altText, image.altText) && Objects.equals(url, image.url);
    }

    @Override
    public int hashCode() {
        return Objects.hash(altText, url);
    }
}