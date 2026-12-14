package CollectionFrameWork.MapInterface.HashMap;

import java.util.HashMap;

public class HashMapExample3 {
    public static void main(String[] args) {
        HashMap<Integer, String> hmap = new HashMap<>();
        hmap.put(5, "Banana");
        hmap.put(10, "Mango");
        hmap.put(15, "Apple");

        System.out.println("Entries in HashMap: " +hmap); //  {5=Banana, 10=Mango, 15=Apple}
        System.out.println("Size of HashMap: " +hmap.size()); //  3

// Adding duplicate key in hash map.
        hmap.put(10, "Guava"); // Still hmap.size is 3.
        hmap.put(20, "Banana"); // Adding duplicate value.

        System.out.println("Updated entries in HashMap: " +hmap); // {20=Banana, 5=Banana, 10=Guava, 15=Apple}
        System.out.println("Size after adding duplicate value: " +hmap.size()); //  4
    }
}
