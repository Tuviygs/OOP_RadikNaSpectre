package ru.nsu.oop.tuviygs;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import ru.nsu.oop.tuviygs.entities.Element;
import ru.nsu.oop.tuviygs.entities.multiple.list.OrderedList;
import ru.nsu.oop.tuviygs.entities.multiple.list.UnorderedList;
import ru.nsu.oop.tuviygs.entities.multiple.table.Table;
import ru.nsu.oop.tuviygs.entities.single.CodeBlock;
import ru.nsu.oop.tuviygs.entities.single.Heading;
import ru.nsu.oop.tuviygs.entities.single.Image;
import ru.nsu.oop.tuviygs.entities.single.Link;
import ru.nsu.oop.tuviygs.entities.single.Quote;
import ru.nsu.oop.tuviygs.entities.single.Task;
import ru.nsu.oop.tuviygs.entities.single.Text;

/**
 * Мейн.
 */
public class Main {

    /**
     * Мейн.
     *
     * @param args аргументы.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        List<Element> document = new ArrayList<>();

        System.out.println("=== Интерактивный генератор Markdown ===");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt(scanner, "Ваш выбор: ", 0, 10);

            switch (choice) {
                case 1 -> document.add(createStyledText(scanner));
                case 2 -> document.add(createHeading(scanner));
                case 3 -> document.add(createQuote(scanner));
                case 4 -> document.add(createLink(scanner));
                case 5 -> document.add(createImage(scanner));
                case 6 -> document.add(createCodeBlock(scanner));
                case 7 -> document.add(createTask(scanner));
                case 8 -> document.add(createUnorderedList(scanner));
                case 9 -> document.add(createOrderedList(scanner));
                case 10 -> document.add(createTable(scanner));
                case 0 -> running = false;
                default -> System.out.println("Неизвестная команда.");
            }

            if (running) {
                System.out.println("Элемент добавлен! (Всего элементов: " + document.size() + ")\n");
            }
        }

        printResult(document);
    }

    private static void printMenu() {
        System.out.println("Выберите, что добавить в документ:");
        System.out.println(" 1. Текст (обычный / жирный / курсив / зачёркнутый / код)");
        System.out.println(" 2. Заголовок (1–6)");
        System.out.println(" 3. Цитата");
        System.out.println(" 4. Ссылка");
        System.out.println(" 5. Изображение");
        System.out.println(" 6. Блок кода");
        System.out.println(" 7. Задача (чекбокс)");
        System.out.println(" 8. Маркированный список");
        System.out.println(" 9. Нумерованный список");
        System.out.println(" 10. Таблица");
        System.out.println(" 0. Завершить и вывести результат");
    }

    private static Element createStyledText(Scanner scanner) {
        String raw = readLine(scanner, "Введите текст: ");
        System.out.println("Стиль: 1 - обычный, 2 - жирный, 3 - курсив, 4 - зачёркнутый, 5 - инлайн-код");
        int style = readInt(scanner, "Выберите стиль (1–5): ", 1, 5);
        return switch (style) {
            case 2 -> new Text.Bold(raw);
            case 3 -> new Text.Italic(raw);
            case 4 -> new Text.Strikethrough(raw);
            case 5 -> new Text.Code(raw);
            default -> new Text(raw);
        };
    }

    private static Element createHeading(Scanner scanner) {
        int level = readInt(scanner, "Уровень заголовка (1–6): ", 1, 6);
        String text = readLine(scanner, "Текст заголовка: ");
        return new Heading(level, text);
    }

    private static Element createQuote(Scanner scanner) {
        String text = readLine(scanner, "Текст цитаты: ");
        return new Quote(text);
    }

    private static Element createLink(Scanner scanner) {
        String text = readLine(scanner, "Отображаемый текст ссылки: ");
        String url = readLine(scanner, "URL ссылки: ");
        return new Link(text, url);
    }

    private static Element createImage(Scanner scanner) {
        String alt = readLine(scanner, "Описание изображения (alt): ");
        String url = readLine(scanner, "URL изображения: ");
        return new Image(alt, url);
    }

    private static Element createCodeBlock(Scanner scanner) {
        String lang = readLine(scanner, "Язык программирования (Enter, если без языка): ");
        System.out.println("Вводите строки кода (пустая строка 'END' для завершения):");
        StringBuilder code = new StringBuilder();
        while (true) {
            String line = scanner.nextLine();
            if ("END".equals(line)) {
                break;
            }
            if (!code.isEmpty()) {
                code.append('\n');
            }
            code.append(line);
        }
        return new CodeBlock(lang, code.toString());
    }

    private static Element createTask(Scanner scanner) {
        String text = readLine(scanner, "Текст задачи: ");
        int done = readInt(scanner, "Задача выполнена? (1 - да, 0 - нет): ", 0, 1);
        return new Task(done == 1, text);
    }

    private static Element createUnorderedList(Scanner scanner) {
        UnorderedList.Builder builder = new UnorderedList.Builder();
        int count = readInt(scanner, "Сколько пунктов добавить? ", 1, 50);
        for (int i = 1; i <= count; i++) {
            String item = readLine(scanner, "Пункт " + i + ": ");
            builder.addItem(new Text(item));
        }
        return builder.build();
    }

    private static Element createOrderedList(Scanner scanner) {
        OrderedList.Builder builder = new OrderedList.Builder();
        int count = readInt(scanner, "Сколько пунктов добавить? ", 1, 50);
        for (int i = 1; i <= count; i++) {
            String item = readLine(scanner, "Пункт " + i + ": ");
            builder.addItem(new Text(item));
        }
        return builder.build();
    }

    private static Element createTable(Scanner scanner) {
        int cols = readInt(scanner, "Количество столбцов: ", 1, 20);
        int rowsCount = readInt(scanner, "Количество строк (включая шапку): ", 1, 50);

        Table.Builder builder = new Table.Builder();

        int useLimit = readInt(scanner, "Задать лимит строк данных? (1 - да, 0 - нет): ", 0, 1);
        if (useLimit == 1) {
            int limit = readInt(scanner, "Максимум строк данных: ", 0, 100);
            builder.withRowLimit(limit);
        }

        for (int r = 0; r < rowsCount; r++) {
            String rowLabel = (r == 0) ? "Шапка таблицы" : "Строка данных " + r;
            System.out.println("--- " + rowLabel + " ---");
            List<Element> rowCells = new ArrayList<>();
            for (int c = 1; c <= cols; c++) {
                String cell = readLine(scanner, "  Ячейка [" + c + "]: ");
                rowCells.add(new Text(cell));
            }
            builder.addRow(rowCells);
        }

        return builder.build();
    }

    private static void printResult(List<Element> document) {
        System.out.println("\n================ ИТОГОВЫЙ MARKDOWN ================");
        if (document.isEmpty()) {
            System.out.println("(Документ пуст)");
        } else {
            for (int i = 0; i < document.size(); i++) {
                if (i > 0) {
                    System.out.println();
                }
                System.out.println(document.get(i).toMarkdown());
            }
        }
        System.out.println("===================================================");
    }

    private static String readLine(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private static int readInt(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Введите число от " + min + " до " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число.");
            }
        }
    }
}