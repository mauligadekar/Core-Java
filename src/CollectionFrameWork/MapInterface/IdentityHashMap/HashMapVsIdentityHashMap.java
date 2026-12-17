package CollectionFrameWork.MapInterface.IdentityHashMap;

import java.util.HashMap;
import java.util.IdentityHashMap;

public class HashMapVsIdentityHashMap {
    public static void main(String[] args) {

       HashMap<String, Integer> map = new HashMap<>();
//        IdentityHashMap<String, Integer> map = new IdentityHashMap<>();

        String a = new String("hello");
        String b = new String("hello"); // if i change the content vlaue the it will 2 ouput size treat different

        map.put(a, 1);
        map.put(b, 2);

       // System.out.println(a.equals(b)); // true => check the actual content
        System.out.println(map.size()); // 1

        // HashMap treats both keys as same because a.equals(b) is true.



//        System.out.println(a == b); // false => check the object poiniting to same memory address or not
//       System.out.println(map.size()); // 2


        // IdentityHashMap treats them as different because a == b is false.
        // both object pointing to the diffreent memory address in a heap so keys considered different

    }
}
