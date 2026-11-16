package dataStructures.tests;

import dataStructures.BSTree;
import dataStructures.Iterator;
import dataStructures.Map;
import dataStructures.exceptions.EmptyMapException;
import dataStructures.exceptions.NoSuchElementException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BSTreeTest {

    private <K extends Comparable<K>, V> void assertBSTInvariant(BSTree<K, V> tree) {
        assertEquals(tree.size() == 0, tree.isEmpty());

        if (tree.isEmpty()) {
            assertEquals(-1, tree.getHeight());
            assertThrows(EmptyMapException.class, tree::minEntry);
            assertThrows(EmptyMapException.class, tree::maxEntry);
        }

        Iterator<Map.Entry<K, V>> it = tree.iterator();
        int count = 0;
        K prevKey = null;
        K firstKey = null;
        K lastKey = null;

        while (it.hasNext()) {
            Map.Entry<K, V> entry = it.next();
            assertNotNull(entry);
            K key = entry.key();
            V val = entry.value();

            if (prevKey != null) {
                assertTrue(prevKey.compareTo(key) < 0);
            } else {
                firstKey = key;
            }
            prevKey = key;
            lastKey = key;

            assertEquals(val, tree.get(key));
            count++;
        }

        assertEquals(tree.size(), count);
        assertThrows(NoSuchElementException.class, it::next);

        if (!tree.isEmpty()) {
            assertEquals(firstKey, tree.minEntry().key());
            assertEquals(lastKey, tree.maxEntry().key());
            assertTrue(tree.getHeight() >= 0);
        }
    }

    @Test
    public void testEmptyTree() {
        BSTree<Integer, String> tree = new BSTree<>();
        assertTrue(tree.isEmpty());
        assertEquals(0, tree.size());
        assertNull(tree.get(10));
        assertNull(tree.remove(10));
        assertBSTInvariant(tree);
    }

    @Test
    public void testInsertAndReplaceElements() {
        BSTree<Integer, String> tree = new BSTree<>();
        int[] keys = {50, 30, 70, 20, 40, 60, 80};

        for (int i = 0; i < keys.length; i++) {
            assertNull(tree.put(keys[i], "V" + keys[i]));
            assertEquals(i + 1, tree.size());
            assertBSTInvariant(tree);
        }

        assertEquals(Integer.valueOf(20), tree.minEntry().key());
        assertEquals(Integer.valueOf(80), tree.maxEntry().key());

        assertEquals("V50", tree.put(50, "NEW50"));
        assertEquals("NEW50", tree.get(50));
        assertEquals("V20", tree.put(20, "NEW20"));
        assertEquals("NEW20", tree.get(20));
        assertEquals(keys.length, tree.size());
        assertBSTInvariant(tree);
    }

    @Test
    public void testRemoveLeafNode() {
        BSTree<Integer, String> tree = new BSTree<>();
        int[] keys = {50, 30, 70, 20, 40};
        for (int k : keys) {
            tree.put(k, "V" + k);
        }
        assertBSTInvariant(tree);

        assertEquals("V20", tree.remove(20));
        assertNull(tree.get(20));
        assertEquals(4, tree.size());
        assertBSTInvariant(tree);

        assertEquals("V40", tree.remove(40));
        assertNull(tree.get(40));
        assertEquals(3, tree.size());
        assertBSTInvariant(tree);
    }

    @Test
    public void testRemoveNodeWithOneChild() {
        BSTree<Integer, String> tree = new BSTree<>();
        int[] keys = {50, 30, 70, 20, 80};
        for (int k : keys) {
            tree.put(k, "V" + k);
        }
        assertBSTInvariant(tree);

        assertEquals("V30", tree.remove(30));
        assertNull(tree.get(30));
        assertEquals("V20", tree.get(20));
        assertEquals(4, tree.size());
        assertBSTInvariant(tree);

        assertEquals("V70", tree.remove(70));
        assertNull(tree.get(70));
        assertEquals("V80", tree.get(80));
        assertEquals(3, tree.size());
        assertBSTInvariant(tree);
    }

    @Test
    public void testRemoveNodeWithTwoChildrenDirectAndIndirectSuccessor() {
        BSTree<Integer, String> tree = new BSTree<>();
        int[] keys = {50, 30, 70, 20, 40, 60, 80, 65};
        for (int k : keys) {
            tree.put(k, "V" + k);
        }
        assertBSTInvariant(tree);

        assertEquals("V50", tree.remove(50));
        assertNull(tree.get(50));
        assertEquals(7, tree.size());
        assertBSTInvariant(tree);

        assertEquals("V30", tree.remove(30));
        assertNull(tree.get(30));
        assertEquals(6, tree.size());
        assertBSTInvariant(tree);
    }

    @Test
    public void testRemoveAllElementsUntilEmpty() {
        BSTree<Integer, Integer> tree = new BSTree<>();
        int[] keys = {40, 20, 60, 10, 30, 50, 70, 25, 55};
        for (int k : keys) {
            tree.put(k, k);
        }
        assertBSTInvariant(tree);

        int[] removeOrder = {40, 10, 60, 20, 70, 30, 50, 25, 55};
        for (int i = 0; i < removeOrder.length; i++) {
            int k = removeOrder[i];
            assertEquals(Integer.valueOf(k), tree.remove(k));
            assertNull(tree.get(k));
            assertEquals(removeOrder.length - 1 - i, tree.size());
            assertBSTInvariant(tree);
        }

        assertTrue(tree.isEmpty());
    }
}
