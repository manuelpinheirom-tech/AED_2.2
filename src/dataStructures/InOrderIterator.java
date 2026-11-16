package dataStructures;

import dataStructures.exceptions.NoSuchElementException;

/**
 * In-order Binary Tree iterator
 *
 * Space complexity: O(1) auxiliary space (relies on parent pointers in nodes)
 *
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 */
public class InOrderIterator<E> implements Iterator<E> {

    /**
     * Node with the current element
     */
    private BTNode<E> next;
    /**
     * Root Node
     */
    private final BTNode<E> root;

    /**
     * Time complexity: Best case: O(1) (if empty), Worst case: O(H) where H is tree height
     *
     * @param root
     */
    @SuppressWarnings("this-escape")
    public InOrderIterator(BTNode<E> root) {
        this.root = root;
        rewind();
    }

    /**
     * Returns true if next would return an element
     * rather than throwing an exception.
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @return true iff the iteration has more elements
     */
    @Override
    public boolean hasNext() {
        return next != null;
    }

    /**
     * Returns the next element in the iteration.
     *
     * Time complexity: Amortized O(1), Worst case: O(H) where H is tree height
     *
     * @return the next element in the iteration
     * @throws NoSuchElementException if call is made without verifying pre-condition
     */
    @Override
    public E next() {
        if (!hasNext())
            throw new NoSuchElementException();
        E elem = next.getElement();
        advance();
        return elem;
    }

    /**
     * Time complexity: Amortized O(1), Worst case: O(H) where H is tree height
     */
    private void advance() {
        if (next.getRightChild() != null) {
            next = ((BTNode<E>) next.getRightChild()).furtherLeftElement();
        } else {
            BTNode<E> child = next;
            BTNode<E> parent = (BTNode<E>) next.getParent();
            while (parent != null && parent.getRightChild() == child) {
                child = parent;
                parent = (BTNode<E>) parent.getParent();
            }
            next = parent;
        }
    }

    /**
     * Restarts the iteration.
     * After rewind, if the iteration is not empty, next will return the first element.
     *
     * Time complexity: Best case: O(1) (if empty), Worst case: O(H) where H is tree height
     */
    public void rewind() {
        if (root == null)
            next = null;
        else
            next = root.furtherLeftElement();
    }
}