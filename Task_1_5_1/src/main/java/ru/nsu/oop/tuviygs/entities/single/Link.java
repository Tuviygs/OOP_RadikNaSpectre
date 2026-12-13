package ru.nsu.oop.tuviygs.entities.single;

import java.util.Objects;
import ru.nsu.oop.tuviygs.entities.Element;

/**
 * ссылка.
 */
public class Link extends Element {

    /**
     * Отображаемый текст или элемент ссылки.
     */
    private final Element content;

    /**
     * Адрес ссылки (URL).
     */
    private final String url;

    /**
     * Создаёт ссылку с произвольным элементом в качестве текста.
     *
     * @param content отображаемый элемент
     * @param url     адрес ссылки
     */
    public Link(Element content, String url) {
        this.content = Objects.requireNonNull(content);
        this.url = Objects.requireNonNull(url);
    }

    /**
     * Создаёт текстовую ссылку.
     *
     * @param text текст ссылки
     * @param url  адрес ссылки
     */
    public Link(String text, String url) {
        this(new Text(text), url);
    }

    /**
     * в маркдаун.
     */
    @Override
    public String toMarkdown() {
        String safeUrl = url.replace(")", "\\)");
        return "[" + content.toMarkdown() + "](" + safeUrl + ")";
    }

    /**
     * Сравнивает ссылки по содержимому и адресу.
     *
     * @param object объект для сравнения
     */
    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Link link = (Link) object;
        return Objects.equals(content, link.content) && Objects.equals(url, link.url);
    }

    /**
     * хеш-код
     */
    @Override
    public int hashCode() {
        return Objects.hash(content, url);
    }


}
