package ru.nsu.sshadrin2.markdown;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

class QuoteTest {

    @Test
    void testSimpleAndFormattedQuote() {
        Quote quote = new Quote.Builder()
                .addLine("First line")
                .addLine(new Text.Bold("Second bold line"))
                .addLine(42)
                .build();

        String expected = String.join("\n",
                "> First line",
                "> **Second bold line**",
                "> 42"
        );
        assertEquals(expected, quote.toMarkdown());
    }

    @Test
    void testNestedQuote() {
        Quote inner = new Quote.Builder()
                .addLine("Inner line 1")
                .addLine("Inner line 2")
                .build();

        Quote outer = new Quote.Builder()
                .addLine("Outer start")
                .addLine(inner)
                .addLine("Outer end")
                .build();

        String expected = String.join("\n",
                "> Outer start",
                "> > Inner line 1",
                "> > Inner line 2",
                "> Outer end"
        );
        assertEquals(expected, outer.toMarkdown());
    }

    @Test
    void testEmptyAndNullHandling() {
        Quote empty = new Quote.Builder().build();
        assertEquals(">", empty.toMarkdown());

        Quote withNull = new Quote.Builder().addLine(null).build();
        assertEquals("> null", withNull.toMarkdown());
    }

    @Test
    void testEqualsAndHashCode() {
        final Quote q1 = new Quote.Builder().addLine("Line").build();
        final Quote q2 = new Quote.Builder().addLine(new Text("Line")).build();
        final Quote q3 = new Quote.Builder().addLine("Other").build();

        assertEquals(q1, q1);
        assertEquals(q1, q2);
        assertEquals(q1.hashCode(), q2.hashCode());
        assertNotEquals(q1, q3);
        assertNotEquals(q1, null);
        assertNotEquals(q1, "> Line");
    }
}
