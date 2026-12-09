package dataStructures;

import dataStructures.exceptions.NoSuchElementException;

import java.io.Serial;

/**
 * AVL Tree Sorted Map supporting range-start in-order iteration from a given lower-bound key.
 *
 * Space complexity: O(N), where N is the number of entries in the tree
 *
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
public class AVLTreeFrom<K extends Comparable<K>, V> extends AVLTree<K,V>{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Constructs an empty AVL tree using natural key ordering.
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    public AVLTreeFrom(){
        super();
    }

    /**
     * Constructs an empty AVL tree using the specified comparator.
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param compare the comparator used to order the keys
     */
    public AVLTreeFrom(Comparator<K> compare){
        super(compare);
    }

    /**
     * Returns an in-order iterator starting at the first entry with key >= startKey.
     *
     * Time complexity: Best case: O(1), Worst case: O(log N) to initialize
     *
     * @param startKey lower bound key for iteration
     * @return iterator starting from startKey
     */
    public Iterator<Entry<K,V>> iteratorFrom(K startKey) {
        return new FromIterator(startKey);
    }

    /**
     * In-order iterator starting from a lower bound key.
     *
     * Space complexity: O(1)
     */
    private class FromIterator implements Iterator<Entry<K, V>> {
        private final BTNode<Entry<K, V>> first;
        private BTNode<Entry<K, V>> next;

        /**
         * Constructs an iterator positioned at the first entry with key >= from.
         *
         * Time complexity: Best case: O(1), Worst case: O(log N)
         *
         * @param from lower bound key for iteration
         */
        FromIterator(K from) {
            this.first = findFirstFrom(from);
            rewind();
        }

        /**
         * Finds and returns the leftmost node whose key is greater than or equal to the given key,
         * or null if no such node exists.
         *
         * Time complexity: Best case: O(1), Worst case: O(log N)
         *
         * @param from lower bound key to search for
         * @return the first node in in-order traversal with key >= from, or null if absent
         */
        @SuppressWarnings("unchecked")
        private BTNode<Entry<K, V>> findFirstFrom(K from) {
            BTNode<Entry<K, V>> candidate = null;
            BTNode<Entry<K, V>> node = (BTNode<Entry<K, V>>) root;
            while (node != null) {
                if (compare(node.getElement().key(), from) >= 0) {
                    candidate = node;
                    node = (BTNode<Entry<K, V>>) node.getLeftChild();
                } else {
                    node = (BTNode<Entry<K, V>>) node.getRightChild();
                }
            }
            return candidate;
        }

        /**
         * Time complexity: Best case: O(1), Worst case: O(1)
         */
        @Override
        public void rewind() {
            next = first;
        }

        /**
         * Time complexity: Best case: O(1), Worst case: O(1)
         */
        @Override
        public boolean hasNext() {
            return next != null;
        }

        /**
         * Time complexity: Best case: O(1), Worst case: O(log N) (amortized O(1))
         */
        @Override
        public Entry<K, V> next() throws NoSuchElementException {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Entry<K, V> elem = next.getElement();
            advance();
            return elem;
        }

        /**
         * Advances the cursor to its in-order successor node, or sets it to null if at the end.
         *
         * Time complexity: Best case: O(1), Worst case: O(log N) (amortized O(1))
         */
        private void advance() {
            if (next.getRightChild() != null) {
                next = ((BTNode<Entry<K, V>>) next.getRightChild()).furtherLeftElement();
            } else {
                BTNode<Entry<K, V>> child = next;
                BTNode<Entry<K, V>> parent = (BTNode<Entry<K, V>>) next.getParent();
                while (parent != null && parent.getRightChild() == child) {
                    child = parent;
                    parent = (BTNode<Entry<K, V>>) parent.getParent();
                }
                next = parent;
            }
        }
    }

}
