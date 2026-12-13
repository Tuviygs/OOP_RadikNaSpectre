package ru.nsu.oop.tuviygs.entities.multiple.list;


import java.util.ArrayList;
import java.util.Objects;
import ru.nsu.oop.tuviygs.entities.Element;
import ru.nsu.oop.tuviygs.entities.single.Text;

/**
 * ненумерованный список.
 */
public class UnorderedList extends List {


    /**
     * создание списка.
     *
     * @param items элементы списка
     */
    private UnorderedList(java.util.List<Element> items) {
        super(items);
    }

    /**
     * Возвращает маркер для элемента.
     *
     * @param index индекс элемента
     */
    @Override
    protected String getMarker(int index) {
        return "- ";
    }

    /**
     * Строитель маркированного списка.
     */
    public static class Builder {

        /**
         * элеементы списка.
         */
        private final java.util.List<Element> items = new ArrayList<>();

        /**
         * Добавляет элемент в список.
         *
         * @param item элемент Markdown
         */
        public Builder addItem(Element item) {
            items.add(Objects.requireNonNull(item));
            return this;
        }

        /**
         * Добавляет текстовый элемент в список.
         *
         * @param text текст пункта
         */
        public Builder addItem(String text) {
            return addItem(new Text(text));
        }

        /**
         * Собирает готовый маркированный список.
         */
        public UnorderedList build() {
            return new UnorderedList(items);
        }
    }
}
