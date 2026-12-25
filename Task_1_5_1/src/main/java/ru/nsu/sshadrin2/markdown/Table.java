package ru.nsu.sshadrin2.markdown;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * Represents a formatted Markdown table with configurable column alignments and row limits.
 */
public class Table extends Element {

    /**
     * Left column alignment constant.
     */
    public static final int ALIGN_LEFT = 0;

    /**
     * Right column alignment constant.
     */
    public static final int ALIGN_RIGHT = 1;

    /**
     * Center column alignment constant.
     */
    public static final int ALIGN_CENTER = 2;

    private final List<List<Element>> rows;
    private final List<Integer> alignments;
    private final int rowLimit;

    private Table(Builder builder) {
        List<List<Element>> copiedRows = new ArrayList<>();
        for (List<Element> row : builder.rows) {
            copiedRows.add(List.copyOf(row));
        }
        this.rows = List.copyOf(copiedRows);
        this.alignments = List.copyOf(builder.alignments);
        this.rowLimit = builder.rowLimit;
    }

    @Override
    public String toMarkdown() {
        if (rows.isEmpty()) {
            return "";
        }

        int colCount = 0;
        for (List<Element> row : rows) {
            colCount = Math.max(colCount, row.size());
        }
        if (colCount == 0) {
            return "";
        }

        List<List<String>> renderedRows = new ArrayList<>();
        int[] colWidths = new int[colCount];
        Arrays.fill(colWidths, 2);

        for (List<Element> row : rows) {
            List<String> renderedRow = new ArrayList<>(colCount);
            for (int c = 0; c < colCount; c++) {
                String cellText = c < row.size() ? row.get(c).toMarkdown() : "";
                renderedRow.add(cellText);
                colWidths[c] = Math.max(colWidths[c], cellText.length());
            }
            renderedRows.add(renderedRow);
        }

        StringBuilder sb = new StringBuilder();
        sb.append(formatRow(renderedRows.get(0), colWidths)).append("\n");
        sb.append(formatSeparator(colWidths));

        for (int r = 1; r < renderedRows.size(); r++) {
            sb.append("\n").append(formatRow(renderedRows.get(r), colWidths));
        }

        return sb.toString();
    }

    private String formatRow(List<String> row, int[] colWidths) {
        StringBuilder sb = new StringBuilder("|");
        for (int c = 0; c < colWidths.length; c++) {
            String cell = row.get(c);
            int alignment = getAlignment(c);
            sb.append(" ").append(padCell(cell, colWidths[c], alignment)).append(" |");
        }
        return sb.toString();
    }

    private String formatSeparator(int[] colWidths) {
        StringBuilder sb = new StringBuilder("|");
        for (int c = 0; c < colWidths.length; c++) {
            int width = colWidths[c];
            int alignment = getAlignment(c);
            if (alignment == ALIGN_RIGHT) {
                sb.append(" ").append("-".repeat(width)).append(":|");
            } else if (alignment == ALIGN_CENTER) {
                sb.append(":").append("-".repeat(width)).append(":|");
            } else {
                sb.append(" ").append("-".repeat(width)).append(" |");
            }
        }
        return sb.toString();
    }

    private String padCell(String text, int width, int alignment) {
        int padding = width - text.length();
        if (padding <= 0) {
            return text;
        }
        if (alignment == ALIGN_RIGHT) {
            return " ".repeat(padding) + text;
        } else if (alignment == ALIGN_CENTER) {
            int leftPad = padding / 2;
            int rightPad = padding - leftPad;
            return " ".repeat(leftPad) + text + " ".repeat(rightPad);
        } else {
            return text + " ".repeat(padding);
        }
    }

    private int getAlignment(int colIndex) {
        if (colIndex < alignments.size()) {
            return alignments.get(colIndex);
        }
        return ALIGN_LEFT;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Table table = (Table) o;
        return rowLimit == table.rowLimit
                && Objects.equals(rows, table.rows)
                && Objects.equals(alignments, table.alignments);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rows, alignments, rowLimit);
    }

    /**
     * Builder for constructing immutable Table instances.
     */
    public static class Builder {

        private final List<List<Element>> rows = new ArrayList<>();
        private List<Integer> alignments = new ArrayList<>();
        private int rowLimit = Integer.MAX_VALUE;

        /**
         * Sets column alignments for the table.
         *
         * @param alignments alignment constants (ALIGN_LEFT, ALIGN_RIGHT, ALIGN_CENTER)
         * @return this builder instance
         */
        public Builder withAlignments(int... alignments) {
            List<Integer> list = new ArrayList<>();
            if (alignments != null) {
                for (int align : alignments) {
                    list.add(align);
                }
            }
            this.alignments = list;
            return this;
        }

        /**
         * Sets the maximum number of rows allowed in the table (including the header row).
         *
         * @param rowLimit maximum number of rows (must be non-negative)
         * @return this builder instance
         * @throws IllegalArgumentException if rowLimit is negative
         */
        public Builder withRowLimit(int rowLimit) {
            if (rowLimit < 0) {
                throw new IllegalArgumentException("Row limit cannot be negative: " + rowLimit);
            }
            this.rowLimit = rowLimit;
            return this;
        }

        /**
         * Adds a row of cells to the table if the row limit has not been reached.
         * Non-Element objects are automatically converted to Text elements.
         *
         * @param cells cell values for the row
         * @return this builder instance
         */
        public Builder addRow(Object... cells) {
            if (rows.size() < rowLimit && cells != null) {
                List<Element> row = new ArrayList<>(cells.length);
                for (Object cell : cells) {
                    row.add(Text.of(cell));
                }
                this.rows.add(row);
            }
            return this;
        }

        /**
         * Builds and returns a new Table instance.
         *
         * @return constructed Table
         */
        public Table build() {
            return new Table(this);
        }
    }
}
