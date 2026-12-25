package ru.nsu.sshadrin2.markdown;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Class to show markdown building correctness
 */
public class Main {

    /**
     * Program entry point.
     * Generates a .md file with some contents.
     *
     * @throws IOException if output methods mess up
     */
    public static void main() throws IOException {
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
        Image image = new Image("NSU Logo", "https://www.nsu.ru/local/templates/nsu_ru/images/NSU_Russian_logo_Blue.svg");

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
                "Text(null): " + nullText.toMarkdown() + "  ",
                "Text.of(12345): " + numberElement.toMarkdown() + "  ",
                "Text.of(null): " + nullElement.toMarkdown()
        );

        Files.writeString(Path.of("output.md"), String.join(System.lineSeparator(), lines));
    }
}