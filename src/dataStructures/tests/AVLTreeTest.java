package dataStructures.tests;

import dataStructures.AVLTree;
import dataStructures.Comparator;
import dataStructures.Iterator;
import dataStructures.Map.Entry;
import dataStructures.exceptions.NoSuchElementException;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AVLTreeTest {

    /**
     * Verifies structural and behavioral invariants of the tree using natural key ordering:
     * size/emptiness consistency, strict in-order traversal, get() lookup consistency,
     * and iterator/keys/values traversal and rewind behavior.
     */
    private <K extends Comparable<K>, V> void assertTreeInvariant(AVLTree<K, V> tree) {
        assertTreeInvariant(tree, Comparable::compareTo);
    }

    /**
     * Verifies structural and behavioral invariants of the tree under a given comparator.
     */
    private <K extends Comparable<K>, V> void assertTreeInvariant(AVLTree<K, V> tree, Comparator<K> comparator) {
        assertEquals(tree.size() == 0, tree.isEmpty());

        Iterator<Entry<K, V>> it = tree.iterator();
        List<Entry<K, V>> entries = new ArrayList<>();
        K prevKey = null;

        while (it.hasNext()) {
            Entry<K, V> entry = it.next();
            assertNotNull(entry);
            assertEquals(entry.value(), tree.get(entry.key()));

            if (prevKey != null) {
                assertTrue(comparator.compare(prevKey, entry.key()) < 0);
            }
            prevKey = entry.key();
            entries.add(entry);
        }

        assertEquals(tree.size(), entries.size());
        assertThrows(NoSuchElementException.class, it::next);

        it.rewind();
        for (Entry<K, V> expected : entries) {
            assertTrue(it.hasNext());
            Entry<K, V> actual = it.next();
            assertEquals(expected.key(), actual.key());
            assertEquals(expected.value(), actual.value());
        }
        assertFalse(it.hasNext());
        assertThrows(NoSuchElementException.class, it::next);

        Iterator<K> keysIt = tree.keys();
        Iterator<V> valuesIt = tree.values();
        for (Entry<K, V> expected : entries) {
            assertTrue(keysIt.hasNext());
            assertTrue(valuesIt.hasNext());
            assertEquals(expected.key(), keysIt.next());
            assertEquals(expected.value(), valuesIt.next());
        }
        assertFalse(keysIt.hasNext());
        assertFalse(valuesIt.hasNext());
        assertThrows(NoSuchElementException.class, keysIt::next);
        assertThrows(NoSuchElementException.class, valuesIt::next);
    }

    private <K, V> List<K> collectKeys(Iterator<Entry<K, V>> it) {
        List<K> keys = new ArrayList<>();
        while (it.hasNext()) {
            keys.add(it.next().key());
        }
        return keys;
    }

    /**
     * Tests operations and iterators on an empty AVL tree.
     */
    @Test
    public void testEmptyTree() {
        AVLTree<Integer, String> tree = new AVLTree<>();

        assertTrue(tree.isEmpty());
        assertEquals(0, tree.size());
        assertNull(tree.get(10));
        assertNull(tree.remove(10));
        assertTreeInvariant(tree);
    }

    /**
     * Tests inserting new entries, updating values for existing keys, and retrieving values via get.
     */
    @Test
    public void testPutUpdateAndGet() {
        AVLTree<Integer, String> tree = new AVLTree<>();

        // Insert root
        assertNull(tree.put(20, "V20"));
        assertTreeInvariant(tree);
        assertEquals(1, tree.size());
        assertEquals("V20", tree.get(20));

        // Insert left and right children
        assertNull(tree.put(10, "V10"));
        assertTreeInvariant(tree);

        assertNull(tree.put(30, "V30"));
        assertTreeInvariant(tree);
        assertEquals(3, tree.size());

        // Update existing key
        assertEquals("V20", tree.put(20, "V20_UPDATED"));
        assertEquals(3, tree.size());
        assertEquals("V20_UPDATED", tree.get(20));

        // Query non-existent key
        assertNull(tree.get(99));
        assertTreeInvariant(tree);
    }

    /**
     * Tests all four AVL rebalancing cases upon insertion:
     * single right (LL), single left (RR), double left-right (LR), and double right-left (RL) rotations.
     */
    @Test
    public void testRotationsLLRRLRRL() {
        // Single right rotation (LL)
        AVLTree<Integer, String> ll = new AVLTree<>();
        ll.put(30, "30");
        ll.put(20, "20");
        ll.put(10, "10");
        assertTreeInvariant(ll);
        assertEquals(List.of(10, 20, 30), collectKeys(ll.iterator()));

        // Single left rotation (RR)
        AVLTree<Integer, String> rr = new AVLTree<>();
        rr.put(10, "10");
        rr.put(20, "20");
        rr.put(30, "30");
        assertTreeInvariant(rr);
        assertEquals(List.of(10, 20, 30), collectKeys(rr.iterator()));

        // Double left-right rotation (LR)
        AVLTree<Integer, String> lr = new AVLTree<>();
        lr.put(30, "30");
        lr.put(10, "10");
        lr.put(20, "20");
        assertTreeInvariant(lr);
        assertEquals(List.of(10, 20, 30), collectKeys(lr.iterator()));

        // Double right-left rotation (RL)
        AVLTree<Integer, String> rl = new AVLTree<>();
        rl.put(10, "10");
        rl.put(30, "30");
        rl.put(20, "20");
        assertTreeInvariant(rl);
        assertEquals(List.of(10, 20, 30), collectKeys(rl.iterator()));
    }

    /**
     * Tests removing non-existent keys, leaf nodes, single-child nodes, two-child nodes (including the root),
     * emptying the tree completely, and reinserting afterward.
     */
    @Test
    public void testRemoveLeafSingleChildTwoChildrenAndRoot() {
        AVLTree<Integer, String> tree = new AVLTree<>();
        int[] keys = {40, 20, 60, 10, 30, 50, 70, 25, 65};
        for (int k : keys) {
            tree.put(k, "V" + k);
            assertTreeInvariant(tree);
        }

        // Remove a non-existent key
        assertNull(tree.remove(999));
        assertEquals(9, tree.size());
        assertTreeInvariant(tree);

        // Remove a leaf node
        assertEquals("V10", tree.remove(10));
        assertNull(tree.get(10));
        assertEquals(8, tree.size());
        assertTreeInvariant(tree);

        // Remove a node with a single child
        assertEquals("V70", tree.remove(70));
        assertNull(tree.get(70));
        assertEquals(7, tree.size());
        assertTreeInvariant(tree);

        // Remove the root node when it has two children
        assertEquals("V40", tree.remove(40));
        assertNull(tree.get(40));
        assertEquals(6, tree.size());
        assertTreeInvariant(tree);

        // Remove all remaining nodes until the tree is empty
        for (int k : new int[]{20, 60, 30, 50, 25, 65}) {
            assertEquals("V" + k, tree.remove(k));
            assertTreeInvariant(tree);
        }

        assertTrue(tree.isEmpty());
        assertEquals(0, tree.size());

        // Reinsert into an emptied tree
        assertNull(tree.put(100, "New"));
        assertEquals(1, tree.size());
        assertEquals("New", tree.get(100));
        assertTreeInvariant(tree);
    }

    /**
     * Tests removals that trigger single and double rebalancing rotations up the ancestor path.
     */
    @Test
    public void testRemoveTriggeringRebalance() {
        AVLTree<Integer, String> tree = new AVLTree<>();
        for (int k : new int[]{50, 30, 70, 20, 40, 60, 80, 10}) {
            tree.put(k, "V" + k);
        }
        assertTreeInvariant(tree);

        // Removing 40 unbalances node 30, triggering a single right rotation
        assertEquals("V40", tree.remove(40));
        assertTreeInvariant(tree);

        // Removing 60 and 80 unbalances the root, triggering rebalancing at the top
        assertEquals("V60", tree.remove(60));
        assertTreeInvariant(tree);

        assertEquals("V80", tree.remove(80));
        assertTreeInvariant(tree);

        assertEquals(List.of(10, 20, 30, 50, 70), collectKeys(tree.iterator()));
    }

    /**
     * Tests insertion, lookup, removal, and traversal order using a custom comparator.
     */
    @Test
    public void testCustomComparator() {
        Comparator<Integer> reverseOrder = (a, b) -> b.compareTo(a);
        AVLTree<Integer, String> tree = new AVLTree<>(reverseOrder);

        for (int k : new int[]{10, 20, 30, 40, 50}) {
            tree.put(k, "V" + k);
            assertTreeInvariant(tree, reverseOrder);
        }

        assertEquals(List.of(50, 40, 30, 20, 10), collectKeys(tree.iterator()));

        assertEquals("V30", tree.remove(30));
        assertNull(tree.get(30));
        assertTreeInvariant(tree, reverseOrder);
        assertEquals(List.of(50, 40, 20, 10), collectKeys(tree.iterator()));
    }

    /**
     * Stress-tests ascending insertions, even-key deletions, and reverse-order odd-key deletions
     * to verify AVL height and balance invariants across many structural changes.
     */
    @Test
    public void testSequentialInsertionsAndRemovals() {
        AVLTree<Integer, Integer> tree = new AVLTree<>();

        for (int i = 1; i <= 50; i++) {
            assertNull(tree.put(i, i * 10));
            assertTreeInvariant(tree);
        }
        assertEquals(50, tree.size());

        // Remove all even keys
        for (int i = 2; i <= 50; i += 2) {
            assertEquals(Integer.valueOf(i * 10), tree.remove(i));
            assertTreeInvariant(tree);
        }
        assertEquals(25, tree.size());

        // Remove all remaining odd keys in reverse order
        for (int i = 49; i >= 1; i -= 2) {
            assertEquals(Integer.valueOf(i * 10), tree.remove(i));
            assertTreeInvariant(tree);
        }
        assertTrue(tree.isEmpty());
    }
}