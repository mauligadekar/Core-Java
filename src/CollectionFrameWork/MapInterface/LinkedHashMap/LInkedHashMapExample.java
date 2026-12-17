package CollectionFrameWork.MapInterface.LinkedHashMap;

import java.util.LinkedHashMap;

public class LInkedHashMapExample {
    public static void main(String[] args) {
        // Create a LinkedHashMap instance.
        LinkedHashMap<String, Integer> lhmap = new LinkedHashMap<>();

// Checking the size of linked hash map before adding entries.
        int size = lhmap.size();
        System.out.println("Size of LinkedHashMap before adding entries: " +size); // 0

// Checking linked hash map is empty or not before adding entries.
        boolean isEmpty = lhmap.isEmpty();
        System.out.println("Is LinkedHashMap empty: " +isEmpty); // : true

// Adding entries in linked hash map.
        lhmap.put("John", 30);
        lhmap.put("Peter", 25);
        lhmap.put("Ricky", 23);
        lhmap.put("Deep", 28);
        lhmap.put("Mark", 32);

        System.out.println("Display entries in LinkedHashMap");  // insertion order maintened
        System.out.println(lhmap); // {John=30, Peter=25, Ricky=23, Deep=28, Mark=32}

        int size2 = lhmap.size();
        System.out.println("Size of LinkedHashMap after adding entries: " +size2); // 5

// Adding null as key and value.
        lhmap.put(null, null);
        System.out.println(lhmap); // {John=30, Peter=25, Ricky=23, Deep=28, Mark=32, null=null}
    }
}
