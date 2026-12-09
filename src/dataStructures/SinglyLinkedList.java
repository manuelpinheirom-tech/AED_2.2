package dataStructures;

import java.io.Serial;

/**
 * Implementation of Singly Linked List
 *
 * Space complexity: O(N) where N is the number of elements in the list
 *
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 */
public class SinglyLinkedList<E> extends SequenceLinkedList<E> {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    public SinglyLinkedList( ) {
        super();
    }

    /**
     * Inserts the specified element at the first position in the list.
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param element to be inserted
     */
    @Override
    public void addFirst(E element) {
        //TODO: Left as an exercise.
        SinglyListNode<E> node = new SinglyListNode<>(element, (SinglyListNode<E>) head);
        if (isEmpty())
            tail = node;
        head = node;
        currentSize++;
    }

    /**
     * Inserts the specified element at the last position in the list.
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param element to be inserted
     */
    @Override
    public void addLast(E element) {
        //TODO: Left as an exercise.
        SinglyListNode<E> node = new SinglyListNode<>(element, null);
        if (isEmpty())
            head = node;
        else
            tail.setNext(node);
        tail = node;
        currentSize++;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(N) where N is the number of elements in the list
     */
    void addMiddle(int position, E element) {
        //TODO: Left as an exercise.
        SinglyListNode<E> prev = (SinglyListNode<E>) getNode(position - 1);
        SinglyListNode<E> next = (SinglyListNode<E>) prev.getNext();
        prev.setNext(new SinglyListNode<>(element, next));
        currentSize++;
    }
}