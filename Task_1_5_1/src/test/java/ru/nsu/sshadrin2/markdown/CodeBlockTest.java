package ru.nsu.sshadrin2.markdown;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

class CodeBlockTest {

    @Test
    void testCodeBlockWithLanguage() {
        CodeBlock block = new CodeBlock.Builder()
                .withLanguage("java")
                .addLine("public class Main {")
                .addLine("    public static void main(String[] args) {}")
                .addLine("}")
                .build();

        String expected = String.join("\n",
                "```java",
                "public class Main {",
                "    public static void main(String[] args) {}",
                "}",
                "```"
        );
        assertEquals(expected, block.toMarkdown());
    }

    @Test
    void testCodeBlockWithoutLanguageAndAddLines() {
        CodeBlock block = new CodeBlock.Builder()
                .addLines("echo Hello", "ls -la")
                .build();

        String expected = String.join("\n",
                "```",
                "echo Hello",
                "ls -la",
                "```"
        );
        assertEquals(expected, block.toMarkdown());
    }

    @Test
    void testEmptyAndNullHandling() {
        CodeBlock emptyBlock = new CodeBlock.Builder()
                .withLanguage(null)
                .addLines((String[]) null)
                .build();
        assertEquals("```\n```", emptyBlock.toMarkdown());

        CodeBlock nullLineBlock = new CodeBlock.Builder()
                .addLine(null)
                .build();
        assertEquals("```\nnull\n```", nullLineBlock.toMarkdown());
    }

    @Test
    void testEqualsAndHashCode() {
        final CodeBlock b1 = new CodeBlock.Builder().
                withLanguage("python").addLine("print(1)").build();
        final CodeBlock b2 = new CodeBlock.Builder().
                withLanguage("python").addLine("print(1)").build();
        final CodeBlock b3 = new CodeBlock.Builder().
                withLanguage("java").addLine("print(1)").build();
        final CodeBlock b4 = new CodeBlock.Builder().
                withLanguage("python").addLine("print(2)").build();

        assertEquals(b1, b1);
        assertEquals(b1, b2);
        assertEquals(b1.hashCode(), b2.hashCode());
        assertNotEquals(b1, b3);
        assertNotEquals(b1, b4);
        assertNotEquals(b1, null);
        assertNotEquals(b1, "```python\nprint(1)\n```");
    }
}
