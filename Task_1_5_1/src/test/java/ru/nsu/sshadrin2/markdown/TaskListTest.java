package ru.nsu.sshadrin2.markdown;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

class TaskListTest {

    @Test
    void testTaskListSerialization() {
        TaskList tasks = new TaskList.Builder()
                .addCompleted("Implement Element")
                .addUncompleted(new Text.Bold("Implement Table"))
                .addTask(true, "Write unit tests")
                .build();

        String expected = String.join("\n",
                "- [x] Implement Element",
                "- [ ] **Implement Table**",
                "- [x] Write unit tests"
        );
        assertEquals(expected, tasks.toMarkdown());
    }

    @Test
    void testMultilineTaskIndentation() {
        CodeBlock snippet = new CodeBlock.Builder()
                .addLine("int x = 1;")
                .build();

        TaskList tasks = new TaskList.Builder()
                .addUncompleted(snippet)
                .build();

        String expected = String.join("\n",
                "- [ ] ```",
                "    int x = 1;",
                "    ```"
        );
        assertEquals(expected, tasks.toMarkdown());
    }

    @Test
    void testEmptyAndNullHandling() {
        TaskList empty = new TaskList.Builder().build();
        assertEquals("", empty.toMarkdown());

        TaskList withNull = new TaskList.Builder().addUncompleted(null).build();
        assertEquals("- [ ] null", withNull.toMarkdown());
    }

    @Test
    void testEqualsAndHashCode() {
        final TaskList t1 = new TaskList.Builder().addCompleted("Task").build();
        final TaskList t2 = new TaskList.Builder().addTask(true, new Text("Task")).build();
        final TaskList t3 = new TaskList.Builder().addUncompleted("Task").build();
        final TaskList t4 = new TaskList.Builder().addCompleted("Other").build();

        assertEquals(t1, t1);
        assertEquals(t1, t2);
        assertEquals(t1.hashCode(), t2.hashCode());
        assertNotEquals(t1, t3);
        assertNotEquals(t1, t4);
        assertNotEquals(t1, null);
        assertNotEquals(t1, "- [x] Task");
    }
}
