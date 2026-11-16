package dataStructures.tests;

import dataStructures.BSTreeFrom;
import dataStructures.Iterator;
import dataStructures.Map;
import dataStructures.exceptions.NoSuchElementException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BSTreeFromTest {

    private void assertIteratorFromEquals(BSTreeFrom<Integer, String> tree, int from, int[] expectedKeys) {
        Iterator<Map.Entry<Integer, String>> it = tree.iteratorFrom(from);
        int idx = 0;
        Integer prev = null;

        while (it.hasNext()) {
            Map.Entry<Integer, String> entry = it.next();
            assertTrue(entry.key() >= from);
            if (prev != null) {
                assertTrue(prev < entry.key());
            }
            prev = entry.key();
            assertTrue(idx < expectedKeys.length);
            assertEquals(Integer.valueOf(expectedKeys[idx++]), entry.key());
        }

        assertEquals(expectedKeys.length, idx);
        assertThrows(NoSuchElementException.class, it::next);
    }

    @Test
    public void testIteratorFromOnEmptyTree() {
        BSTreeFrom<Integer, String> tree = new BSTreeFrom<>();
        assertIteratorFromEquals(tree, 10, new int[]{});
    }

    @Test
    public void testIteratorFromWithExactIntermediateAndBoundaryKeys() {
        BSTreeFrom<Integer, String> tree = new BSTreeFrom<>();
        int[] keys = {50, 30, 70, 20, 40, 60, 80};
        for (int k : keys) {
            tree.put(k, "V" + k);
        }

        assertIteratorFromEquals(tree, 10, new int[]{20, 30, 40, 50, 60, 70, 80});
        assertIteratorFromEquals(tree, 20, new int[]{20, 30, 40, 50, 60, 70, 80});
        assertIteratorFromEquals(tree, 35, new int[]{40, 50, 60, 70, 80});
        assertIteratorFromEquals(tree, 50, new int[]{50, 60, 70, 80});
        assertIteratorFromEquals(tree, 80, new int[]{80});
        assertIteratorFromEquals(tree, 90, new int[]{});
    }

    @Test
    public void testIteratorFromAfterRemovalsAndRewind() {
        BSTreeFrom<Integer, String> tree = new BSTreeFrom<>();
        int[] keys = {50, 30, 70, 20, 40, 60, 80};
        for (int k : keys) {
            tree.put(k, "V" + k);
        }

        assertEquals("V40", tree.remove(40));
        assertEquals("V50", tree.remove(50));

        assertIteratorFromEquals(tree, 35, new int[]{60, 70, 80});

        Iterator<Map.Entry<Integer, String>> it = tree.iteratorFrom(60);
        assertEquals(Integer.valueOf(60), it.next().key());
        assertEquals(Integer.valueOf(70), it.next().key());
        assertEquals(Integer.valueOf(80), it.next().key());
        assertFalse(it.hasNext());
        it.rewind();
        assertTrue(it.hasNext());
        assertEquals(Integer.valueOf(60), it.next().key());
        assertEquals(Integer.valueOf(70), it.next().key());
    }
}
