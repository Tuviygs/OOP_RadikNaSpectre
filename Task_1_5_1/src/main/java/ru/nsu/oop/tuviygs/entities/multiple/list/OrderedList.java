package ru.nsu.oop.tuviygs.entities.multiple.list;


import java.util.ArrayList;
import java.util.Objects;
import ru.nsu.oop.tuviygs.entities.Element;
import ru.nsu.oop.tuviygs.entities.single.Text;

/**
 * нумерованный список.
 */
public class OrderedList extends List {


    /**
     * создание списка.
     *
     * @param items элементы списка
     */
    private OrderedList(java.util.List<Element> items) {
        super(items);
    }

    /**
     * Возвращает маркер для элемента с заданным индексом.
     *
     * @param index индекс элемента
     */
    @Override
    protected String getMarker(int index) {
        return index + ". ";
    }

    /**
     * Строитель нумерованного списка.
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
        public OrderedList build() {
            return new OrderedList(items);
        }
    }
}
