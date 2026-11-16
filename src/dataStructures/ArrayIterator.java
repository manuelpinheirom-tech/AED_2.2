package dataStructures;

import dataStructures.exceptions.NoSuchElementException;

/**
 * TwoWayIterator implementation for ArrayClass.
 *
 * Space complexity: O(1)
 */
public class ArrayIterator<T> implements TwoWayIterator<T> {
    private static final int DIFF=2;

    private final T[] elems;
    private final int counter;
    private int currentN;
    private int currentP;

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @SuppressWarnings("this-escape")
    public ArrayIterator(T[] elems, int counter) {
        this.elems = elems;
        this.counter = counter;
        rewind();
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public boolean hasPrevious() {
        return currentP >= 0;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public T previous() throws NoSuchElementException {
        if(!hasPrevious())
            throw new NoSuchElementException();
        T element = elems[currentP];
        currentN = currentP;
        currentP--;
        return element;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public void fullForward() {
        currentN = counter;
        currentP = counter - 1;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public boolean hasNext() {
        return currentN < counter;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public T next() throws NoSuchElementException {
        if(!hasNext())
            throw new NoSuchElementException();
        T element = elems[currentN];
        currentP = currentN;
        currentN++;
        return element;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public void rewind() {
        currentN = 0;
        currentP = 0;
    }

}