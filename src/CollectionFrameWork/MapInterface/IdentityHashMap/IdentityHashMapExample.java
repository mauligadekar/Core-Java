package CollectionFrameWork.MapInterface.IdentityHashMap;

import java.util.IdentityHashMap;

public class IdentityHashMapExample {
    public static void main(String[] args) {

        IdentityHashMap<String, String> map = new IdentityHashMap<>();

        String key1 = new String("A");
        String key2 = new String("A");  // same content, different object

        map.put(key1, "Apple");
        map.put(key2, "Ant");  // treated as different key

        System.out.println(map); // {A=Apple, A=Ant}
        System.out.println("Size: " + map.size()); //2
    }
}

//Even though both keys have the same content, they are stored as different keys because:

//key1 == key2 → false
//key1.equals(key2) → true

//IdentityHashMap uses the first one (reference equality).