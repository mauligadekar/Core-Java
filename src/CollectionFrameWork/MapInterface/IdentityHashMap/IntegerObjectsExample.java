package CollectionFrameWork.MapInterface.IdentityHashMap;

import java.util.IdentityHashMap;

public class IntegerObjectsExample {
    public static void main(String[] args) {

        Integer a = 1000;
        Integer b = 1000;

        IdentityHashMap<Integer, String> map = new IdentityHashMap<>();

        map.put(a, "Hello");
        map.put(b, "World");

        System.out.println(map.size()); // 2
        System.out.println(a == b); // false

        // Because a and b are two different objects in memory.
    }
}
