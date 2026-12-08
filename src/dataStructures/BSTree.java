package dataStructures;

import dataStructures.exceptions.EmptyMapException;
import dataStructures.Map.Entry;

import java.io.*;

/**
 * Binary Search Tree Sorted Map
 *
 * Space complexity: O(N) where N is the number of entries in the tree
 *
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
public class BSTree<K extends Comparable<K>,V> extends BTree<Entry<K,V>> implements SortedMap<K,V> {
    /**
     * Comparator
     */
    private Comparator<K> comparator;

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * Default comparator
     *
     * @param <K>
     */
    static class DefaultComparator<K extends Comparable<K>> implements Comparator<K> {
        @Serial
        private static final long serialVersionUID = 1L;

        /**
         * Time complexity: Best case: O(1), Worst case: O(1)
         */
        public int compare(K a, K b)  {
            return a.compareTo(b);
        }
    }

    /**
     * Compares two keys using the tree's comparator.
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    protected int compare(K a, K b) {
        return comparator.compare(a, b);
    }

    /**
     * Constructors
     *
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    public BSTree(){
        super();
        comparator= new DefaultComparator<>();
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    public BSTree(Comparator<K> compare){
        super();
        comparator = compare;
    }

    /**
     * Returns the entry with the smallest key in the map.
     *
     * Time complexity: Best case: O(1), Worst case: O(H) where H is the height of the tree (O(N) if completely unbalanced)
     *
     * @return
     * @throws EmptyMapException
     */
    public Entry<K, V> minEntry() {
        if (isEmpty())
            throw new EmptyMapException();
        return furtherLeftElement().getElement();
    }

    /**
     * Returns the entry with the largest key in the map.
     *
     * Time complexity: Best case: O(1), Worst case: O(H) where H is the height of the tree (O(N) if completely unbalanced)
     *
     * @return
     * @throws EmptyMapException
     */
    public Entry<K, V> maxEntry() {
        if (isEmpty())
            throw new EmptyMapException();
        return furtherRightElement().getElement();
    }

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * returns its value; otherwise, returns null.
     *
     * Time complexity: Best case: O(1), Worst case: O(H) where H is the height of the tree (O(N) if completely unbalanced)
     *
     * @param key whose associated value is to be returned
     * @return value of entry in the dictionary whose key is the specified key,
     * or null if the dictionary does not have an entry with that key
     */
    public V get(K key) {
        //TODO: Left as an exercise.
        BTNode<Entry<K,V>> node = (BTNode<Entry<K,V>>) root;
        while (node != null) {
            int comp = comparator.compare(key, node.getElement().key());
            if (comp == 0) {
                return node.getElement().value();
            }else if (comp > 0) {
                node = (BTNode<Entry<K, V>>) node.getRightChild();
            }else{
                node = (BTNode<Entry<K, V>>) node.getLeftChild();
            }
        }
        return null;
    }


    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * replaces its value by the specified value and returns the old value;
     * otherwise, inserts the entry (key, value) and returns null.
     *
     * Time complexity: Best case: O(1), Worst case: O(H) where H is the height of the tree (O(N) if completely unbalanced)
     *
     * @param key   with which the specified value is to be associated
     * @param value to be associated with the specified key
     * @return previous value associated with key,
     * or null if the dictionary does not have an entry with that key
     */
    public V put(K key, V value) {
        //TODO: Left as an exercise.
        BTNode<Entry<K,V>> current = (BTNode<Entry<K,V>>) root;
        BTNode<Entry<K,V>> parent = null;
        int comp = 0;

        while (current != null) {
            comp = comparator.compare(key, current.getElement().key());
            if (comp == 0) {
                V oldValue = current.getElement().value();
                current.setElement(new Entry<>(key, value));
                return oldValue;
            }
            parent = current;
            if (comp < 0)
                current = (BTNode<Entry<K,V>>) current.getLeftChild();
            else
                current = (BTNode<Entry<K,V>>) current.getRightChild();
        }

        BTNode<Entry<K,V>> newNode = new BTNode<>(new Entry<>(key, value), parent);

        if (parent == null)
            root = newNode;
        else if (comp < 0)
            parent.setLeftChild(newNode);
        else
            parent.setRightChild(newNode);

        currentSize++;
        return null;
    }


    /**
     * If there is an entry in the map whose key is the specified key,
     * removes it from the map and returns its value;
     * otherwise, returns null.
     *
     * Time complexity: Best case: O(1), Worst case: O(H) where H is the height of the tree (O(N) if completely unbalanced)
     *
     * @param key whose entry is to be removed from the map
     * @return previous value associated with key,
     * or null if the dictionary does not an entry with that key
     */
    public V remove(K key) {
        //TODO: Left as an exercise.
        return removeNode((BTNode<Entry<K,V>>) root, key);
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(H) where H is the height of the tree
     */
    private V removeNode(BTNode<Entry<K,V>> node, K key) {
        if (node == null)
            return null;
        int comp = comparator.compare(key, node.getElement().key());
        if (comp < 0)
            return removeNode((BTNode<Entry<K,V>>) node.getLeftChild(), key);
        if (comp > 0)
            return removeNode((BTNode<Entry<K,V>>) node.getRightChild(), key);
        V oldValue = node.getElement().value();
        deleteNode(node);
        currentSize--;
        return oldValue;
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(H) where H is the height of the subtree
     */
    private void deleteNode(BTNode<Entry<K,V>> node) {
        if (node.getLeftChild() != null && node.getRightChild() != null) {
            BTNode<Entry<K,V>> succ = ((BTNode<Entry<K,V>>) node.getRightChild()).furtherLeftElement();
            node.setElement(succ.getElement());
            deleteNode(succ);
            return;
        }
        BTNode<Entry<K,V>> child = (BTNode<Entry<K,V>>) (node.getLeftChild() != null
                ? node.getLeftChild() : node.getRightChild());
        replaceInParent(node, child);
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    private void replaceInParent(BTNode<Entry<K,V>> node, BTNode<Entry<K,V>> replacement) {
        BTNode<Entry<K,V>> parent = (BTNode<Entry<K,V>>) node.getParent();
        if (replacement != null)
            replacement.setParent(parent);
        if (parent == null)
            root = replacement;
        else if (parent.getLeftChild() == node)
            parent.setLeftChild(replacement);
        else
            parent.setRightChild(replacement);
    }

    /**
     * Returns an iterator of the entries in the dictionary.
     *
     * Time complexity: Best case: O(H), Worst case: O(H) to initialize where H is tree height
     *
     * @return iterator of the entries in the dictionary
     */
    public Iterator<Entry<K, V>> iterator() {
        return new InOrderIterator<>((BTNode<Entry<K,V>>) root);
    }

    //Manual Serialization

    /**
     * Time complexity: Best case: O(1), Worst case: O(1) to initialize
     */
    Iterator<Entry<K, V>> iteratorLevel() {
        return new BreadthIterator<>((BTNode<Entry<K,V>>)root);
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(H)
     */
    void addElem(Entry<K, V> element) {
        put(element.key(),element.value());
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    void writeData(ObjectOutputStream oos) throws IOException {
        oos.writeObject(comparator);
    }

    /**
     * Time complexity: Best case: O(1), Worst case: O(1)
     */
    void readData(ObjectInputStream ois)
            throws IOException, ClassNotFoundException {
        @SuppressWarnings("unchecked")
        Comparator<K> c = (Comparator<K>) ois.readObject();
        comparator = c;    }

}