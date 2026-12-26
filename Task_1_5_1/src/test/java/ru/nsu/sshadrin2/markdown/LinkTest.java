package ru.nsu.sshadrin2.markdown;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

class LinkTest {

    @Test
    void testPlainAndFormattedLink() {
        Link simple = new Link("GitHub", "https://github.com");
        assertEquals("[GitHub](https://github.com)", simple.toMarkdown());

        Link boldInside = new Link(new Text.Bold("Docs"), "https://example.com");
        assertEquals("[**Docs**](https://example.com)", boldInside.toMarkdown());

        Text boldOutside = new Text.Bold(new Link("Docs", "https://example.com"));
        assertEquals("**[Docs](https://example.com)**", boldOutside.toMarkdown());
    }

    @Test
    void testNullHandling() {
        assertEquals("[null](https://example.com)", new Link((String) null, "https://example.com").toMarkdown());
        assertEquals("[null](null)", new Link((Text) null, null).toMarkdown());
    }

    @Test
    void testEqualsAndHashCode() {
        final Link l1 = new Link("Site", "https://example.com");
        final Link l2 = new Link(new Text("Site"), "https://example.com");
        final Link l3 = new Link("Other", "https://example.com");
        final Link l4 = new Link("Site", "https://other.com");

        assertEquals(l1, l1);
        assertEquals(l1, l2);
        assertEquals(l1.hashCode(), l2.hashCode());
        assertNotEquals(l1, l3);
        assertNotEquals(l1, l4);
        assertNotEquals(l1, null);
        assertNotEquals(l1, "[Site](https://example.com)");
    }
}
