package dataStructures;

import dataStructures.exceptions.EmptyQueueException;

import java.io.Serial;

/**
 * Queue implementation using a SinglyLinkedList.
 *
 * Space complexity: O(N) where N is the number of elements in the queue
 *
 * @param <E> Generic Element
 */
public class QueueInList<E> implements Queue<E> {

    @Serial
    private static final long serialVersionUID = 1L;

    // Memory of the queue: a list.
    private final List<E> list;

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    public QueueInList() {
        list = new SinglyLinkedList<>();
    }

    /**
     * Returns true iff the queue contains no elements.
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @return true iff the queue contains no elements
     */
    @Override
    public boolean isEmpty() {
        return list.isEmpty();
    }

    /**
     * Returns the number of elements in the queue.
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @return number of elements in the queue
     */
    @Override
    public int size() {
        return list.size();
    }

    /**
     * Inserts the specified element at the rear of the queue.
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param element element to be inserted
     */
    @Override
    public void enqueue(E element) {
        list.addLast(element);
    }

    /**
     * Removes and returns the element at the front of the queue.
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @return element removed from the front of the queue
     * @throws EmptyQueueException if the queue is empty
     */
    @Override
    public E dequeue() throws EmptyQueueException {
        if (list.isEmpty()) {
            throw new EmptyQueueException();
        }
        return list.removeFirst();
    }

    /**
     * Returns the element at the front of the queue without removing it.
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @return element at the front of the queue
     * @throws EmptyQueueException if the queue is empty
     */
    @Override
    public E peek() throws EmptyQueueException {
        if (list.isEmpty()) {
            throw new EmptyQueueException();
        }
        return list.getFirst();
    }
}