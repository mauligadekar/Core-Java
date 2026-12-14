package CollectionFrameWork.MapInterface.HashMap;

import java.util.HashMap;

public class HashMapExample5 {
    public static void main(String[] args) {
        HashMap<Character,String> hmap = new HashMap<>();

        hmap.put('R', "Red");
        hmap.put('O', "Orange");
        hmap.put('G', "Green");
        hmap.put('B', "Brown");
        hmap.put('W', "White");

// Displaying HashMap entries.
        System.out.println("Entries in HashMap: " +hmap); // {R=Red, B=Brown, G=Green, W=White, O=Orange}

// Replacing specified value for the specified key.
        Object replaceValue = hmap.replace('B', "Black");

        System.out.println("Replaced value: " +replaceValue); // Brown
        System.out.println("Updated entries in HashMap: " +hmap); // {R=Red, B=Black, G=Green, W=White, O=Orange}

        boolean replaceValue2 = hmap.replace('G', "Green", "Greenish");

        System.out.println("Is value replaced: " +replaceValue2);// true
        System.out.println(hmap); // {R=Red, B=Black, G=Greenish, W=White, O=Orange}
    }
}
