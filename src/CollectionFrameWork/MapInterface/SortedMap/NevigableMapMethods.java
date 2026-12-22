package CollectionFrameWork.MapInterface.SortedMap;

import java.util.NavigableMap;
import java.util.TreeMap;

public class NevigableMapMethods {
    public static void main(String[] args) {

        // TreeMap implements NavigableMap and automatically sorts entries by key
        NavigableMap<Integer, String> map = new TreeMap<>();
        map.put(10, "Ten");
        map.put(20, "Twenty");
        map.put(30, "Thirty");
        map.put(40, "Forty");
        map.put(50, "Fifty");

        System.out.println("Initial Map: " + map);
        // Output: {10=Ten, 20=Twenty, 30=Thirty, 40=Forty, 50=Fifty}

        // ==========================================
        // 1. CLOSEST-MATCH NAVIGATION METHODS
        // ==========================================

        // lowerKey(K key): Returns the greatest key STRICTLY LESS than the given key (key < 30), or null if none.
        System.out.println("lowerKey(30): " + map.lowerKey(30)); // Output: 20

        // floorKey(K key): Returns the greatest key LESS THAN OR EQUAL to the given key (key <= 30), or null if none.
        System.out.println("floorKey(30): " + map.floorKey(30)); // Output: 30
        System.out.println("floorKey(25): " + map.floorKey(25)); // Output: 20

        // higherKey(K key): Returns the least key STRICTLY GREATER than the given key (key > 30), or null if none.
        System.out.println("higherKey(30): " + map.higherKey(30)); // Output: 40

        // ceilingKey(K key): Returns the least key GREATER THAN OR EQUAL to the given key (key >= 30), or null if none.
        System.out.println("ceilingKey(30): " + map.ceilingKey(30)); // Output: 30
        System.out.println("ceilingKey(35): " + map.ceilingKey(35)); // Output: 40

        /*
         * NOTE: Every *Key() method above has a corresponding *Entry() counterpart:
         * lowerEntry(), floorEntry(), higherEntry(), and ceilingEntry()
         * These return a Map.Entry<K, V> object instead of just the key.
         */
        System.out.println("ceilingEntry(35): " + map.ceilingEntry(35)); // Output: 40=Forty


        // ==========================================
        // 2. ENDPOINT INSPECTION & REMOVAL
        // ==========================================

        // firstEntry() / lastEntry(): Retrieves (without removing) the lowest or highest key-value entry.
        System.out.println("firstEntry(): " + map.firstEntry()); // Output: 10=Ten
        System.out.println("lastEntry(): " + map.lastEntry());   // Output: 50=Fifty

        // pollFirstEntry(): Retrieves AND REMOVES the lowest (first) entry, or returns null if empty.
        System.out.println("pollFirstEntry(): " + map.pollFirstEntry()); // Output: 10=Ten

        // pollLastEntry(): Retrieves AND REMOVES the highest (last) entry, or returns null if empty.
        System.out.println("pollLastEntry(): " + map.pollLastEntry());   // Output: 50=Fifty

        System.out.println("Map after polling endpoints: " + map);
        // Output: {20=Twenty, 30=Thirty, 40=Forty}


        // ==========================================
        // 3. SUB-MAP & REVERSE VIEWS
        // ==========================================

        // descendingMap(): Returns a reverse-order view of the mappings.
        // Note: This is a "backed" view—changes to descendingMap() affect the original map, and vice versa.
        System.out.println("descendingMap(): " + map.descendingMap());
        // Output: {40=Forty, 30=Thirty, 20=Twenty}

        // subMap(fromKey, fromInclusive, toKey, toInclusive):
        // Returns a view of the portion of the map within the specified key range.
        // Booleans explicitly control whether boundary keys are included.
        System.out.println("subMap(20, true, 40, false): " + map.subMap(20, true, 40, false));
        // Output: {20=Twenty, 30=Thirty} (40 is excluded)

        // headMap(toKey, inclusive): Returns all entries with keys less than (or equal to, if true) toKey.
        System.out.println("headMap(30, true): " + map.headMap(30, true));
        // Output: {20=Twenty, 30=Thirty}
        // if we make a false only 20=key will get

        // tailMap(fromKey, inclusive): Returns all entries with keys greater than (or equal to, if true) fromKey.
        System.out.println("tailMap(30, false): " + map.tailMap(30, false));
        // Output: {40=Forty}
        // if we put true 30 and 40 will be print
    }
}
