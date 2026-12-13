package ru.nsu.oop.tuviygs.entities.single;

import java.util.Objects;
import ru.nsu.oop.tuviygs.entities.Element;

/**
 * задачи.
 */
public class Task extends Element {

    /**
     * Флаг выполнения задачи.
     */
    private final boolean completed;

    /**
     * Содержимое задачи.
     */
    private final Element content;

    /**
     * Создаёт элемент задачи с произвольным содержимым.
     *
     * @param completed выполнена ли задача
     * @param content   содержимое задачи
     */
    public Task(boolean completed, Element content) {
        this.completed = completed;
        this.content = Objects.requireNonNull(content);
    }

    /**
     * Создаёт текстовый элемент задачи.
     *
     * @param completed выполнена ли задача
     * @param text      текст задачи
     */
    public Task(boolean completed, String text) {
        this(completed, new Text(text));
    }

    /**
     * в маркдаун.
     */
    @Override
    public String toMarkdown() {
        String checkbox = completed ? "[x] " : "[ ] ";
        return checkbox + content.toMarkdown();
    }

    /**
     * Сравнивает задачи по статусу выполнения и содержимому.
     *
     * @param object объект для сравнения
     */
    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Task task = (Task) object;
        return completed == task.completed && Objects.equals(content, task.content);
    }

    /**
     * Вычисляет хеш-код.
     */
    @Override
    public int hashCode() {
        return Objects.hash(completed, content);
    }

}
