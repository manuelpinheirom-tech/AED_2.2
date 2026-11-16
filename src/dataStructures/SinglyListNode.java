package dataStructures;
import java.io.Serial;
import java.io.Serializable;

/**
 * Singly List Node Implementation
 *
 * Space complexity: O(1) per node
 *
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 */
@SuppressWarnings("serial")
class SinglyListNode<E> implements LinkedNode<E> {

    @java.io.Serial
    private static final long serialVersionUID = 1L;

    /**
     * Element stored in the node.
     */
    private E element;

    /**
     * (Pointer to) the next node.
     */
    private LinkedNode<E> next;

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param theElement The element to be contained in the node
     * @param theNext the next node
     */
    public SinglyListNode( E theElement, SinglyListNode<E> theNext ) {
        element = theElement;
        next = theNext;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param theElement to be contained in the node
     */
    public SinglyListNode( E theElement ) {
        this(theElement, null);
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @return the element contained in the node
     */
    public E getElement( ) {
        return element;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @return the next node
     */
    public LinkedNode<E> getNext( ) {
        return next;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param newElement New element to replace the current element
     */
    public void setElement( E newElement ) {
        element = newElement;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param newNext node to replace the next node
     */
    public void setNext( LinkedNode<E> newNext ) {
        next = newNext;
    }
}