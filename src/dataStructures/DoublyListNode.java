package dataStructures;

import java.io.Serializable;

/**
 * Double List Node Implementation
 *
 * Space complexity: O(1) per node
 *
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 */
class DoublyListNode<E> extends SinglyListNode<E> implements Serializable {
    @java.io.Serial
    private static final long serialVersionUID = 1L;

    /**
     * (Pointer to) the previous node.
     */
    private LinkedNode<E> previous;

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param theElement The element to be contained in the node
     * @param thePrevious the previous node
     * @param theNext the next node
     */
    public DoublyListNode(E theElement, DoublyListNode<E> thePrevious, DoublyListNode<E> theNext) {
        super(theElement, theNext);
        this.previous = thePrevious;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param theElement to be contained in the node
     */
    public DoublyListNode(E theElement) {
        super(theElement);
        this.previous = null;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @return the previous node
     */
    public LinkedNode<E> getPrevious() {
        return previous;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param newPrevious node to replace the current previous node
     */
    public void setPrevious(LinkedNode<E> newPrevious) {
        this.previous = newPrevious;
    }
}