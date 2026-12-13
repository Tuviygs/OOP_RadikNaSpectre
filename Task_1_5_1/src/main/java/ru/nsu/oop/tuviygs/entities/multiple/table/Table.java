package ru.nsu.oop.tuviygs.entities.multiple.table;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import ru.nsu.oop.tuviygs.entities.Element;
import ru.nsu.oop.tuviygs.entities.single.Text;

/**
 * таблица.
 */
public class Table extends Element {

    /**
     * Выравнивание по левому краю.
     */
    public static final int ALIGN_LEFT = 0;

    /**
     * Выравнивание по центру.
     */
    public static final int ALIGN_CENTER = 1;

    /**
     * Выравнивание по правому краю.
     */
    public static final int ALIGN_RIGHT = 2;

    /**
     * Минимальная ширина разделителя столбца в Markdown.
     */
    private static final int MIN_COLUMN_WIDTH = 3;

    /**
     * Строки таблицы (первая строка — заголовок).
     */
    private final List<List<Element>> rows;

    /**
     * Выравнивание для каждого столбца.
     */
    private final List<Integer> alignments;

    /**
     * Максимальное количество строк данных (null, если не задано).
     */
    private final Integer rowLimit;

    /**
     * создание таблицы.
     *
     * @param rows строки
     * @param alignments отступы
     * @param rowLimit предел количества строк
     */
    private Table(List<List<Element>> rows, List<Integer> alignments, Integer rowLimit) {
        this.rows = copyRows(rows);
        this.alignments = List.copyOf(alignments);
        this.rowLimit = rowLimit;
    }

    /**
     * копирование строк.
     *
     * @param source подаваемая таблица.
     */
    private static List<List<Element>> copyRows(List<List<Element>> source) {
        List<List<Element>> result = new ArrayList<>();
        for (List<Element> row : source) {
            result.add(List.copyOf(row));
        }
        return List.copyOf(result);
    }

    /**
     * в маркдаун.
     */
    @Override
    public String toMarkdown() {
        if (rows.isEmpty()) {
            return "";
        }

        List<List<String>> renderedRows = renderVisibleRows();
        int columnCount = getMaxColumnCount(renderedRows);
        List<Integer> columnWidths = calculateColumnWidths(renderedRows, columnCount);

        StringBuilder sb = new StringBuilder();

        sb.append(formatRow(renderedRows.getFirst(), columnWidths));

        sb.append('\n').append(formatSeparator(columnWidths));

        for (int i = 1; i < renderedRows.size(); i++) {
            sb.append('\n').append(formatRow(renderedRows.get(i), columnWidths));
        }
        return sb.toString();
    }

    /**
     * обработать строки в маркдаун.
     */
    private List<List<String>> renderVisibleRows() {
        int maxRows = rows.size();
        if (rowLimit != null) {

            maxRows = Math.min(rows.size(), rowLimit + 1);
        }

        List<List<String>> rendered = new ArrayList<>();
        for (int i = 0; i < maxRows; i++) {
            List<Element> row = rows.get(i);
            List<String> renderedRow = new ArrayList<>();
            for (Element cell : row) {
                renderedRow.add(cell.toMarkdown());
            }
            rendered.add(renderedRow);
        }
        return rendered;
    }

    /**
     * узнать максимальное количество колонок.
     *
     * @param renderedRows обработанные строки.
     */
    private static int getMaxColumnCount(List<List<String>> renderedRows) {
        int max = 0;
        for (List<String> row : renderedRows) {
            max = Math.max(max, row.size());
        }
        return max;
    }

    /**
     * вычислить широты столбцов.
     *
     * @param renderedRows обработанные строки
     * @param columnCount количество столбцов
     */
    private static List<Integer> calculateColumnWidths(
        List<List<String>> renderedRows,
        int columnCount
    ) {
        List<Integer> widths = new ArrayList<>();
        for (int col = 0; col < columnCount; col++) {
            int maxWidth = MIN_COLUMN_WIDTH;
            for (List<String> row : renderedRows) {
                if (col < row.size()) {
                    maxWidth = Math.max(maxWidth, row.get(col).length());
                }
            }
            widths.add(maxWidth);
        }
        return widths;
    }

