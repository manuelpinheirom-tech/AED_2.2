package dataStructures;

import dataStructures.exceptions.NoSuchElementException;

/**
 * SepChain Hash Table Iterator
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */

    class SepChainHTIterator<K,V> implements Iterator<Map.Entry<K,V>> {

        private final Set<Map.Entry<K, V>>[] table;

        private int nextBucket;

        private Iterator<Map.Entry<K, V>> bucketIterator;

    /**
     * Time complexity: Best O(1), Worst O(M) where M is the table capacity
     */
        public SepChainHTIterator(Set<Map.Entry<K, V>>[] table) {
            this.table = table;
            rewind();
        }

    /**
     * Time complexity: Amortized O(1), Worst case O(M) where M is the table capacity
     */
        private void findNextBucket() {
            while ((bucketIterator == null || !bucketIterator.hasNext())
                    && nextBucket < table.length) {
                Set<Map.Entry<K, V>> bucket = table[nextBucket++];
                bucketIterator = (bucket == null) ? null : bucket.iterator();
            }
        }

    /**
     * Time complexity: O(1)
     */
        @Override
        public boolean hasNext() {
            return bucketIterator != null && bucketIterator.hasNext();
        }

    /**
     * Time complexity: Amortized O(1), Worst case O(M) to find the next bucket
     */
        @Override
        public Map.Entry<K, V> next() throws NoSuchElementException {
            if (!hasNext())
                throw new NoSuchElementException();
            Map.Entry<K, V> entry = bucketIterator.next();
            findNextBucket();
            return entry;
        }

    /**
     * Time complexity: Best O(1), Worst case O(M) where M is the table capacity
     */
        @Override
        public void rewind() {
            nextBucket = 0;
            bucketIterator = null;
            findNextBucket();
        }
    }

