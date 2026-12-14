package CollectionFrameWork.MapInterface.HashMap;

import java.util.HashMap;
import java.util.Map;

public class HashMapExample {
    public static void main(String[] args) {

        // Create HashMap
        Map<Integer, String> accounts = new HashMap<>();

        // Store account number and customer name
        accounts.put(1001, "Rahul");
        accounts.put(1002, "Mauli");
        accounts.put(1003, "Priya");
        accounts.put(1004, "Amit");

        // Retrieve customer using account number
        System.out.println(accounts.get(1002)); // Mauli
    }
}
