import org.example.TodoList;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TodoListTest {

    @Test
    void addAndList() {
        TodoList t = new TodoList();
        t.add(" task1 ");
        assertEquals(1, t.size());
        assertEquals("task1", t.getAll().get(0));
    }

    @Test
    void remove() {
        TodoList t = new TodoList();
        t.add("a");
        t.add("b");
        assertTrue(t.remove(0));
        assertEquals(1, t.size());
        assertFalse(t.remove(10));
    }

    @Test
    void addEmptyIgnored() {
        TodoList t = new TodoList();
        t.add(" ");
        assertEquals(0, t.size());
    }

    @Test
    void done() {
        TodoList t = new TodoList();
        t.add("task1");

        assertTrue(t.done(0));
        assertEquals("[x] task1", t.getAll().get(0));
        assertFalse(t.done(5));
    }

    @Test
    void clear() {
        TodoList t = new TodoList();
        t.add("task1");
        t.add("task2");

        t.clear();

        assertEquals(0, t.size());
        assertTrue(t.getAll().isEmpty());
    }

    @Test
    void search() {
        TodoList t = new TodoList();
        t.add("Buy milk");
        t.add("Read book");
        t.add("Buy bread");

        assertEquals(2, t.search("buy").size());
        assertEquals("Buy milk", t.search("buy").get(0));
        assertEquals("Buy bread", t.search("buy").get(1));
        assertEquals(0, t.search("xyz").size());
    }
}