    /**
     * отформатировать строку.
     *
     * @param row строка
     * @param widths широты столбцов
     */
    private String formatRow(List<String> row, List<Integer> widths) {
        StringBuilder sb = new StringBuilder("|");
        for (int col = 0; col < widths.size(); col++) {
            String cellText = col < row.size() ? row.get(col) : "";
            int width = widths.get(col);
            int alignment = getAlignment(col);
            sb.append(' ').append(padCell(cellText, width, alignment)).append(" |");
        }
        return sb.toString();
    }

    /**
     * форматировать разделитель.
     *
     * @param widths широты
     */
    private String formatSeparator(List<Integer> widths) {
        StringBuilder sb = new StringBuilder("|");
        for (int col = 0; col < widths.size(); col++) {
            int width = widths.get(col);
            int alignment = getAlignment(col);
            sb.append(' ').append(buildSeparatorCell(width, alignment)).append(" |");
        }
        return sb.toString();
    }

    /**
     * выровнять ячейку.
     *
     * @param text текст
     * @param width ширина
     * @param alignment отступ
     */
    private static String padCell(String text, int width, int alignment) {
        int padding = width - text.length();
        if (padding <= 0) {
            return text;
        }
        if (alignment == ALIGN_RIGHT) {
            return " ".repeat(padding) + text;
        }
        if (alignment == ALIGN_CENTER) {
            int left = padding / 2;
            int right = padding - left;
            return " ".repeat(left) + text + " ".repeat(right);
        }
        return text + " ".repeat(padding);
    }

    /**
     * создать ячейку-разделитель.
     *
     * @param width ширина
     * @param alignment выравнивание
     */
    private static String buildSeparatorCell(int width, int alignment) {
        if (alignment == ALIGN_RIGHT) {
            return "-".repeat(width - 1) + ":";
        }
        if (alignment == ALIGN_CENTER) {
            return ":" + "-".repeat(Math.max(1, width - 2)) + ":";
        }
        return "-".repeat(width);
    }

    /**
     * получить выравнивание.
     *
     * @param columnIndex индекс столбца
     */
    private int getAlignment(int columnIndex) {
        if (columnIndex < alignments.size()) {
            return alignments.get(columnIndex);
        }
        return ALIGN_LEFT;
    }

    /**
     * сравнение по значению.
     *
     * @param object the reference object with which to compare.
     */
    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Table table = (Table) object;
        return Objects.equals(rows, table.rows)
            && Objects.equals(alignments, table.alignments)
            && Objects.equals(rowLimit, table.rowLimit);
    }

    /**
     * хешкод.
     */
    @Override
    public int hashCode() {
        return Objects.hash(rows, alignments, rowLimit);
    }

    /**
     * Строитель Markdown-таблицы.
     */
    public static class Builder {

        /**
         * строки.
         */
        private final List<List<Element>> rows = new ArrayList<>();

        /**
         * отступы.
         */
        private final List<Integer> alignments = new ArrayList<>();

        /**
         * максимальное количество строк.
         */
        private Integer rowLimit = null;

        /**
         * Задаёт выравнивание для столбцов таблицы.
         *
         * @param columnAlignments константы выравнивания
         */
        public Builder withAlignments(int... columnAlignments) {
            alignments.clear();
            for (int align : columnAlignments) {
                if (align != ALIGN_LEFT && align != ALIGN_CENTER && align != ALIGN_RIGHT) {
                    throw new IllegalArgumentException("Unknown alignment: " + align);
                }
                alignments.add(align);
            }
            return this;
        }

        /**
         * Ограничивает максимальное количество строк данных в таблице.
         *
         * @param limit максимальное число строк данных
         */
        public Builder withRowLimit(int limit) {
            if (limit < 0) {
                throw new IllegalArgumentException("Row limit must be non-negative: " + limit);
            }
            this.rowLimit = limit;
            return this;
        }

        /**
         * Добавляет строку ячеек в таблицу.
         *
         * @param cells объекты или элементы для ячеек строки
         */
        public Builder addRow(Object... cells) {
            List<Element> row = new ArrayList<>();
            for (Object cell : cells) {
                if (cell instanceof Element) {
                    row.add((Element) cell);
                } else {
                    row.add(new Text(String.valueOf(cell)));
                }
            }
            rows.add(row);
            return this;
        }

        /**
         * Добавляет строку готовых элементов в таблицу.
         *
         * @param cells список элементов строки
         */
        public Builder addRow(List<Element> cells) {
            rows.add(List.copyOf(Objects.requireNonNull(cells)));
            return this;
        }

        /**
         * Собирает готовую таблицу.
         */
        public Table build() {
            return new Table(rows, alignments, rowLimit);
        }
    }

}
