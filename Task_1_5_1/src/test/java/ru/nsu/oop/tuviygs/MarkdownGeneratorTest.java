package ru.nsu.oop.tuviygs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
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
 * Юнит-тесты для библиотеки генерации Markdown.
 */
class MarkdownGeneratorTest {

    @Test
    void testTextAndStyles() {
        assertEquals("Hello", new Text("Hello").toMarkdown());
        assertEquals("2 \\* 2", new Text("2 * 2").toMarkdown());
        assertEquals("**Bold**", new Text.Bold("Bold").toMarkdown());
        assertEquals("*Italic*", new Text.Italic("Italic").toMarkdown());
        assertEquals("~~Strike~~", new Text.Strikethrough("Strike").toMarkdown());
        assertEquals("`code`", new Text.Code("code").toMarkdown());

        Element combined = new Text.Bold(new Text.Italic("Combo"));
        assertEquals("***Combo***", combined.toMarkdown());

        assertEquals(new Text("A"), new Text("A"));
        assertEquals(new Text("A").hashCode(), new Text("A").hashCode());
        assertNotEquals(new Text("A"), new Text.Bold("A"));
    }

    @Test
    void testSingleElements() {
        assertEquals("# Title", new Heading(1, "Title").toMarkdown());
        assertEquals("### `Sub`", new Heading(3, new Text.Code("Sub")).toMarkdown());
        assertThrows(IllegalArgumentException.class, () -> new Heading(0, "Bad"));
        assertThrows(IllegalArgumentException.class, () -> new Heading(7, "Bad"));

        assertEquals("> Line 1\n> Line 2", new Quote("Line 1\nLine 2").toMarkdown());
        assertEquals("[GitHub](https://github.com)", new Link("GitHub", "https://github.com").toMarkdown());
        assertEquals("![Logo](logo.png)", new Image("Logo", "logo.png").toMarkdown());

        CodeBlock code = new CodeBlock("java", "int x = 1;");
        assertEquals("```java\nint x = 1;\n```", code.toMarkdown());

        assertEquals("[x] Done", new Task(true, "Done").toMarkdown());
        assertEquals("[ ] Todo", new Task(false, "Todo").toMarkdown());
    }

    @Test
    void testListsAndNesting() {
        Element sublist = new UnorderedList.Builder()
            .addItem(new Text.Bold("Sub 1"))
            .addItem(new Task(true, "Sub task"))
            .build();

        Element ordered = new OrderedList.Builder()
            .addItem(new Text("First"))
            .addItem(sublist)
            .addItem(new Text("Second"))
            .build();

        String expected = String.join("\n",
            "1. First",
            "  - **Sub 1**",
            "  - [x] Sub task",
            "2. Second"
        );
        assertEquals(expected, ordered.toMarkdown());
        assertEquals(ordered, ordered);
    }

    @Test
    void testTable() {
        Table.Builder builder = new Table.Builder()
            .withAlignments(Table.ALIGN_RIGHT, Table.ALIGN_LEFT, Table.ALIGN_CENTER)
            .withRowLimit(2)
            .addRow("ID", "Name", "Tag")
            .addRow(new Text.Bold("1"), "Alice", "dev")
            .addRow(2, "Bob", "qa")
            .addRow(3, "Ignored", "ops");

        Table table = builder.build();
        String expected = String.join("\n",
            "|    ID | Name  | Tag |",
            "| ----: | ----- | :-: |",
            "| **1** | Alice | dev |",
            "|     2 | Bob   | qa  |"
        );
        assertEquals(expected, table.toMarkdown());
    }
}

