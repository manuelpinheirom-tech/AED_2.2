package dataStructures;

/**
 * Node Interface
 *
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic element
 */
interface InfoNode<E> extends Node<E> {

    /**
     * Update the element
     *
     * Time complexity: Expected O(1)
     *
     * @param elem
     */
    void setElement(E elem);
}