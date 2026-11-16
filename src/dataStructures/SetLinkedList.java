package dataStructures;

/**
 * Set implementation using a Doubly Linked List.
 *
 * Space complexity: O(N) where N is the number of elements in the set
 *
 * @param <E> Generic Element
 */
public class SetLinkedList<E> extends LinkedList<E> implements Set<E> {

    @java.io.Serial
    private static final long serialVersionUID = 1L;

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    public SetLinkedList(){
        super();
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    void addElem(E element) {
        //TODO: Left as an exercise.
        DoublyListNode<E> newNode = new DoublyListNode<>(element, (DoublyListNode<E>) tail, null);
        if (head == null)
            head = newNode;
        else
            tail.setNext(newNode);
        tail = newNode;
        currentSize++;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(N) where N is the number of elements in the set
     */
    private DoublyListNode<E> findNode(E element) {
        DoublyListNode<E> node = (DoublyListNode<E>) head;
        while (node != null) {
            if (node.getElement().equals(element))
                return node;
            node = (DoublyListNode<E>) node.getNext();
        }
        return null;
    }

    /**
     * If there is an element in the set equals to a specified element,
     * returns the element; otherwise, returns null.
     *
     * Time complexity: Best case: O(1), Worst case: O(N) where N is the number of elements in the set
     *
     * @param element
     * @return an element in the set equals to a specified element,
     * or null otherwise
     */
    @Override
    public E get(E element) {
        //TODO: Left as an exercise.
        DoublyListNode<E> node = findNode(element);
        return (node == null) ? null : node.getElement();
    }

    /**
     * If there is an element in the set equals to a specified element,
     * returns true; otherwise, returns false.
     *
     * Time complexity: Best case: O(1), Worst case: O(N) where N is the number of elements in the set
     *
     * @param element
     * @return
     */
    @Override
    public boolean contains(E element) {
        if (isEmpty())
            return false;
        return get(element)!=null;
    }

    /**
     * Inserts the element,
     * if there is not an element in the set equals to the specified element and return true.
     * otherwise returns false
     *
     * Time complexity: Best case: O(1), Worst case: O(N) where N is the number of elements in the set
     *
     * @param element to be added
     * @return true if insert the element, otherwise false
     */
    public boolean put(E element){
        //TODO: Left as an exercise.
        if (findNode(element) != null)
            return false;
        addElem(element);
        invariant();
        return true;
    }

    /**
     * If there is an element in the set equals to the specified element
     * replace the element and return old element.
     * otherwise returns null
     *
     * Time complexity: Best case: O(1), Worst case: O(N) where N is the number of elements in the set
     *
     * @param element to be added
     * @return old element, otherwise null
     */
    @Override
    public E replace(E element) {
        //TODO: Left as an exercise.
        DoublyListNode<E> node = findNode(element);
        if (node == null)
            return null;
        E old = node.getElement();
        node.setElement(element);
        return old;
    }

    /**
     * If there is an element in the set equals to the specified element,
     * removes it from the set and returns the element;
     * otherwise, returns null.
     *
     * Time complexity: Best case: O(1), Worst case: O(N) where N is the number of elements in the set
     *
     * @param element to be removed
     * @return element removed,
     * or null if the set does not an element equals
     */
    @Override
    public E remove(E element) {
        //TODO: Left as an exercise.
        DoublyListNode<E> node = findNode(element);
        if (node == null)
            return null;

        DoublyListNode<E> prev = (DoublyListNode<E>) node.getPrevious();
        DoublyListNode<E> next = (DoublyListNode<E>) node.getNext();
        if (prev == null)
            head = next;
        else
            prev.setNext(next);

        if (next == null)
            tail = prev;
        else
            next.setPrevious(prev);
        currentSize--;
        return node.getElement();
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    private void invariant(){
        assert allDif();
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    private boolean allDif() {

        return true;
    }
}