package dataStructures.tests;

import dataStructures.Iterator;
import dataStructures.SetLinkedList;
import dataStructures.exceptions.NoSuchElementException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SetLinkedListTest {

    private <E> void assertInvariant(SetLinkedList<E> set) {
        assertEquals(set.size() == 0, set.isEmpty());

        Iterator<E> it = set.iterator();
        int count = 0;
        Object[] seen = new Object[set.size()];

        while (it.hasNext()) {
            E elem = it.next();
            assertNotNull(elem);
            assertTrue(set.contains(elem));
            assertEquals(elem, set.get(elem));

            for (int i = 0; i < count; i++) {
                assertNotEquals(seen[i], elem);
            }
            seen[count++] = elem;
        }

        assertEquals(set.size(), count);
        assertThrows(NoSuchElementException.class, it::next);
    }

    @Test
    public void testEmptySet() {
        SetLinkedList<Integer> set = new SetLinkedList<>();
        assertTrue(set.isEmpty());
        assertEquals(0, set.size());
        assertFalse(set.contains(10));
        assertNull(set.get(10));
        assertNull(set.remove(10));
        assertNull(set.replace(10));
        assertInvariant(set);
    }

    @Test
    public void testInsertSingleAndDuplicateElements() {
        SetLinkedList<String> set = new SetLinkedList<>();

        assertTrue(set.put("Lisbon"));
        assertEquals(1, set.size());
        assertFalse(set.isEmpty());
        assertTrue(set.contains("Lisbon"));
        assertEquals("Lisbon", set.get("Lisbon"));
        assertInvariant(set);

        assertFalse(set.put("Lisbon"));
        assertEquals(1, set.size());
        assertInvariant(set);
    }

    @Test
    public void testInsertMultipleElements() {
        SetLinkedList<Integer> set = new SetLinkedList<>();
        int[] values = {10, 20, 30, 40, 50};

        for (int i = 0; i < values.length; i++) {
            assertTrue(set.put(values[i]));
            assertEquals(i + 1, set.size());
            assertInvariant(set);
        }

        for (int v : values) {
            assertTrue(set.contains(v));
            assertEquals(Integer.valueOf(v), set.get(v));
            assertFalse(set.put(v));
        }
        assertInvariant(set);
    }

    @Test
    public void testRemoveFromHeadMiddleTailAndSingle() {
        SetLinkedList<String> set = new SetLinkedList<>();
        set.put("A");
        set.put("B");
        set.put("C");
        set.put("D");
        assertInvariant(set);

        assertNull(set.remove("Z"));
        assertEquals(4, set.size());
        assertInvariant(set);

        assertEquals("A", set.remove("A"));
        assertFalse(set.contains("A"));
        assertEquals(3, set.size());
        assertInvariant(set);

        assertEquals("C", set.remove("C"));
        assertFalse(set.contains("C"));
        assertEquals(2, set.size());
        assertInvariant(set);

        assertEquals("D", set.remove("D"));
        assertFalse(set.contains("D"));
        assertEquals(1, set.size());
        assertInvariant(set);

        assertEquals("B", set.remove("B"));
        assertFalse(set.contains("B"));
        assertTrue(set.isEmpty());
        assertEquals(0, set.size());
        assertInvariant(set);

        assertTrue(set.put("E"));
        assertEquals(1, set.size());
        assertTrue(set.contains("E"));
        assertInvariant(set);
    }

    @Test
    public void testReplaceElement() {
        SetLinkedList<String> set = new SetLinkedList<>();
        set.put("Alpha");
        set.put("Beta");

        assertNull(set.replace("Gamma"));
        assertEquals("Alpha", set.replace("Alpha"));
        assertEquals(2, set.size());
        assertInvariant(set);
    }

    @Test
    public void testIteratorRewind() {
        SetLinkedList<Integer> set = new SetLinkedList<>();
        set.put(1);
        set.put(2);
        set.put(3);

        Iterator<Integer> it = set.iterator();
        assertTrue(it.hasNext());
        assertEquals(Integer.valueOf(1), it.next());
        assertEquals(Integer.valueOf(2), it.next());

        it.rewind();
        assertEquals(Integer.valueOf(1), it.next());
        assertEquals(Integer.valueOf(2), it.next());
        assertEquals(Integer.valueOf(3), it.next());
        assertFalse(it.hasNext());
    }
}
