package CollectionFrameWork.MapInterface.ConcurrentHashMap;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class SycnhronizedHashMap {
    public static void main(String[] args) {
        Map<String, Integer> map =
                Collections.synchronizedMap(new HashMap<>());

        map.put("A", 1);
        map.put("B", 2);

        System.out.println(map.get("A"));

        // Iterating a Synchronized HashMap (IMPORTANT)

        synchronized (map) { // Skipping the synchronized block may cause ConcurrentModificationException.
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                System.out.println(entry.getKey() + " = " + entry.getValue());
            }
        }
    }
}
