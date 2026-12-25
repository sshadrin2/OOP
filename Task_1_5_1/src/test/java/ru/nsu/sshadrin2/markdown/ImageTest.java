package ru.nsu.sshadrin2.markdown;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

class ImageTest {

    @Test
    void testImageSerialization() {
        Image img = new Image("Logo", "https://example.com");
        assertEquals("![Logo](https://example.com)", img.toMarkdown());
    }

    @Test
    void testNullHandling() {
        Image img = new Image(null, null);
        assertEquals("![null](null)", img.toMarkdown());
    }

    @Test
    void testEqualsAndHashCode() {
        final Image img1 = new Image("Alt", "url1");
        final Image img2 = new Image("Alt", "url1");
        final Image img3 = new Image("Other", "url1");
        final Image img4 = new Image("Alt", "url2");

        assertEquals(img1, img1);
        assertEquals(img1, img2);
        assertEquals(img1.hashCode(), img2.hashCode());
        assertNotEquals(img1, img3);
        assertNotEquals(img1, img4);
        assertNotEquals(img1, null);
        assertNotEquals(img1, new Link("Alt", "url1"));
    }
}