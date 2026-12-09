package dataStructures.tests;

import dataStructures.Iterator;
import dataStructures.Map;
import dataStructures.SepChainHashTable;
import dataStructures.exceptions.NoSuchElementException;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import static org.junit.jupiter.api.Assertions.*;

public class SepChainHashTableTest {

    private record CollidingKey(String id, int forcedHash) {
        @Override
        public int hashCode() {
            return forcedHash;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof CollidingKey other)) return false;
            return this.id.equals(other.id);
        }
    }

    private <K, V> void assertInvariant(SepChainHashTable<K, V> table) {
        assertEquals(table.size() == 0, table.isEmpty());

        Iterator<Map.Entry<K, V>> it = table.iterator();
        int count = 0;
        Object[] seenKeys = new Object[table.size()];

        while (it.hasNext()) {
            Map.Entry<K, V> entry = it.next();
            assertNotNull(entry);
            assertNotNull(entry.key());
            assertEquals(entry.value(), table.get(entry.key()));

            for (int i = 0; i < count; i++) {
                assertNotEquals(seenKeys[i], entry.key());
            }
            seenKeys[count++] = entry.key();
        }

        assertEquals(table.size(), count);
        assertThrows(NoSuchElementException.class, it::next);
    }

    @Test
    public void testEmptyHashTable() {
        SepChainHashTable<String, Integer> table = new SepChainHashTable<>();
        assertTrue(table.isEmpty());
        assertEquals(0, table.size());
        assertNull(table.get("missing"));
        assertNull(table.remove("missing"));
        assertInvariant(table);
    }

    @Test
    public void testPutAndReplaceValue() {
        SepChainHashTable<String, String> table = new SepChainHashTable<>();

        assertNull(table.put("k1", "v1"));
        assertEquals(1, table.size());
        assertEquals("v1", table.get("k1"));
        assertInvariant(table);

        assertEquals("v1", table.put("k1", "v2"));
        assertEquals(1, table.size());
        assertEquals("v2", table.get("k1"));
        assertInvariant(table);

        assertEquals("v2", table.put("k1", null));
        assertEquals(1, table.size());
        assertNull(table.get("k1"));
        assertInvariant(table);

        assertNull(table.put("k1", "v3"));
        assertEquals(1, table.size());
        assertEquals("v3", table.get("k1"));
        assertInvariant(table);
    }

    @Test
    public void testCollisionsInSameBucket() {
        SepChainHashTable<CollidingKey, Integer> table = new SepChainHashTable<>(20);
        CollidingKey k1 = new CollidingKey("A", 42);
        CollidingKey k2 = new CollidingKey("B", 42);
        CollidingKey k3 = new CollidingKey("C", 42);
        CollidingKey kMissing = new CollidingKey("D", 42);

        assertNull(table.put(k1, 100));
        assertNull(table.put(k2, 200));
        assertNull(table.put(k3, 300));
        assertEquals(3, table.size());
        assertInvariant(table);

        assertEquals(Integer.valueOf(100), table.get(k1));
        assertEquals(Integer.valueOf(200), table.get(k2));
        assertEquals(Integer.valueOf(300), table.get(k3));
        assertNull(table.get(kMissing));

        assertEquals(Integer.valueOf(200), table.put(k2, 250));
        assertEquals(Integer.valueOf(250), table.get(k2));
        assertEquals(3, table.size());
        assertInvariant(table);

        assertEquals(Integer.valueOf(250), table.remove(k2));
        assertNull(table.get(k2));
        assertEquals(Integer.valueOf(100), table.get(k1));
        assertEquals(Integer.valueOf(300), table.get(k3));
        assertEquals(2, table.size());
        assertInvariant(table);

        assertEquals(Integer.valueOf(100), table.remove(k1));
        assertEquals(Integer.valueOf(300), table.remove(k3));
        assertTrue(table.isEmpty());
        assertInvariant(table);
    }

    @Test
    public void testRehashPreservesAllElementsAndInvariants() {
        SepChainHashTable<Integer, String> table = new SepChainHashTable<>(2);
        int totalElements = 100;

        for (int i = 0; i < totalElements; i++) {
            assertNull(table.put(i, "val_" + i));
            assertEquals(i + 1, table.size());
        }
        assertInvariant(table);

        for (int i = 0; i < totalElements; i++) {
            assertEquals("val_" + i, table.get(i));
        }

        for (int i = 0; i < totalElements; i += 2) {
            assertEquals("val_" + i, table.remove(i));
            assertNull(table.get(i));
        }
        assertEquals(totalElements / 2, table.size());
        assertInvariant(table);

        for (int i = 1; i < totalElements; i += 2) {
            assertEquals("val_" + i, table.get(i));
        }
    }

    @Test
    public void testNegativeHashCodeHandling() {
        SepChainHashTable<CollidingKey, String> table = new SepChainHashTable<>(10);
        CollidingKey negativeKey = new CollidingKey("neg", -99999);

        assertNull(table.put(negativeKey, "value"));
        assertEquals("value", table.get(negativeKey));
        assertInvariant(table);
        assertEquals("value", table.remove(negativeKey));
        assertInvariant(table);
    }

    @Test
    @SuppressWarnings("unchecked")
    public void testSerializationRoundTrip() throws Exception {
        SepChainHashTable<Integer, String> table = new SepChainHashTable<>(4);
        for (int i = 0; i < 30; i++) {
            table.put(i, "val_" + i);
        }
        table.remove(5);
        table.remove(15);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(baos)) {
            oos.writeObject(table);
        }

        SepChainHashTable<Integer, String> restored;
        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(baos.toByteArray()))) {
            restored = (SepChainHashTable<Integer, String>) ois.readObject();
        }

        assertEquals(table.size(), restored.size());
        assertInvariant(restored);
        assertNull(restored.get(5));
        assertNull(restored.get(15));
        for (int i = 0; i < 30; i++) {
            if (i != 5 && i != 15) {
                assertEquals("val_" + i, restored.get(i));
            }
        }
        assertNull(restored.put(99, "val_99"));
        assertEquals("val_99", restored.get(99));
        assertInvariant(restored);
    }
}
