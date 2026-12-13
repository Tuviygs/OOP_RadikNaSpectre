package ru.nsu.oop.tuviygs.entities.single;

import java.util.Objects;
import ru.nsu.oop.tuviygs.entities.Element;

/**
 * цитата.
 */
public class Quote extends Element {

    /**
     * Префикс строки цитаты.
     */
    private static final String PREFIX = "> ";

    /**
     * Содержимое цитаты.
     */
    private final Element content;

    /**
     * Создаёт цитату из произвольного элемента.
     *
     * @param content содержимое цитаты
     */
    public Quote(Element content) {
        this.content = Objects.requireNonNull(content);
    }

    /**
     * Создаёт текстовую цитату.
     *
     * @param text текст цитаты
     */
    public Quote(String text) {
        this(new Text(text));
    }

    /**
     * в маркдаун.
     */
    @Override
    public String toMarkdown() {
        String rendered = content.toMarkdown();
        return PREFIX + rendered.replace("\n", "\n" + PREFIX);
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
        Quote quote = (Quote) object;
        return Objects.equals(content, quote.content);
    }

    /**
     * хешкод.
     */
    @Override
    public int hashCode() {
        return Objects.hash(content);
    }

}
