package dataStructures;
/**
 * Linked Node (with next)
 *
 * Space complexity: O(1) per node
 *
 * @author AED team
 * @version 1.0
 *
 * @param <E> Generic Element
 */
interface LinkedNode<E> extends InfoNode<E> {
    /**
     * Time complexity: Expected O(1)
     *
     * @return
     */
    LinkedNode<E> getNext( );

    /**
     * Time complexity: Expected O(1)
     *
     * @param newNext
     */
    void setNext(LinkedNode<E> newNext);
}