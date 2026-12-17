package CollectionFrameWork.MapInterface.TreeMap;

import java.util.TreeMap;

public class TreeMapMethod1 {
    public static void main(String[] args) {

        TreeMap<String, Integer> tmap = new TreeMap<>();
        int size = tmap.size();
        System.out.println("Size of TreeMap before adding entries: " +size); // 0

        boolean isEmpty = tmap.isEmpty();
        System.out.println("Is TreeMap empty: " +isEmpty); // True

        // Adding entries in tree map.
        tmap.put("John", 25);
        tmap.put("Ricky", 22);
        tmap.put("Deep", 28);
        tmap.put("Mark", 20);
        tmap.put("Peter", 30);

        System.out.println("Entries in ascending order: " +tmap); // {Deep=28, John=25, Mark=20, Peter=30, Ricky=22}
        tmap.remove("Mark");
        System.out.println("Entries of TreeMap after removing: " +tmap); // {Deep=28, John=25, Peter=30, Ricky=22}

        tmap.replace("Peter", 18);
        System.out.println("Updated enrties of TreeMap: " +tmap); // {Deep=28, John=25, Peter=18, Ricky=22}

    }
}
