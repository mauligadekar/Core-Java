package CollectionFrameWork.MapInterface.ConcurrentHashMap;

import java.util.concurrent.ConcurrentHashMap;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapExample2 {
    public static void main(String[] args) {

        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();

        map.put("Java", 1);
        map.put("Python", 2);
        map.putIfAbsent("C++", 3);

        System.out.println(map.get("Python")); // 2

        map.replace("Java", 1, 10);
        map.remove("C++");

        for (var entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }
}
