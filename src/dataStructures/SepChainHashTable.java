package dataStructures;

import dataStructures.exceptions.NoSuchElementException;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * SepChain Hash Table
 *
 * Space complexity: O(N + M) where N is the number of entries and M is the table capacity
 *
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
public class SepChainHashTable<K,V> extends HashTable<K,V> {

    @java.io.Serial
    private static final long serialVersionUID = 1L;

    //Load factors
    static final float IDEAL_LOAD_FACTOR =0.75f;
    static final float MAX_LOAD_FACTOR =0.9f;
    private static final int NUMCOLLISION = 3;

    // The array of set.
    private transient Set<Entry<K,V>>[] table;

    /**
     * Time complexity: O(DEFAULT_CAPACITY)
     */
    public SepChainHashTable( ){
        this(DEFAULT_CAPACITY);
    }

    /**
     * Time complexity: O(capacity)
     */
    public SepChainHashTable( int capacity ){
        super();
        table = createTable(capacity);
    }

    /**
     * Time complexity: O(M) where M is the capacity
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private Set<Entry<K,V>>[] createTable(int capacity){
        Set<Entry<K,V>>[] aux;
        int arraySize = HashTable.nextPrime((int) (capacity / IDEAL_LOAD_FACTOR));
        maxSize = (int)(arraySize * MAX_LOAD_FACTOR);
        // Compiler gives a warning.
        aux = (Set<Entry<K,V>>[]) new Set[arraySize];
        for ( int i = 0; i < arraySize; i++ )
            aux[i] = new SetLinkedList<>();
        return aux;
    }

    /**
     * Time complexity: O(M) where M is the arraySize
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private Set<Entry<K,V>>[] createExactTable(int arraySize){
        Set<Entry<K,V>>[] aux;
        maxSize = (int)(arraySize * MAX_LOAD_FACTOR);
        aux = (Set<Entry<K,V>>[]) new Set[arraySize];
        for ( int i = 0; i < arraySize; i++ )
            aux[i] = new SetLinkedList<>();
        return aux;
    }

    /**
     * Time complexity: Best/Worst case O(N + M) where N is the number of elements and M is the current capacity
     */
    private void rehash() {
        //TODO: Left as an exercise.Done
        Set<Entry<K, V>>[] oldTable = table;
        table = createTable(table.length * 2);
        for (int i = 0; i < oldTable.length; i++) {
            Iterator<Entry<K, V>> it = oldTable[i].iterator();
            while (it.hasNext()) {
                Entry<K, V> e = it.next();
                int newIndex = hash(e.key());
                ((SetLinkedList<Entry<K, V>>) table[newIndex]).addElem(e);
            }
        }
    }

    /**
     * Time complexity: O(1)
     */
    // Returns the hash value of the specified key.
    int hash( K key ){
        return Math.abs( key.hashCode() ) % table.length;
    }

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * returns its value; otherwise, returns null.
     *
     * Time complexity: Best case O(1), Worst case O(N) where N is the number of collisions in the bucket
     *
     * @param key whose associated value is to be returned
     * @return value of entry in the dictionary whose key is the specified key,
     * or null if the dictionary does not have an entry with that key
     */
    @Override
    public V get(K key) {
        //TODO: Left as an exercise.Done
        int index = hash(key);
        Entry<K, V> entry = table[index].get(new Entry<>(key, null));
        return (entry == null) ? null : entry.value();
    }

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * replaces its value by the specified value and returns the old value;
     * otherwise, inserts the entry (key, value) and returns null.
     *
     * Time complexity: Best case O(1), Worst case O(N) (or O(N + M) if a rehash is triggered)
     *
     * @param key   with which the specified value is to be associated
     * @param value to be associated with the specified key
     * @return previous value associated with the key,
     * or null if the dictionary does not have an entry with that key
     */
    @Override
    public V put(K key, V value) {
        if (isFull())
            rehash();
        //TODO: Left as an exercise.
        int index = hash(key);
        Entry<K, V> newEntry = new Entry<>(key, value);
        Entry<K, V> oldEntry = table[index].replace(newEntry);
        if (oldEntry != null)
            return oldEntry.value();
        ((SetLinkedList<Entry<K, V>>) table[index]).addElem(newEntry);
        currentSize++;
        return null;
    }

    /**
     * If there is an entry in the dictionary whose key is the specified key,
     * removes it from the dictionary and returns its value;
     * otherwise, returns null.
     *
     * Time complexity: Best case O(1), Worst case O(N)
     *
     * @param key whose entry is to be removed from the map
     * @return previous value associated with the key,
     * or null if the dictionary does not an entry with that key
     */
    @Override
    public V remove(K key) {
        //TODO: Left as an exercise.
        int index = hash(key);
        Entry<K, V> removed = table[index].remove(new Entry<>(key, null));
        if (removed == null)
            return null;
        currentSize--;
        return removed.value();
    }

    /**
     * Returns an iterator of the entries in the dictionary.
     *
     * Time complexity: O(1) to create, O(M) to initialize if buckets are mostly empty
     *
     * @return iterator of the entries in the dictionary
     */
    @Override
    public Iterator<Entry<K, V>> iterator() {
        return new SepChainHTIterator<>(table);
    }

    /**
     * Time complexity: O(1)
     */
    void writeData(ObjectOutputStream oos)
            throws IOException {
        //TODO: Left as an exercise.
        oos.writeInt(table.length);
    }

    /**
     * Time complexity: O(M) where M is the table capacity
     */
    void readData(ObjectInputStream ios)
            throws IOException, ClassNotFoundException {
        //TODO: Left as an exercise.
        int capacity = ios.readInt();
        table = createExactTable(capacity);
        this.currentSize = 0;
    }

}