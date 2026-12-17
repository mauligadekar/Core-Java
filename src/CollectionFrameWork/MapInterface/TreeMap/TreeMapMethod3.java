package CollectionFrameWork.MapInterface.TreeMap;

import java.util.TreeMap;

public class TreeMapMethod3 {
    public static void main(String[] args) {
        TreeMap<Integer, String> tmap = new TreeMap<>();

        tmap.put(25, "John");
        tmap.put(22, "Shubh");
        tmap.put(30, "Ricky");
        tmap.put(35, "Peter");
        tmap.put(18, "Johnson");

        System.out.println("ceilingEntry: " +tmap.ceilingEntry(32)); // 35=Peter
        System.out.println("ceilingKey: " +tmap.ceilingKey(32)); //  35

        System.out.println("firstEntry: " +tmap.firstEntry()); // 18=Johnson
        System.out.println("lastEntry: " +tmap.lastEntry()); // 35=Peter

        System.out.println("floorEntry: " +tmap.floorEntry(31)); // 30=Ricky
        System.out.println("HigherEntry: " +tmap.higherEntry(30)); //  35=Peter
        System.out.println("LowerEntry: " +tmap.lowerEntry(30)); //  25=John

        System.out.println("pollFirstEntry: " +tmap.pollFirstEntry()); //  18=Johnson
        System.out.println("pollLastEntry: " +tmap.pollLastEntry()); //  35=Peter
    }
}
