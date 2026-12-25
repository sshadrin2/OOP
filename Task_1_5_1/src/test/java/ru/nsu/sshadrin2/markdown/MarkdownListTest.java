package ru.nsu.sshadrin2.markdown;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

class MarkdownListTest {

    @Test
    void testUnorderedList() {
        MarkdownList list = new MarkdownList.Builder()
                .addItem("First item")
                .addItem(new Text.Bold("Second item"))
                .addItem(3)
                .build();

        String expected = String.join("\n",
                "- First item",
                "- **Second item**",
                "- 3"
        );
        assertEquals(expected, list.toMarkdown());
    }

    @Test
    void testOrderedList() {
        MarkdownList list = new MarkdownList.Builder()
                .ordered(true)
                .addItem("Step one")
                .addItem("Step two")
                .addItem("Step three")
                .build();

        String expected = String.join("\n",
                "1. Step one",
                "2. Step two",
                "3. Step three"
        );
        assertEquals(expected, list.toMarkdown());
    }

    @Test
    void testMultilineItemIndentation() {
        Quote nestedQuote = new Quote.Builder()
                .addLine("Quote line 1")
                .addLine("Quote line 2")
                .build();

        MarkdownList list = new MarkdownList.Builder()
                .addItem(nestedQuote)
                .addItem("Normal item")
                .build();

        String expected = String.join("\n",
                "- > Quote line 1",
                "    > Quote line 2",
                "- Normal item"
        );
        assertEquals(expected, list.toMarkdown());
    }

    @Test
    void testEmptyAndNullHandling() {
        MarkdownList empty = new MarkdownList.Builder().build();
        assertEquals("", empty.toMarkdown());

        MarkdownList withNull = new MarkdownList.Builder().addItem(null).build();
        assertEquals("- null", withNull.toMarkdown());
    }

    @Test
    void testEqualsAndHashCode() {
        final MarkdownList l1 = new MarkdownList.Builder().ordered(true).addItem("A").build();
        final MarkdownList l2 = new MarkdownList
                .Builder().ordered(true).addItem(new Text("A")).build();
        final MarkdownList l3 = new MarkdownList.Builder().ordered(false).addItem("A").build();
        final MarkdownList l4 = new MarkdownList.Builder().ordered(true).addItem("B").build();

        assertEquals(l1, l1);
        assertEquals(l1, l2);
        assertEquals(l1.hashCode(), l2.hashCode());
        assertNotEquals(l1, l3);
        assertNotEquals(l1, l4);
        assertNotEquals(l1, null);
        assertNotEquals(l1, "1. A");
    }
}
