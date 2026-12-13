package ru.nsu.oop.tuviygs.entities;

/**
 * Класс элемента.
 */
public abstract class Element {


    /**
     * перевод в маркдаун.
     */
    public abstract String toMarkdown();


    /**
     * переписывание в строку.
     */
    @Override
    public String toString() {
        return toMarkdown();
    }

    /**
     * перепись сравнения.
     *
     * @param o the reference object with which to compare.
     */
    @Override
    public abstract boolean equals(Object o);

    /**
     * перепись хешкода.
     */
    @Override
    public abstract int hashCode();
}
