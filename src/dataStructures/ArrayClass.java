package dataStructures;

import dataStructures.exceptions.InvalidPositionException;
import dataStructures.exceptions.NoSuchElementException;

import java.io.Serial;
import java.io.Serializable;

/**
 * ArrayClass implementation of a List.
 *
 * Space complexity: O(N), where N is the capacity of the array.
 */
@SuppressWarnings("serial")
public class ArrayClass<E> implements List<E>, Serializable {
    private static final int SIZE = 50;
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Array of elements E.
     */
    private E[] elems;

    /**
     * Number of elements on an array.
     */
    private int counter;

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @param dimension
     */
    @SuppressWarnings("unchecked")
    public ArrayClass(int dimension) {
        elems = (E[]) new Object[dimension];
        counter = 0;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public boolean isEmpty() {
        return counter == 0;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public int size() {
        return counter;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public Iterator<E> iterator() {
        return new ArrayIterator<E>(elems,  counter);
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public E getFirst() throws NoSuchElementException {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return elems[0];
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public E getLast() throws NoSuchElementException {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return elems[counter - 1];
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public E get(int position) throws InvalidPositionException {
        if (position < 0 || position >= counter) {
            throw new InvalidPositionException();
        }
        return elems[position];
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(N), where N is the number of elements
     */
    @Override
    public int indexOf(E element) {
        for(int i = 0;i < counter; i++ ){
            if(elems[i].equals(element)){
                return i;
            }
        }
        return -1;
    }

    /**
     * Time complexity: Best case: O(N), Worst case: O(N), where N is the number of elements
     */
    @Override
    public void addFirst(E element) {
        for(int i = counter; i > 0; i--){
            elems[i] = elems[i-1];
        }
        elems[0] = element;
        counter++;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public void addLast(E element) {
        elems[counter++] = element;
    }

    /**
     * Time complexity: Best case: O(1) (if added at the end), Worst case: O(N) (if added at the beginning)
     */
    @Override
    public void add(int position, E element) throws InvalidPositionException {
        for(int i = counter; i > position; i--){
            elems[i] = elems[i-1];
        }
        elems[position] = element;
        counter++;
    }

    /**
     * Time complexity: Best case: O(N), Worst case: O(N), where N is the number of elements
     */
    @Override
    public E removeFirst() throws NoSuchElementException {
        E element = elems[0];
        for(int i = counter; i > 0; i--){
            elems[i] = elems[i-1];
        }
        return element;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    @Override
    public E removeLast() throws NoSuchElementException {
        E element = elems[counter - 1];
        elems[counter - 1] = null;
        counter--;
        return element;
    }

    /**
     * Time complexity: Best case: O(1) (if removed at the end), Worst case: O(N) (if removed at the beginning)
     */
    @Override
    public E remove(int position) throws InvalidPositionException {
        E element = elems[position];
        for(int i = position; i < counter; i++){
            elems[i] = elems[i+1];
        }
        return element;
    }
}