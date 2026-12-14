package CollectionFrameWork.MapInterface;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MapMethods {
    public static void main(String[] args) {


        // Creating a HashMap
        // Integer = Employee ID (Key)
        // String = Employee Name (Value)

        Map<Integer, String> employees = new HashMap<>();

        // =====================================
        // 1. put() - Insert key-value pairs
        // =====================================

        employees.put(101, "Rahul");
        employees.put(102, "Mauli");
        employees.put(103, "Priya");
        employees.put(104, "Amit");

        System.out.println("Employees: " + employees);


        // =====================================
        // 2. putIfAbsent() - Insert only if absent
        // =====================================

        employees.putIfAbsent(101, "Sneha");
        employees.putIfAbsent(105, "Sneha");

        // 101 already exists, so Rahul is not replaced.
        // 105 does not exist, so Sneha is inserted.


        // =====================================
        // 3. get() - Retrieve value using key
        // =====================================

        String name = employees.get(102);

        System.out.println("Employee 102: " + name); // Employee 102: Mauli


        // =====================================
        // 4. getOrDefault() - Return default value
        // =====================================

        System.out.println(
                employees.getOrDefault(110, "Employee Not Found") // Employee Not Found
        );


        // =====================================
        // 5. containsKey() - Check whether key exists
        // =====================================

        System.out.println(employees.containsKey(101)); // true


        // =====================================
        // 6. containsValue() - Check whether value exists
        // =====================================

        System.out.println(employees.containsValue("Mauli")); // true


        // =====================================
        // 7. size() - Count total entries
        // =====================================

        System.out.println("Total Employees: " + employees.size()); // : 5


        // =====================================
        // 8. isEmpty() - Check whether Map is empty
        // =====================================

        System.out.println(employees.isEmpty()); // false


        // =====================================
        // 9. replace() - Update existing value
        // =====================================

        employees.replace(101, "Rahul Patil");

        // Rahul is replaced with Rahul Patil.


        // =====================================
        // 10. replace(key, oldValue, newValue)
        // =====================================

        employees.replace(102, "Mauli", "Mauli Gadekar");

        // Updates only if current value matches Mauli.


        // =====================================
        // 11. replaceAll() - Update all values
        // =====================================

        employees.replaceAll((id, empName) ->
                empName.toUpperCase()
        ); // [RAHUL PATIL, MAULI GADEKAR, SNEHA]

        // Converts all employee names into uppercase.


        // =====================================
        // 12. remove(key) - Remove using key
        // =====================================

        employees.remove(104);


        // =====================================
        // 13. remove(key, value) - Conditional removal
        // =====================================

        employees.remove(103, "PRIYA");

        // Removes only if both key and value match.

        // =====================================
        // 14. keySet() - Get all keys
        // =====================================

        Set<Integer> employeeIds = employees.keySet();

        System.out.println("Employee IDs: " + employeeIds); // Employee IDs: [101, 102, 105]


        // =====================================
        // 15. values() - Get all values
        // =====================================

        Collection<String> employeeNames = employees.values();

        System.out.println("Employee Names: " + employeeNames); // [RAHUL PATIL, MAULI GADEKAR, SNEHA]


        // =====================================
        // 16. entrySet() - Get all key-value entries
        // =====================================

        Set<Map.Entry<Integer, String>> entries =
                employees.entrySet();

        System.out.println("All Entries: " + entries); // [101=RAHUL PATIL, 102=MAULI GADEKAR, 105=SNEHA]


        // =====================================
        // 17. forEach() - Iterate through Map
        // =====================================

        employees.forEach((id, empName) -> {
            System.out.println(id + " : " + empName);
        });
//101 : RAHUL PATIL
//102 : MAULI GADEKAR
//105 : SNEHA

        // =====================================
        // 18. putAll() - Copy another Map
        // =====================================

        Map<Integer, String> newEmployees = new HashMap<>();

        newEmployees.put(106, "Kiran");
        newEmployees.put(107, "Sneha");

        employees.putAll(newEmployees);

//imp
        // =====================================
        // 19. compute() - Calculate a new value
        // =====================================

        employees.compute(101, (id, oldName) ->
                oldName + " Updated"
        );

//imp
        // =====================================
        // 20. computeIfAbsent() - Insert if absent
        // =====================================

        employees.computeIfAbsent(108, id ->
                "New Employee"
        );


        // =====================================
        // 21. computeIfPresent() - Update if present
        // =====================================

        employees.computeIfPresent(102, (id, oldName) ->
                oldName + " Updated"
        );

//imp
        // =====================================
        // 22. merge() - Combine existing and new values
        // =====================================

        employees.merge(101, " Manager",
                (oldValue, newValue) -> oldValue + newValue
        );


        // =====================================
        // 23. clear() - Remove all entries
        // =====================================

        // Uncomment to remove everything:
        // employees.clear();


        System.out.println("\nFinal Employee Map:");

        employees.forEach((id, empName) ->
                System.out.println(id + " : " + empName)
        );

    }
}
// Final Employee Map:
//101 : RAHUL PATIL Updated Manager
//102 : MAULI GADEKAR Updated
//105 : SNEHA
//106 : Kiran
//107 : Sneha
//108 : New Employee