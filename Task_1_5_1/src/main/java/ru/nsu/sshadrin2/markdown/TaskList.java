package ru.nsu.sshadrin2.markdown;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a task list (checkbox list) in Markdown.
 */
public class TaskList extends Element {

    private final List<TaskItem> tasks;

    private TaskList(Builder builder) {
        this.tasks = List.copyOf(builder.tasks);
    }

    @Override
    public String toMarkdown() {
        if (tasks.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < tasks.size(); i++) {
            TaskItem task = tasks.get(i);
            String prefix = task.completed ? "- [x] " : "- [ ] ";
            String rendered = task.description.toMarkdown();
            String[] lines = rendered.split("\\R", -1);

            sb.append(prefix).append(lines[0]);
            for (int j = 1; j < lines.length; j++) {
                sb.append("\n    ").append(lines[j]);
            }

            if (i < tasks.size() - 1) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        TaskList taskList = (TaskList) o;
        return Objects.equals(tasks, taskList.tasks);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tasks);
    }

    /**
     * Internal immutable representation of a single task entry.
     */
    private static class TaskItem {

        private final boolean completed;
        private final Element description;

        private TaskItem(boolean completed, Element description) {
            this.completed = completed;
            this.description = description;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            TaskItem taskItem = (TaskItem) o;
            return completed == taskItem.completed
                    && Objects.equals(description, taskItem.description);
        }

        @Override
        public int hashCode() {
            return Objects.hash(completed, description);
        }
    }

    /**
     * Builder for constructing immutable TaskList instances.
     */
    public static class Builder {

        private final List<TaskItem> tasks = new ArrayList<>();

        /**
         * Adds a task with the specified completion status and description.
         *
         * @param completed   true if the task is completed, false otherwise
         * @param description the task description (converted to Element if needed)
         * @return this builder instance
         */
        public Builder addTask(boolean completed, Object description) {
            this.tasks.add(new TaskItem(completed, Text.of(description)));
            return this;
        }

        /**
         * Adds a completed task to the list.
         *
         * @param description the task description
         * @return this builder instance
         */
        public Builder addCompleted(Object description) {
            return addTask(true, description);
        }

        /**
         * Adds an uncompleted task to the list.
         *
         * @param description the task description
         * @return this builder instance
         */
        public Builder addUncompleted(Object description) {
            return addTask(false, description);
        }

        /**
         * Builds and returns a new TaskList instance.
         *
         * @return constructed TaskList
         */
        public TaskList build() {
            return new TaskList(this);
        }
    }
}
