package dataStructures.tests;

import dataStructures.Iterator;
import dataStructures.SinglyLinkedList;
import dataStructures.exceptions.InvalidPositionException;
import dataStructures.exceptions.NoSuchElementException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SinglyLinkedListTest {

    private <E> void assertListInvariant(SinglyLinkedList<E> list) {
        assertEquals(list.size() == 0, list.isEmpty());

        if (list.isEmpty()) {
            assertThrows(NoSuchElementException.class, list::getFirst);
            assertThrows(NoSuchElementException.class, list::getLast);
            assertThrows(NoSuchElementException.class, list::removeFirst);
            assertThrows(NoSuchElementException.class, list::removeLast);
        } else {
            assertEquals(list.get(0), list.getFirst());
            assertEquals(list.get(list.size() - 1), list.getLast());
        }

        Iterator<E> it = list.iterator();
        int index = 0;
        while (it.hasNext()) {
            E elem = it.next();
            assertEquals(list.get(index), elem);
            assertTrue(list.indexOf(elem) >= 0);
            index++;
        }
        assertEquals(list.size(), index);
        assertThrows(NoSuchElementException.class, it::next);
    }

    @Test
    public void testEmptyList() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
        assertEquals(-1, list.indexOf("A"));
        assertListInvariant(list);
    }

    @Test
    public void testAddFirstAndAddLast() {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();

        list.addFirst(20);
        assertListInvariant(list);
        assertEquals(Integer.valueOf(20), list.getFirst());
        assertEquals(Integer.valueOf(20), list.getLast());

        list.addFirst(10);
        assertListInvariant(list);
        assertEquals(Integer.valueOf(10), list.getFirst());
        assertEquals(Integer.valueOf(20), list.getLast());

        list.addLast(30);
        assertListInvariant(list);
        assertEquals(Integer.valueOf(10), list.getFirst());
        assertEquals(Integer.valueOf(30), list.getLast());
        assertEquals(3, list.size());
    }

    @Test
    public void testAddByPositionAndInvalidPositions() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();

        assertThrows(InvalidPositionException.class, () -> list.add(-1, "X"));
        assertThrows(InvalidPositionException.class, () -> list.add(1, "X"));

        list.add(0, "A");
        assertListInvariant(list);

        list.add(1, "C");
        assertListInvariant(list);

        list.add(1, "B");
        assertListInvariant(list);

        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
        assertEquals("C", list.get(2));
        assertEquals(0, list.indexOf("A"));
        assertEquals(1, list.indexOf("B"));
        assertEquals(2, list.indexOf("C"));
        assertEquals(-1, list.indexOf("Z"));
    }

    @Test
    public void testRemoveFirstRemoveLastAndRemoveByPosition() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        list.addLast("A");
        list.addLast("B");
        list.addLast("C");
        list.addLast("D");
        list.addLast("E");
        assertListInvariant(list);

        assertThrows(InvalidPositionException.class, () -> list.remove(-1));
        assertThrows(InvalidPositionException.class, () -> list.remove(5));

        assertEquals("C", list.remove(2));
        assertEquals(4, list.size());
        assertListInvariant(list);

        assertEquals("A", list.removeFirst());
        assertEquals("B", list.getFirst());
        assertEquals(3, list.size());
        assertListInvariant(list);

        assertEquals("E", list.removeLast());
        assertEquals("D", list.getLast());
        assertEquals(2, list.size());
        assertListInvariant(list);

        assertEquals("D", list.remove(1));
        assertEquals(1, list.size());
        assertListInvariant(list);

        assertEquals("B", list.removeLast());
        assertTrue(list.isEmpty());
        assertListInvariant(list);

        list.addLast("New");
        assertEquals(1, list.size());
        assertEquals("New", list.getFirst());
        assertEquals("New", list.getLast());
        assertListInvariant(list);
    }
}
