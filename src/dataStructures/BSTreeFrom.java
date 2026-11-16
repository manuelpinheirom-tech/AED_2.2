package dataStructures;

import dataStructures.Map.Entry;
import dataStructures.exceptions.NoSuchElementException;

/**
 * Binary Search Tree allowing iteration from a specific key.
 *
 * Space complexity: O(N)
 */
public class BSTreeFrom<K extends Comparable<K>, V> extends BSTree<K, V> {
    @java.io.Serial
    private static final long serialVersionUID = 1L;

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    public BSTreeFrom() {
        super();
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(H) to initialize where H is the tree height
     */
    public Iterator<Entry<K, V>> iteratorFrom(K from) {
        return new FromIterator(from);
    }

    private class FromIterator implements Iterator<Entry<K, V>> {
        private final BTNode<Entry<K, V>> first;
        private BTNode<Entry<K, V>> next;

        /**
         * Time complexity: Best case: O(1), Worst case: O(H) where H is the height of the tree
         */
        FromIterator(K from) {
            this.first = findFirstFrom(from);
            rewind();
        }

        /**
         * Time complexity: Best case: O(1), Worst case: O(H) where H is the height of the tree
         */
        private BTNode<Entry<K, V>> findFirstFrom(K from) {
            BTNode<Entry<K, V>> candidate = null;
            BTNode<Entry<K, V>> node = (BTNode<Entry<K, V>>) root;
            while (node != null) {
                if (node.getElement().key().compareTo(from) >= 0) {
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
         * Time complexity: Best case: O(1), Worst case: O(H) (amortized O(1))
         */
        @Override
        public Entry<K, V> next() {
            if (!hasNext())
                throw new NoSuchElementException();
            Entry<K, V> elem = next.getElement();
            advance();
            return elem;
        }

        /**
         * Time complexity: Best case: O(1), Worst case: O(H) (amortized O(1))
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