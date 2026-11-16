package dataStructures;
/**
 * Linked Tree
 *
 * Space complexity: O(N) where N is the number of elements in the tree
 *
 * @author AED  Team
 * @version 1.0
 * @param <E> Generic element
 */
import java.io.*;

abstract class LinkedTree<E> implements Serializable {
    @Serial
    private static final long serialVersionUID = 0L;

    /**
     * Root
     */
    transient InfoNode<E> root;

    /**
     * Number of elements
     */
    transient int currentSize;

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    public LinkedTree(){
        root=null;
        currentSize=0;
    }

    /**
     * Returns true iff the tree contains no entries.
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @return true if the tree is empty
     */
    public boolean isEmpty() {
        return currentSize==0;
    }

    /**
     * Returns the number of entries in the tree.
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @return number of elements in the tree
     */
    public int size() {
        return currentSize;
    }


    /**
     * Return the root of the tree
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     *
     * @return
     */
    InfoNode<E> root(){ return root;}

    abstract Iterator<E> iteratorLevel();

    // MANUAL SERIALIZATION

    /**
     * Time complexity: Best case: O(N), Worst case: O(N) where N is the number of elements
     */
    @Serial
    private void writeObject(ObjectOutputStream oos) throws IOException {
        writeData(oos);
        oos.writeInt(currentSize);       // write the size
        Iterator<E> it = iteratorLevel();
        while (it.hasNext()) {
            E elem = it.next();
            oos.writeObject(elem); // write each element
        }
    }

    // MANUAL DESERIALIZATION

    /**
     * Time complexity: Best case: O(N), Worst case: O(N) where N is the number of elements
     */
    @Serial
    private void readObject(ObjectInputStream ois) throws IOException, ClassNotFoundException {
        readData(ois);
        int size = ois.readInt();  // read the size
        for (int i = 0; i < size; i++) { // add each element on the list
            @SuppressWarnings("unchecked")
            E element = (E) ois.readObject();
            addElem(element);
        }
    }

    abstract void addElem(E element);

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    void writeData(ObjectOutputStream oos)
            throws IOException{
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    void readData(ObjectInputStream ois)
            throws IOException, ClassNotFoundException{
    }
}