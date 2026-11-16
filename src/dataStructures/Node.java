package dataStructures;

import java.io.Serializable;

/**
 * Node Interface
 *
 * Space complexity: O(1) auxiliary space per node
 *
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 */
public interface Node<E> extends Serializable {
    /**
     * Time complexity: Expected O(1)
     *
     * @return the element
     */
    E getElement();
}