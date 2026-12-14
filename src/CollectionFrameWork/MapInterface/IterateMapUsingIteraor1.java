package CollectionFrameWork.MapInterface;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class IterateMapUsingIteraor1 {
    public static void main(String[] args) {

        // Creating a map object.
        Map<String, String> map = new HashMap<>();

// Adding elements into map using put() method.
        map.put("V ", " Violet");
        map.put("I ", " Indigo");
        map.put("B ", " Blue");
        map.put("G ", " Green");
        map.put("Y ", " Yellow");
        map.put("O ", " Orange");
        map.put("R ", " Red");


// Iterating map using Iterator.
// entrySet is a method that is used to get view of entries of a map.
        Iterator<Map.Entry<String, String>> itr = map.entrySet().iterator();

        System.out.println("Iterating Entries of Map");
        while (itr.hasNext()){

            Object key = itr.next();
            System.out.println(key); // print key-value both
        }

        // Removing last entry returned by Iterator
        itr.remove(); // This method will remove last entry of a map while iterating.
        System.out.println("Entries of Map after removing: " +map.entrySet());

        // keySet is a method that is used to get view of keys of a map
        Iterator<String> itr2 = map.keySet().iterator();
        System.out.println("Iterating Keys of Map");
        while(itr2.hasNext())
        {
            Object keyView = itr2.next();
            System.out.println(keyView); // it will print only keys
        }


        // values is a method that is used to get values of keys of a map.

        Iterator<String> itr3 = map.values().iterator();
        System.out.println("Iterating Values of Map");

        while (itr3.hasNext()){

            Object vlaueView = itr3.next();
            System.out.println(vlaueView); // it will print only the values
        }
    }
}
