package ru.nsu.sshadrin2.markdown;

import java.util.Objects;

/**
 * Represents plain text in Markdown and acts as a container for inline
 * text formatting modifiers (Bold, Italic, Strikethrough, and Code).
 */
public class Text extends Element {

    private final String text;

    /**
     * Constructs a new plain text element.
     *
     * @param text the string content of the text element
     */
    public Text(String text) {
        this.text = String.valueOf(text);
    }

    protected Text() {
        this.text = "";
    }

    /**
     * Converts an object into an Element.
     * Object is converted into a string and wrapped in a plain Text element.
     *
     * @param obj the object to convert
     * @return an Element representing the given object
     */
    public static Element of(Object obj) {
        if (obj instanceof Element) {
            return (Element) obj;
        }
        return new Text(String.valueOf(obj));
    }

    @Override
    public String toMarkdown() {
        return text;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Text other = (Text) o;
        return Objects.equals(text, other.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(text);
    }

    /**
     * Base helper class for inline formatting wrappers.
     */
    private abstract static class FormattedText extends Text {

        protected final Text content;
        private final String wrapper;

        protected FormattedText(Text content, String wrapper) {
            this.content = content != null ? content : new Text("null");
            this.wrapper = wrapper;
        }

        @Override
        public String toMarkdown() {
            return wrapper + content.toMarkdown() + wrapper;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            FormattedText that = (FormattedText) o;
            return Objects.equals(content, that.content);
        }

        @Override
        public int hashCode() {
            return Objects.hash(getClass(), content);
        }
    }

    /**
     * Represents bold-formatted text in Markdown.
     */
    public static class Bold extends FormattedText {

        /**
         * Wraps an existing Text element in bold formatting.
         *
         * @param content the text element to make bold
         */
        public Bold(Text content) {
            super(content, "**");
        }

        /**
         * Wraps a plain string in bold formatting.
         *
         * @param text the string to make bold
         */
        public Bold(String text) {
            this(new Text(text));
        }
    }

    /**
     * Represents italic-formatted text in Markdown.
     */
    public static class Italic extends FormattedText {

        /**
         * Wraps an existing Text element in italic formatting.
         *
         * @param content the text element to italicize
         */
        public Italic(Text content) {
            super(content, "*");
        }

        /**
         * Wraps a plain string in italic formatting.
         *
         * @param text the string to italicize
         */
        public Italic(String text) {
            this(new Text(text));
        }
    }

    /**
     * Represents strikethrough-formatted text in Markdown.
     */
    public static class Strikethrough extends FormattedText {

        /**
         * Wraps an existing Text element in strikethrough formatting.
         *
         * @param content the text element to strike through
         */
        public Strikethrough(Text content) {
            super(content, "~~");
        }

        /**
         * Wraps a plain string in strikethrough formatting.
         *
         * @param text the string to strike through
         */
        public Strikethrough(String text) {
            this(new Text(text));
        }
    }

    /**
     * Represents inline code in Markdown.
     */
    public static class Code extends Text {

        private final String code;

        /**
         * Constructs an inline code element.
         * If the provided code is null, it is converted to the string "null".
         *
         * @param code the raw code string
         */
        public Code(String code) {
            this.code = String.valueOf(code);
        }

        @Override
        public String toMarkdown() {
            return "`" + code + "`";
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Code other = (Code) o;
            return Objects.equals(code, other.code);
        }

        @Override
        public int hashCode() {
            return Objects.hash(code);
        }
    }
}
