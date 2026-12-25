package ru.nsu.sshadrin2.markdown;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

class TextTest {

    @Test
    void testPlainText() {
        Text text = new Text("Hello, world!");
        assertEquals("Hello, world!", text.toMarkdown());
        assertEquals("Hello, world!", text.toString());
    }

    @Test
    void testFormattingModifiers() {
        assertEquals("**bold**", new Text.Bold("bold").toMarkdown());
        assertEquals("*italic*", new Text.Italic("italic").toMarkdown());
        assertEquals("~~strike~~", new Text.Strikethrough("strike").toMarkdown());
        assertEquals("`code`", new Text.Code("code").toMarkdown());
    }

    @Test
    void testNestedFormatting() {
        Text nested = new Text.Bold(
                new Text.Italic(
                        new Text.Strikethrough("combo")
                )
        );
        assertEquals("***~~combo~~***", nested.toMarkdown());

        Text boldCode = new Text.Bold(new Text.Code("x = 1"));
        assertEquals("**`x = 1`**", boldCode.toMarkdown());
    }

    @Test
    void testNullHandling() {
        assertEquals("null", new Text(null).toMarkdown());
        assertEquals("**null**", new Text.Bold((String) null).toMarkdown());
        assertEquals("**null**", new Text.Bold((Text) null).toMarkdown());
        assertEquals("*null*", new Text.Italic((String) null).toMarkdown());
        assertEquals("~~null~~", new Text.Strikethrough((Text) null).toMarkdown());
        assertEquals("`null`", new Text.Code(null).toMarkdown());
    }

    @Test
    void testFactoryMethodOf() {
        Element fromString = Text.of("sample");
        assertEquals(new Text("sample"), fromString);

        Element fromNumber = Text.of(42);
        assertEquals(new Text("42"), fromNumber);

        Element fromNull = Text.of(null);
        assertEquals(new Text("null"), fromNull);

        Text existing = new Text.Bold("keep");
        assertSame(existing, Text.of(existing));
    }

    @Test
    void testEqualsAndHashCode() {
        final Text text1 = new Text("abc");
        final Text text2 = new Text("abc");
        final Text text3 = new Text("def");

        assertEquals(text1, text1);
        assertEquals(text1, text2);
        assertEquals(text1.hashCode(), text2.hashCode());
        assertNotEquals(text1, text3);
        assertNotEquals(text1, null);
        assertNotEquals(text1, "abc");

        Text bold1 = new Text.Bold("abc");
        Text bold2 = new Text.Bold(new Text("abc"));
        Text italic = new Text.Italic("abc");

        assertEquals(bold1, bold2);
        assertEquals(bold1.hashCode(), bold2.hashCode());
        assertNotEquals(bold1, italic);
        assertNotEquals(bold1, text1);

        final Text code1 = new Text.Code("x = 1");
        final Text code2 = new Text.Code("x = 1");
        final Text code3 = new Text.Code("y = 2");

        assertEquals(code1, code1);
        assertEquals(code1, code2);
        assertEquals(code1.hashCode(), code2.hashCode());
        assertNotEquals(code1, code3);
        assertNotEquals(code1, null);
        assertNotEquals(code1, text1);
        assertNotEquals(code1, "x = 1");
    }
}
