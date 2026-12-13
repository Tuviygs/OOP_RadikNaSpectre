package ru.nsu.oop.tuviygs.entities.single;

import java.util.Objects;
import ru.nsu.oop.tuviygs.entities.Element;

/**
 * изображение.
 */
public class Image extends Element {

    /**
     * Альтернативный текст изображения.
     */
    private final Element alt;

    /**
     * Адрес изображения (URL).
     */
    private final String url;

    /**
     * Создаёт изображение с элементом в качестве alt-текста.
     *
     * @param alt альтернативный текст
     * @param url адрес изображения
     */
    public Image(Element alt, String url) {
        this.alt = Objects.requireNonNull(alt);
        this.url = Objects.requireNonNull(url);
    }

    /**
     * Создаёт изображение с текстовым описанием.
     *
     * @param altText альтернативный текст
     * @param url     адрес изображения
     */
    public Image(String altText, String url) {
        this(new Text(altText), url);
    }

    /**
     * Преобразует изображение в формат Markdown.
     *
     * @return строка формата ![alt](url)
     */
    @Override
    public String toMarkdown() {
        String safeUrl = url.replace(")", "\\)");
        return "![" + alt.toMarkdown() + "](" + safeUrl + ")";
    }

    /**
     * Сравнивает изображения по описанию и адресу.
     *
     * @param object объект для сравнения
     */
    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Image image = (Image) object;
        return Objects.equals(alt, image.alt) && Objects.equals(url, image.url);
    }

    /**
     * Вычисляет хеш-код.
     */
    @Override
    public int hashCode() {
        return Objects.hash(alt, url);
    }

}
