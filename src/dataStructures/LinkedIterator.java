package dataStructures;

import dataStructures.exceptions.NoSuchElementException;

/**
 * Implementation of an Iterator for Linked List
 *
 * Space complexity: O(1) auxiliary space
 *
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic Element
 *
 */

class LinkedIterator<E>  implements Iterator<E> {
    /**
     * First node of the list.
     */
    private final LinkedNode<E> first;
    /**
     * Node with the next element in the iteration.
     */
    LinkedNode<E> nextToReturn;

    /**
     * SinglyIterator constructor
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param first Node with the first element of the iteration
     */
    public LinkedIterator(LinkedNode<E> first) {
        this.first=first;
        nextToReturn=first;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    //TODO: Left as an exercise.
    @Override
    public boolean hasNext() {
        return nextToReturn!=null;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public E next() throws NoSuchElementException {
        if(!hasNext()){
            throw new NoSuchElementException();
        }
        E elem=nextToReturn.getElement();
        nextToReturn=nextToReturn.getNext();
        return elem;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public void rewind() {
        nextToReturn=first;
    }
}