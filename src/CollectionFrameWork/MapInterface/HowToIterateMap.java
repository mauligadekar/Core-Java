package CollectionFrameWork.MapInterface;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class HowToIterateMap {
    public static void main(String[] args) {

        Map<Integer, String> employees = new HashMap<>();

        employees.put(101, "Rahul");
        employees.put(102, "Mauli");
        employees.put(103, "Priya");

        //1. Using keySet() => get all the keys

//        for(int key : employees.keySet()){
//            System.out.println(key + ":" +employees.get(key));
//        }

       //2. Using entrySet() => get all the key-value entries

//       for ( Map.Entry <Integer, String> entry: employees.entrySet()){
//
//            System.out.println(entry.getKey() + " : " + entry.getValue());
//        }
//    }

        // 3. Using forEach() JDK 1.8
//
//        employees.forEach((key, value)->{
//
//            System.out.println(key + " : " + value);
//        });

       // 4. using Iterator

        Iterator<Map.Entry<Integer, String>> itr = employees.entrySet().iterator();

        while (itr.hasNext()){

            Map.Entry<Integer, String> entry = itr.next();

            System.out.println(entry.getKey() + ":" +entry.getValue());
        }
    }
}

// 1. getKey(): It is used to retrieve the key for a map entry. Its return type is key.
//2. getValue(): It is used to get the value for a map entry. Its return type is value.
//3. entrySet(): view all entries of a map.

// => Map.Entry<K,V> is an interface,  used to work on the entry in the map.
//    It returns a collection view of the map

// For iterating over both keys and values, prefer entrySet(). It avoids looking up each value again using its key.