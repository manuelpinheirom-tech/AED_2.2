package dataStructures.tests;

import dataStructures.AVLTreeFrom;
import dataStructures.Comparator;
import dataStructures.Iterator;
import dataStructures.Map.Entry;
import dataStructures.exceptions.NoSuchElementException;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AVLTreeFromTest {

    /**
     * Verifies structural and behavioral invariants of the tree using natural key ordering:
     * size/emptiness consistency, strict in-order traversal, get() lookup consistency,
     * standard iterator rewind, and iteratorFrom() behavior from every existing key.
     */
    private <K extends Comparable<K>, V> void assertTreeInvariant(AVLTreeFrom<K, V> tree) {
        assertTreeInvariant(tree, Comparable::compareTo);
    }

    /**
     * Verifies structural and behavioral invariants of the tree under a given comparator.
     */
    private <K extends Comparable<K>, V> void assertTreeInvariant(AVLTreeFrom<K, V> tree, Comparator<K> comparator) {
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

        for (int i = 0; i < entries.size(); i++) {
            K startKey = entries.get(i).key();
            Iterator<Entry<K, V>> fromIt = tree.iteratorFrom(startKey);

            for (int j = i; j < entries.size(); j++) {
                assertTrue(fromIt.hasNext());
                Entry<K, V> actual = fromIt.next();
                assertEquals(entries.get(j).key(), actual.key());
                assertEquals(entries.get(j).value(), actual.value());
            }
            assertFalse(fromIt.hasNext());
            assertThrows(NoSuchElementException.class, fromIt::next);

            fromIt.rewind();
            assertTrue(fromIt.hasNext());
            assertEquals(entries.get(i).key(), fromIt.next().key());
        }
    }

    private <K, V> List<K> collectKeys(Iterator<Entry<K, V>> it) {
        List<K> keys = new ArrayList<>();
        while (it.hasNext()) {
            keys.add(it.next().key());
        }
        return keys;
    }

    /**
     * Tests operations and iteratorFrom behavior on an empty tree.
     */
    @Test
    public void testEmptyTree() {
        AVLTreeFrom<Integer, String> tree = new AVLTreeFrom<>();

        assertTrue(tree.isEmpty());
        assertEquals(0, tree.size());
        assertNull(tree.get(10));
        assertNull(tree.remove(10));
        assertTreeInvariant(tree);

        Iterator<Entry<Integer, String>> fromIt = tree.iteratorFrom(10);
        assertFalse(fromIt.hasNext());
        assertThrows(NoSuchElementException.class, fromIt::next);

        fromIt.rewind();
        assertFalse(fromIt.hasNext());
        assertThrows(NoSuchElementException.class, fromIt::next);
    }

    /**
     * Tests inserting new entries, updating values for existing keys, and retrieving entries via get.
     */
    @Test
    public void testPutUpdateAndGet() {
        AVLTreeFrom<Integer, String> tree = new AVLTreeFrom<>();

        assertNull(tree.put(20, "V20"));
        assertTreeInvariant(tree);
        assertEquals(1, tree.size());
        assertEquals("V20", tree.get(20));

        assertNull(tree.put(10, "V10"));
        assertTreeInvariant(tree);

        assertNull(tree.put(30, "V30"));
        assertTreeInvariant(tree);
        assertEquals(3, tree.size());

        assertEquals("V20", tree.put(20, "V20_NEW"));
        assertEquals(3, tree.size());
        assertEquals("V20_NEW", tree.get(20));
        assertNull(tree.get(99));
        assertTreeInvariant(tree);
    }

    /**
     * Tests all four AVL rebalancing cases: single right (LL), single left (RR),
     * double left-right (LR), and double right-left (RL) rotations.
     */
    @Test
    public void testRotationsLLRRLRRL() {
        // Single right rotation (LL)
        AVLTreeFrom<Integer, String> ll = new AVLTreeFrom<>();
        ll.put(30, "30");
        ll.put(20, "20");
        ll.put(10, "10");
        assertTreeInvariant(ll);
        assertEquals(List.of(10, 20, 30), collectKeys(ll.iterator()));

        // Single left rotation (RR)
        AVLTreeFrom<Integer, String> rr = new AVLTreeFrom<>();
        rr.put(10, "10");
        rr.put(20, "20");
        rr.put(30, "30");
        assertTreeInvariant(rr);
        assertEquals(List.of(10, 20, 30), collectKeys(rr.iterator()));

        // Double left-right rotation (LR)
        AVLTreeFrom<Integer, String> lr = new AVLTreeFrom<>();
        lr.put(30, "30");
        lr.put(10, "10");
        lr.put(20, "20");
        assertTreeInvariant(lr);
        assertEquals(List.of(10, 20, 30), collectKeys(lr.iterator()));

        // Double right-left rotation (RL)
        AVLTreeFrom<Integer, String> rl = new AVLTreeFrom<>();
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
        AVLTreeFrom<Integer, String> tree = new AVLTreeFrom<>();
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

        // Remove a node with two children (including the root)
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
     * Tests iteratorFrom with lower bounds below the minimum, equal to existing keys,
     * between existing keys, equal to the maximum, and greater than the maximum.
     */
    @Test
    public void testIteratorFromExactBetweenBelowAndAboveKeys() {
        AVLTreeFrom<Integer, String> tree = new AVLTreeFrom<>();
        for (int k : new int[]{40, 20, 60, 10, 30, 50, 70}) {
            tree.put(k, "V" + k);
        }
        assertTreeInvariant(tree);

        // Start key below the minimum key
        assertEquals(List.of(10, 20, 30, 40, 50, 60, 70), collectKeys(tree.iteratorFrom(5)));

        // Start key equal to the minimum key
        assertEquals(List.of(10, 20, 30, 40, 50, 60, 70), collectKeys(tree.iteratorFrom(10)));

        // Existing keys (internal node, root, leaf)
        assertEquals(List.of(20, 30, 40, 50, 60, 70), collectKeys(tree.iteratorFrom(20)));
        assertEquals(List.of(40, 50, 60, 70), collectKeys(tree.iteratorFrom(40)));
        assertEquals(List.of(50, 60, 70), collectKeys(tree.iteratorFrom(50)));

        // Non-existent intermediate keys (should start at the next greater key)
        assertEquals(List.of(30, 40, 50, 60, 70), collectKeys(tree.iteratorFrom(25)));
        assertEquals(List.of(40, 50, 60, 70), collectKeys(tree.iteratorFrom(35)));
        assertEquals(List.of(70), collectKeys(tree.iteratorFrom(65)));

        // Start key equal to the maximum key
        assertEquals(List.of(70), collectKeys(tree.iteratorFrom(70)));

        // Start key greater than the maximum key (empty iterator)
        Iterator<Entry<Integer, String>> emptyIt = tree.iteratorFrom(71);
        assertFalse(emptyIt.hasNext());
        assertThrows(NoSuchElementException.class, emptyIt::next);
    }

    /**
     * Tests rewinding iteratorFrom after partial consumption, full exhaustion, and when empty.
     */
    @Test
    public void testIteratorFromRewind() {
        AVLTreeFrom<Integer, String> tree = new AVLTreeFrom<>();
        for (int k : new int[]{10, 20, 30, 40, 50}) {
            tree.put(k, "V" + k);
        }

        Iterator<Entry<Integer, String>> it = tree.iteratorFrom(25);

        // Partially consume the iterator and rewind
        assertEquals(Integer.valueOf(30), it.next().key());
        assertEquals(Integer.valueOf(40), it.next().key());
        it.rewind();

        // Exhaust the iterator completely and rewind again
        assertEquals(List.of(30, 40, 50), collectKeys(it));
        assertThrows(NoSuchElementException.class, it::next);

        it.rewind();
        assertEquals(List.of(30, 40, 50), collectKeys(it));
        assertThrows(NoSuchElementException.class, it::next);

        // Rewind on an empty iterator
        Iterator<Entry<Integer, String>> emptyIt = tree.iteratorFrom(100);
        assertFalse(emptyIt.hasNext());
        emptyIt.rewind();
        assertFalse(emptyIt.hasNext());
        assertThrows(NoSuchElementException.class, emptyIt::next);
    }

    /**
     * Tests tree ordering, removals, and iteratorFrom lower-bound semantics using a custom comparator.
     */
    @Test
    public void testCustomComparator() {
        Comparator<Integer> reverseOrder = (a, b) -> b.compareTo(a);
        AVLTreeFrom<Integer, String> tree = new AVLTreeFrom<>(reverseOrder);

        for (int k : new int[]{10, 20, 30, 40, 50}) {
            tree.put(k, "V" + k);
            assertTreeInvariant(tree, reverseOrder);
        }

        assertEquals(List.of(50, 40, 30, 20, 10), collectKeys(tree.iterator()));
        assertEquals(List.of(50, 40, 30, 20, 10), collectKeys(tree.iteratorFrom(100)));
        assertEquals(List.of(30, 20, 10), collectKeys(tree.iteratorFrom(35)));
        assertEquals(List.of(30, 20, 10), collectKeys(tree.iteratorFrom(30)));

        Iterator<Entry<Integer, String>> emptyIt = tree.iteratorFrom(5);
        assertFalse(emptyIt.hasNext());
        assertThrows(NoSuchElementException.class, emptyIt::next);

        assertEquals("V30", tree.remove(30));
        assertTreeInvariant(tree, reverseOrder);
        assertEquals(List.of(20, 10), collectKeys(tree.iteratorFrom(30)));
    }

    /**
     * Stress-tests sequential insertions, partial removals, iteratorFrom after deletions,
     * and reverse-order removals to verify balancing across many structural changes.
     */
    @Test
    public void testSequentialInsertionsAndRemovals() {
        AVLTreeFrom<Integer, Integer> tree = new AVLTreeFrom<>();

        for (int i = 1; i <= 40; i++) {
            assertNull(tree.put(i, i * 10));
            assertTreeInvariant(tree);
        }
        assertEquals(40, tree.size());

        // Remove all even keys
        for (int i = 2; i <= 40; i += 2) {
            assertEquals(Integer.valueOf(i * 10), tree.remove(i));
            assertTreeInvariant(tree);
        }
        assertEquals(20, tree.size());

        // iteratorFrom starting at a removed even key should begin at the next odd key
        assertEquals(List.of(33, 35, 37, 39), collectKeys(tree.iteratorFrom(32)));

        // Remove all remaining odd keys in reverse order
        for (int i = 39; i >= 1; i -= 2) {
            assertEquals(Integer.valueOf(i * 10), tree.remove(i));
            assertTreeInvariant(tree);
        }
        assertTrue(tree.isEmpty());
    }
}