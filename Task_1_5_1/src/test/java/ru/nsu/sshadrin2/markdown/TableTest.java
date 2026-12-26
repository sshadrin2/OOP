package ru.nsu.sshadrin2.markdown;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class TableTest {

    @Test
    void testTaskExampleExactMatch() {
        Table table = new Table.Builder()
                .withAlignments(Table.ALIGN_RIGHT, Table.ALIGN_LEFT)
                .withRowLimit(8)
                .addRow("Index", "Random")
                .addRow(1, new Text.Bold("8"))
                .addRow(2, 2)
                .addRow(3, 3)
                .addRow(4, new Text.Bold("6"))
                .addRow(5, 3)
                .build();

        String expected = String.join("\n",
                "| Index | Random |",
                "| -----:| ------ |",
                "|     1 | **8**  |",
                "|     2 | 2      |",
                "|     3 | 3      |",
                "|     4 | **6**  |",
                "|     5 | 3      |"
        );

        assertEquals(expected, table.toMarkdown());
    }

    @Test
    void testCenterAlignmentAndDefaultAlignment() {
        Table table = new Table.Builder()
                .withAlignments(Table.ALIGN_CENTER)
                .addRow("Title", "Description")
                .addRow("A", "Text")
                .build();

        String expected = String.join("\n",
                "| Title | Description |",
                "|:-----:| ----------- |",
                "|   A   | Text        |"
        );

        assertEquals(expected, table.toMarkdown());
    }

    @Test
    void testRowLimit() {
        Table table = new Table.Builder()
                .withRowLimit(2)
                .addRow("Header")
                .addRow("Row 1")
                .addRow("Row 2 (ignored)")
                .build();

        String expected = String.join("\n",
                "| Header |",
                "| ------ |",
                "| Row 1  |"
        );

        assertEquals(expected, table.toMarkdown());
        assertThrows(IllegalArgumentException.class, () -> new Table.Builder().withRowLimit(-1));
    }

    @Test
    void testEmptyAndUnevenRowsAndNullHandling() {
        Table empty = new Table.Builder().build();
        assertEquals("", empty.toMarkdown());

        Table emptyCells = new Table.Builder().addRow().build();
        assertEquals("", emptyCells.toMarkdown());

        Table uneven = new Table.Builder()
                .withAlignments((int[]) null)
                .addRow("Col1", "Col2")
                .addRow((Object) null)
                .build();

        String expected = String.join("\n",
                "| Col1 | Col2 |",
                "| ---- | ---- |",
                "| null |      |"
        );

        assertEquals(expected, uneven.toMarkdown());
    }

    @Test
    void testEqualsAndHashCode() {
        final Table t1 = new Table.Builder()
                .withAlignments(Table.ALIGN_RIGHT)
                .withRowLimit(5)
                .addRow("A", "B")
                .build();

        final Table t2 = new Table.Builder()
                .withAlignments(Table.ALIGN_RIGHT)
                .withRowLimit(5)
                .addRow(new Text("A"), new Text("B"))
                .build();

        final Table t3 = new Table.Builder()
                .withAlignments(Table.ALIGN_LEFT)
                .withRowLimit(5)
                .addRow("A", "B")
                .build();

        final Table t4 = new Table.Builder()
                .withAlignments(Table.ALIGN_RIGHT)
                .withRowLimit(10)
                .addRow("A", "B")
                .build();

        final Table t5 = new Table.Builder()
                .withAlignments(Table.ALIGN_RIGHT)
                .withRowLimit(5)
                .addRow("A", "C")
                .build();

        assertEquals(t1, t1);
        assertEquals(t1, t2);
        assertEquals(t1.hashCode(), t2.hashCode());
        assertNotEquals(t1, t3);
        assertNotEquals(t1, t4);
        assertNotEquals(t1, t5);
        assertNotEquals(t1, null);
        assertNotEquals(t1, "| A | B |");
    }
}
