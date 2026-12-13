package ru.nsu.oop.tuviygs.entities.single;

import java.util.Objects;
import ru.nsu.oop.tuviygs.entities.Element;
import ru.nsu.oop.tuviygs.entities.utils.ShieldingString;

/**
 * текст.
 */
public class Text extends Element {

    /**
     * Содержимое строки.
     */
    private final String string;

    /**
     * создание текста.
     *
     * @param string содержимое
     */
    public Text(String string) {
        this.string = Objects.requireNonNull(string);
    }

    /**
     * в формат маркдаун (с экранированием спецсивмолов).
     */
    @Override
    public String toMarkdown() {
        return ShieldingString.shieldString(this.string);
    }

    /**
     * перепись сравнения.
     *
     * @param o the reference object with which to compare.
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Text text = (Text) o;
        return Objects.equals(string, text.string);
    }

    /**
     * перепись хешкода.
     */
    @Override
    public int hashCode() {
        return Objects.hash(string);
    }


    /**
     * текст со стилем.
     */
    private abstract static class StyledText extends Element {

        /**
         * обёртка.
         */
        private final String wrapper;

        /**
         * внутрянка.
         */
        private final Element inner;

        /**
         * создание стильного текста.
         *
         * @param inner   внутрянка
         * @param wrapper обёртка
         */
        protected StyledText(Element inner, String wrapper) {
            this.inner = Objects.requireNonNull(inner);
            this.wrapper = Objects.requireNonNull(wrapper);
        }

        /**
         * в мд.
         */
        @Override
        public String toMarkdown() {
            return wrapper + inner.toMarkdown() + wrapper;
        }

        /**
         * сравнение.
         *
         * @param object the reference object with which to compare
         */
        @Override
        public boolean equals(Object object) {
            if (object == null || getClass() != object.getClass()) {
                return false;
            }
            StyledText that = (StyledText) object;
            return Objects.equals(inner, that.inner)
                && Objects.equals(wrapper, that.wrapper);
        }

        /**
         * хеш-код.
         */
        @Override
        public int hashCode() {
            return Objects.hash(inner, wrapper);
        }
    }

    /**
     * жирный.
     */
    public static class Bold extends StyledText {

        /**
         * жирный по элементу.
         *
         * @param inner внутрянка.
         */
        public Bold(Element inner) {
            super(inner, "**");
        }


        /**
         * жирный по тексту.
         *
         * @param text содержимое
         */
        public Bold(String text) {
            this(new Text(text));
        }
    }

    /**
     * италик.
     */
    public static class Italic extends StyledText {

        /**
         * италик по элементу.
         *
         * @param inner внутрянка.
         */
        public Italic(Element inner) {
            super(inner, "*");
        }


        /**
         * италик по тексту.
         *
         * @param text содержимое
         */
        public Italic(String text) {
            this(new Text(text));
        }
    }


    /**
     * зачёркнутый.
     */
    public static class Strikethrough extends StyledText {

        /**
         * зачёркнутый по элементу.
         *
         * @param inner внутрянка.
         */
        public Strikethrough(Element inner) {
            super(inner, "~~");
        }

        /**
         * зачёркнутый по тексту.
         *
         * @param text содержимое
         */
        public Strikethrough(String text) {
            this(new Text(text));
        }
    }

    /**
     * однострочный код.
     */
    public static class Code extends StyledText {

        /**
         * однострочный код по элементу.
         *
         * @param inner внутрянка.
         */
        public Code(Element inner) {
            super(inner, "`");
        }

        /**
         * однострочный код по тексту.
         *
         * @param text содержимое
         */
        public Code(String text) {
            this(new Text(text));
        }
    }
}
