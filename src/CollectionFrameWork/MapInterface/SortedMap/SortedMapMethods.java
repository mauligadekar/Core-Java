package CollectionFrameWork.MapInterface.SortedMap;

import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapMethods {
    public static void main(String[] args) {

        // Instantiate SortedMap using TreeMap.
        // Keys (Integer) will automatically be sorted in ascending natural order.

        SortedMap<Integer, String> studentScores = new TreeMap<>();

        // Adding key-value pairs in random order
        studentScores.put(85, "Alice");
        studentScores.put(92, "Bob");
        studentScores.put(78, "Charlie");
        studentScores.put(95, "Diana");
        studentScores.put(88, "Evan");

        // Printing the map shows keys automatically sorted: {78=Charlie, 85=Alice, 88=Evan, 92=Bob, 95=Diana}

        System.out.println("Full SortedMap: " + studentScores);

        // 1. firstKey()
        // Returns the lowest (first) key currently in this map.
        // Throws NoSuchElementException if the map is empty.

        Integer lowestScore = studentScores.firstKey();
        System.out.println("1. Lowest Score (firstKey): " + lowestScore); // Output: 78

        // 2. lastKey()
        // Returns the highest (last) key currently in this map.
        // Throws NoSuchElementException if the map is empty.

        Integer highestScore = studentScores.lastKey();
        System.out.println("2. Highest Score (lastKey): " + highestScore); // Output: 95

        // 3. headMap(K toKey)
        // Returns a view of the portion of this map whose keys are STRICTLY LESS than 'toKey' (exclusive).
        // Changes in the returned map are reflected in the original map, and vice-versa.

        SortedMap<Integer, String> below88 = studentScores.headMap(88);
        System.out.println("3. Scores strictly below 88 (headMap): " + below88); // Output: {78=Charlie, 85=Alice}

        // 4. tailMap(K fromKey)
        // Returns a view of the portion of this map whose keys are GREATER THAN OR EQUAL to 'fromKey' (inclusive).

        SortedMap<Integer, String> atOrAbove88 = studentScores.tailMap(88);
        System.out.println("4. Scores 88 and above (tailMap): " + atOrAbove88); // Output: {88=Evan, 92=Bob, 95=Diana}

        // 5. subMap(K fromKey, K toKey)
        // Returns a view of the portion of this map whose keys range from 'fromKey' (inclusive) to 'toKey' (exclusive).
        // Throws IllegalArgumentException if fromKey > toKey.

        SortedMap<Integer, String> range80To92 = studentScores.subMap(80, 92);
        System.out.println("5. Scores from 80 to 91 (subMap): " + range80To92); // Output: {85=Alice, 88=Evan}

        // 6. comparator()
        // Returns the Comparator used to order the keys in this map,
        // or 'null' if this map uses the natural ordering of its keys (like Integer or String).

        System.out.println("6. Comparator used: " + studentScores.comparator()); // Output: null
    }
}
