package ru.nsu.sshadrin2.markdown;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Class to view markdown.
 */
public class Main {

    /**
     * Program entry point.
     * Generates a .md file with some contents.
     *
     * @param args command line arguments
     * @throws IOException if output methods mess up
     */
    public static void main(String[] args) throws IOException {
        Element h1 = new Heading(1, "Laboratory Work: Markdown Generator");
        Element h2 = new Heading(2, new Text.Code("Task_1_5_1"));
        Element h3 = new Heading(3, new Text.Italic("Basic Element Examples"));

        Text plain = new Text("Plain text");
        Text bold = new Text.Bold("Bold text");
        Text italic = new Text.Italic("Italic text");
        Text strike = new Text.Strikethrough("Strikethrough text");
        Text code = new Text.Code("System.out.println()");
        Text combo = new Text.Bold(new Text.Italic(new Text.Strikethrough("All combined")));
        Text boldCode = new Text.Bold(new Text.Code("final int x = 10"));

        Link simpleLink = new Link("GitHub", "https://github.com");
        Link boldLink = new Link(new Text.Bold("Important link"), "https://nsu.ru");
        Text wrappedBoldLink = new Text.Bold(new Link("Bold outside", "https://nsu.ru"));
        Image image = new Image("cat gif", "https://media1.tenor.com/m/y6Bn-sIeqZUAAAAd/hi-cat-discord-wave-hiii.gif");


        CodeBlock javaBlock = new CodeBlock.Builder()
                .withLanguage("java")
                .addLine("public class Hello {")
                .addLine("    public static void main(String[] args) {")
                .addLine("        System.out.println(\"Hello, Markdown!\");")
                .addLine("    }")
                .addLine("}")
                .build();

        CodeBlock plainCodeBlock = new CodeBlock.Builder()
                .addLines("gradle test", "gradle javadoc")
                .build();

        Quote innerQuote = new Quote.Builder()
                .addLine("Nested quote line")
                .addLine(new Text.Italic("Italic inside nested quote"))
                .build();

        Quote outerQuote = new Quote.Builder()
                .addLine("First line of quote")
                .addLine(new Text.Bold("Bold text inside quote"))
                .addLine(innerQuote)
                .addLine(new Link("Quote with link", "https://nsu.ru"))
                .build();

        MarkdownList unorderedList = new MarkdownList.Builder()
                .addItem("First bullet item")
                .addItem(new Text.Bold("Second bold bullet item"))
                .addItem(new Link("Link in list", "https://github.com"))
                .build();

        MarkdownList orderedList = new MarkdownList.Builder()
                .ordered(true)
                .addItem("Step one")
                .addItem("Step two")
                .addItem(new Text.Code("Step three with code"))
                .build();

        TaskList taskList = new TaskList.Builder()
                .addCompleted("Implement Element hierarchy")
                .addCompleted("Write unit tests")
                .addUncompleted(new Text.Bold("Review generated output.md"))
                .build();

        Table.Builder tableBuilder = new Table.Builder()
                .withAlignments(Table.ALIGN_RIGHT, Table.ALIGN_LEFT)
                .withRowLimit(8)
                .addRow("Index", "Random");
        for (int i = 1; i <= 5; i++) {
            final var value = (int) (Math.random() * 10);
            if (value > 5) {
                tableBuilder.addRow(i, new Text.Bold(String.valueOf(value)));
            } else {
                tableBuilder.addRow(i, (int) (Math.random() * 10));
            }
        }
        Table randomTable = tableBuilder.build();

        Table alignedTable = new Table.Builder()
                .withAlignments(Table.ALIGN_LEFT, Table.ALIGN_CENTER, Table.ALIGN_RIGHT)
                .addRow("Left", "Center", "Right")
                .addRow("Item A", new Text.Italic("Middle"), 100)
                .addRow("Item B", new Text.Bold("Center"), 2500)
                .build();

        Text nullText = new Text(null);
        Element numberElement = Text.of(12345);
        Element nullElement = Text.of(null);

        List<String> lines = List.of(
                h1.toMarkdown(),
                "",
                h2.toMarkdown(),
                "",
                h3.toMarkdown(),
                "",
                plain.toMarkdown() + "  ",
                bold.toMarkdown() + "  ",
                italic.toMarkdown() + "  ",
                strike.toMarkdown() + "  ",
                code.toMarkdown() + "  ",
                combo.toMarkdown() + "  ",
                boldCode.toMarkdown(),
                "",
                simpleLink.toMarkdown() + "  ",
                boldLink.toMarkdown() + "  ",
                wrappedBoldLink.toMarkdown() + "  ",
                image.toMarkdown(),
                "",
                javaBlock.toMarkdown(),
                "",
                plainCodeBlock.toMarkdown(),
                "",
                outerQuote.toMarkdown(),
                "",
                unorderedList.toMarkdown(),
                "",
                orderedList.toMarkdown(),
                "",
                taskList.toMarkdown(),
                "",
                randomTable.toMarkdown(),
                "",
                alignedTable.toMarkdown(),
                "",
                "Text(null): " + nullText.toMarkdown() + "  ",
                "Text.of(12345): " + numberElement.toMarkdown() + "  ",
                "Text.of(null): " + nullElement.toMarkdown()
        );

        Files.writeString(Path.of("output.md"), String.join(System.lineSeparator(), lines));
    }
}
