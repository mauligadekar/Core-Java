package CollectionFrameWork.MapInterface.TreeMap;

import java.util.TreeMap;

public class TreeMapMethod4 {
    public static void main(String[] args) {

        TreeMap<Integer, String> tmap = new TreeMap<>();

        tmap.put(25, "John");
        tmap.put(22, "Shubh");
        tmap.put(30, "Ricky");
        tmap.put(35, "Peter");
        tmap.put(18, "Johnson");
        System.out.println("Sorted tree map: " +tmap); //  {18=Johnson, 22=Shubh, 25=John, 30=Ricky, 35=Peter}

       // Use methods of NavigableMap interface.
        System.out.println("Descending order of tree map: " +tmap.descendingMap()); // {35=Peter, 30=Ricky, 25=John, 22=Shubh, 18=Johnson}

        // Returns entries whose keys are less than or equal to the specified key.
        System.out.println("headMap: "+tmap.headMap(22,true)); //  {18=Johnson, 22=Shubh}

        // Returns entries whose keys are greater than or equal to the specified key.
        System.out.println("tailMap: "+tmap.tailMap(22,true));  // {22=Shubh, 25=John, 30=Ricky, 35=Peter}

        // Returns entries exists in between the specified key.
        System.out.println("subMap: "+tmap.subMap(18, false, 35, true)); // {22=Shubh, 25=John, 30=Ricky, 35=Peter}
        System.out.println("\n");

    }
}
