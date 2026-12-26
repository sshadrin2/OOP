package ru.nsu.sshadrin2.markdown;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class HeadingTest {

    @Test
    void testValidLevels() {
        assertEquals("# Title 1", new Heading(1, "Title 1").toMarkdown());
        assertEquals("### Title 3", new Heading(3, "Title 3").toMarkdown());
        assertEquals("###### Title 6", new Heading(6, "Title 6").toMarkdown());
    }

    @Test
    void testFormattedContent() {
        Heading boldHeading = new Heading(2, new Text.Bold("Important"));
        assertEquals("## **Important**", boldHeading.toMarkdown());

        Heading codeHeading = new Heading(2, new Text.Code("main()"));
        assertEquals("## `main()`", codeHeading.toMarkdown());
    }

    @Test
    void testInvalidLevels() {
        assertThrows(IllegalArgumentException.class, () -> new Heading(0, "Invalid"));
        assertThrows(IllegalArgumentException.class, () -> new Heading(-1, "Invalid"));
        assertThrows(IllegalArgumentException.class, () -> new Heading(7, "Invalid"));
    }

    @Test
    void testNullContent() {
        assertEquals("# null", new Heading(1, (String) null).toMarkdown());
        assertEquals("## null", new Heading(2, (Text) null).toMarkdown());
    }

    @Test
    void testEqualsAndHashCode() {
        final Heading h1 = new Heading(1, "Title");
        final Heading h2 = new Heading(1, new Text("Title"));
        final Heading h3 = new Heading(2, "Title");
        final Heading h4 = new Heading(1, "Other");

        assertEquals(h1, h1);
        assertEquals(h1, h2);
        assertEquals(h1.hashCode(), h2.hashCode());
        assertNotEquals(h1, h3);
        assertNotEquals(h1, h4);
        assertNotEquals(h1, null);
        assertNotEquals(h1, "Title");
    }
}
