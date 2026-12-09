package dataStructures;

import dataStructures.exceptions.NoSuchElementException;

import java.io.Serial;

public class AVLTreeFrom<K extends Comparable<K>, V> extends AVLTree<K,V>{

    @Serial
    private static final long serialVersionUID = 1L;

    public AVLTreeFrom(){
        super();
    }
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
         * Time complexity: Best case: O(1), Worst case: O(log N)
         */
        FromIterator(K from) {
            this.first = findFirstFrom(from);
            rewind();
        }

        /**
         * Time complexity: Best case: O(1), Worst case: O(log N)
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
