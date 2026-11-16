package dataStructures;

import dataStructures.exceptions.EmptyQueueException;
import dataStructures.exceptions.FullQueueException;

/**
 * Space complexity: O(N) where N is the capacity of the queue
 */
class QueueInArray<E> implements Queue<E> {
    @java.io.Serial
    private static final long serialVersionUID = 1L;

    // Default capacity of the stack.
    static final int DEFAULTCAPACITY = 1000;
    private final List<E> elements;
    private final int capacity;

    /**
     * Time complexity: O(1) or O(DEFAULTCAPACITY) depending on List implementation
     */
    public QueueInArray( ){
        elements = new ArrayClass<>(DEFAULTCAPACITY);
        capacity=DEFAULTCAPACITY;
    }

    /**
     * Time complexity: O(1) or O(capacity) depending on List implementation
     */
    public QueueInArray(int capacity){
        elements = new ArrayClass<>(capacity);
        this.capacity=capacity;
    }

    /**
     * Time complexity: O(1)
     */
    //TODO: Left as an exercise.
    private boolean isFull() {
        return elements.size() == capacity;
    }

    /**
     * Time complexity: O(1)
     */
    @Override
    public boolean isEmpty() {
        return elements.isEmpty();
    }

    /**
     * Time complexity: O(1)
     */
    @Override
    public int size() {
        return elements.size();
    }

    /**
     * Time complexity: Amortized O(1)
     */
    @Override
    public void enqueue(E element) {
        if (isFull())
            throw new FullQueueException();
        elements.addLast(element);
    }

    /**
     * Time complexity: O(1)
     */
    @Override
    public E peek() {
        return elements.getFirst();
    }

    /**
     * Time complexity: Amortized O(1) or O(N) depending on List implementation (O(N) for typical array-based removeFirst)
     */
    @Override
    public E dequeue() {
        if (isEmpty())
            throw new EmptyQueueException();
        return elements.removeFirst();
    }
}