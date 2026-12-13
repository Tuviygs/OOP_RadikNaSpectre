package ru.nsu.oop.tuviygs.entities.single;

import java.util.Objects;
import ru.nsu.oop.tuviygs.entities.Element;

/**
 * заголовок.
 */
public class Heading extends Element  {

    /**
     * минимальный уровень заголовка.
     */
    private static final int MIN_LEVEL = 1;

    /**
     * максимальный уровень заголовка.
     */
    private static final int MAX_LEVEL = 6;

    /**
     * Уровень заголовка (от 1 до 6).
     */
    private final int level;

    /**
     * Содержимое заголовка.
     */
    private final Element content;

    /**
     * Создаёт заголовок с заданным уровнем и содержимым.
     *
     * @param level   уровень заголовка (от 1 до 6)
     * @param content содержимое заголовка
     */
    public Heading(int level, Element content) {
        if (level < MIN_LEVEL || level > MAX_LEVEL) {
            throw new IllegalArgumentException(
                "Heading level must be between 1 and 6, got: " + level
            );
        }
        this.level = level;
        this.content = Objects.requireNonNull(content);
    }

    /**
     * Создаёт текстовый заголовок с заданным уровнем.
     *
     * @param level уровень заголовка (от 1 до 6)
     * @param text  текст заголовка
     */
    public Heading(int level, String text) {
        this(level, new Text(text));
    }

    /**
     * меревод в маркдаун.
     */
    @Override
    public String toMarkdown() {
        return "#".repeat(level) + " " + content.toMarkdown();
    }

    /**
     * сравнение по содержимому.
     *
     * @param object the reference object with which to compare.
     */
    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Heading heading = (Heading) object;
        return level == heading.level && Objects.equals(content, heading.content);
    }

    /**
     * хешкод.
     */
    @Override
    public int hashCode() {
        return Objects.hash(level, content);
    }

}
