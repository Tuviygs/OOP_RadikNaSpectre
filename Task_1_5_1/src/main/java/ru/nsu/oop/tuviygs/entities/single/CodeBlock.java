package ru.nsu.oop.tuviygs.entities.single;

import java.util.Objects;
import ru.nsu.oop.tuviygs.entities.Element;

/**
 * блок кода.
 */
public class CodeBlock extends Element {

    /**
     * Разделитель блока кода.
     */
    private static final String FENCE = "```";

    /**
     * Язык программирования для подсветки синтаксиса (может быть пустым).
     */
    private final String language;

    /**
     * Содержимое блока кода.
     */
    private final String code;

    /**
     * Создаёт блок кода с указанием языка программирования.
     *
     * @param language язык программирования (например, "java")
     * @param code     исходный код
     */
    public CodeBlock(String language, String code) {
        this.language = language == null ? "" : language.trim();
        this.code = Objects.requireNonNull(code);
    }

    /**
     * Создаёт блок кода без указания языка.
     *
     * @param code исходный код
     */
    public CodeBlock(String code) {
        this("", code);
    }

    /**
     * в маркдаун.
     */
    @Override
    public String toMarkdown() {
        StringBuilder codeBlock = new StringBuilder();
        codeBlock.append(FENCE).append(language).append('\n');
        codeBlock.append(code);
        if (!code.endsWith("\n")) {
            codeBlock.append('\n');
        }
        codeBlock.append(FENCE);
        return codeBlock.toString();
    }

    /**
     * Сравнивает блоки кода по языку и содержимому.
     *
     * @param object объект для сравнения
     */
    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        CodeBlock codeBlock = (CodeBlock) object;
        return Objects.equals(language, codeBlock.language)
            && Objects.equals(code, codeBlock.code);
    }

    /**
     * Вычисляет хеш-код.
     */
    @Override
    public int hashCode() {
        return Objects.hash(language, code);
    }


}
