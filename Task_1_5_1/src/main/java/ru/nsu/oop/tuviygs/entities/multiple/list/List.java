package ru.nsu.oop.tuviygs.entities.multiple.list;

import java.util.ArrayList;
import java.util.Objects;
import ru.nsu.oop.tuviygs.entities.Element;


/**
 * списки в маркдаун.
 */
public abstract class List extends Element {

    /**
     * Отступ для вложенных списков.
     */
    private static final String INDENT = "  ";

    /**
     * Элементы списка.
     */
    protected final java.util.List<Element> items;

    /**
     * Создаёт список из коллекции элементов.
     *
     * @param items элементы списка
     */
    protected List(java.util.List<Element> items) {
        Objects.requireNonNull(items);
        this.items = java.util.List.copyOf(items);
    }

    /**
     * Возвращает маркер для элемента с заданным индексом.
     *
     * @param index индекс элемента
     */
    protected abstract String getMarker(int index);

    /**
     * в маркдаун.
     */
    @Override
    public String toMarkdown() {
        StringBuilder list = new StringBuilder();
        int itemsCounter = 0;
        for (int i = 0; i < items.size(); i++) {
            if (i > 0) {
                list.append('\n');
            }
            Element item = items.get(i);
            String formatedItem = item.toMarkdown();
            if (item instanceof List) {
                list.append(indentLines(formatedItem));
            } else {
                itemsCounter++;
                list.append(getMarker(itemsCounter)).append(formatedItem);
            }
        }
        return list.toString();
    }

    /**
     * создание отступов у элементов списка.
     *
     * @param text подаваемый список.
     */
    private static String indentLines(String text) {

        ArrayList<String> lines = new ArrayList<>(java.util.List.of(text.split("\n", -1)));
        StringBuilder list = new StringBuilder();

        for (int i = 0; i < lines.size(); i++) {
            if (i > 0) {
                list.append('\n');
            }
            list.append(INDENT).append(lines.get(i));
        }
        return list.toString();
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
        List that = (List) object;
        return Objects.equals(items, that.items);
    }

    /**
     * хешкод.
     */
    @Override
    public int hashCode() {
        return Objects.hash(items);
    }

}
