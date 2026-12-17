package CollectionFrameWork.MapInterface;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class OrderInHashMap_LinkedHash_TreeMap {
    public static void main(String[] args) {

        // Create a HashMap.
        HashMap<String, String> hmap = new HashMap<>();

// Adding entries in hash map.
        hmap.put("R", "Red");
        hmap.put("G", "Green");
        hmap.put("B", "Brown");
        hmap.put("O", "Orange");
        hmap.put("P", "Pink");

        System.out.println("Entries of HashMap: " +hmap); // {P=Pink, R=Red, B=Brown, G=Green, O=Orange}

// Create a TreeMap from the previous HashMap.
        TreeMap<String, String> tmap = new TreeMap<>(hmap);
        System.out.println("Entries in ascending order of keys: " +tmap); // {B=Brown, G=Green, O=Orange, P=Pink, R=Red}

// Create a LinkedHashMap.
        LinkedHashMap<String, String> lhmap = new LinkedHashMap<>();

        lhmap.put("R", "Red");
        lhmap.put("G", "Green");
        lhmap.put("B", "Brown");
        lhmap.put("O", "Orange");
        lhmap.put("P", "Pink");

        System.out.println("Entries in LinkedHashMap: " +lhmap); // {R=Red, G=Green, B=Brown, O=Orange, P=Pink}
    }
}

//  HashMap does not maintain the order,
//  LinkedHashMap maintains the order of entries as we inserted,
//  while TreeMap sorted entries in ascending order of its keys.