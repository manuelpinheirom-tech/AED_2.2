package dataStructures;

import java.io.Serializable;

/**
 * Queue Abstract Data Type
 * Includes description of general methods for the Queue with the FIFO discipline.
 *
 * Space complexity: O(N) where N is the number of elements (depends on implementation)
 *
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 */
public interface Queue <E> extends Serializable {
    /**
     * Returns true iff the queue contains no elements.
     *
     * Time complexity: Expected O(1)
     *
     * @return true if the queue is empty
     */
    boolean isEmpty( );

    /**
     * Returns the number of elements in the queue.
     *
     * Time complexity: Expected O(1)
     *
     * @return the number of elements
     */
    int size( );

    /**
     * Inserts the specified element at the rear of the queue.
     *
     * Time complexity: Expected O(1)
     *
     * @param element to be inserted
     */
    void enqueue( E element );

    /**
     * Returns the element at the front of the queue.
     *
     * Time complexity: Expected O(1)
     *
     * @return the element at the front
     */
    E peek();

    /**
     * Removes and returns the element at the front of the queue.
     *
     * Time complexity: Expected O(1)
     *
     * @return the element removed from the front
     */
    E dequeue( );
}