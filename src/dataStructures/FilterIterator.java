package dataStructures;

import dataStructures.exceptions.NoSuchElementException;

/**
 * Iterator Abstract Data Type with Filter
 * Includes description of general methods for one way iterator.
 * @author AED  Team
 * Space complexity: O(1) auxiliary space
 * @version 1.0
 * @param <E> Generic Element
 *
 */
public class FilterIterator<E> implements Iterator<E> {
    /**
     *  Iterator of elements to filter.
     */
    private final Iterator<E> iterator;
    /**
     *  Filter.
     */
    private final Predicate<E> filter;
    /**
     * Node with the next element in the iteration.
     */
    private E nextToReturn;

    /**
     * Time complexity: Best case: O(1), Worst case: O(N) where N is the remaining elements in the underlying iterator
     *
     * @param it to be iterated
     * @param criterion filter
     */
    public FilterIterator(Iterator<E> it, Predicate<E> criterion) {
        //TODO: Left as an exercise.
        iterator = it;
        filter = criterion;
    }

    /**
     * Returns true if next would return an element
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @return true iff the iteration has more elements
     */
    public boolean hasNext() {
        return nextToReturn!=null;
    }

    /**
     * Returns the next element in the iteration.
     *
     * Time complexity: Best case: O(1), Worst case: O(N) where N is the remaining elements in the underlying iterator
     *
     * @return the next element in the iteration
     * @throws NoSuchElementException if call is made without verifying pre-condition
     */
    public E next() {
        //TODO: Left as an exercise.
        return iterator.next();
    }
    /**
     * Restarts the iteration.
     * After rewind, if the iteration is not empty, next will return the first element.
     *
     * Time complexity: Best case: O(1), Worst case: O(N)
     */
    public void rewind() {
        //TODO: Left as an exercise.
        iterator.rewind();
    }
}
