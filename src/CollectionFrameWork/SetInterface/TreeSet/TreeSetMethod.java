package CollectionFrameWork.SetInterface.TreeSet;

import java.util.TreeSet;

public class TreeSetMethod {
    public static void main(String[] args) {


        // Create TreeSet
        TreeSet<Integer> numbers = new TreeSet<>();

        // 1. add(): Adds elements in sorted order
        numbers.add(50);
        numbers.add(10);
        numbers.add(40);
        numbers.add(20);
        numbers.add(30);
        numbers.add(10); // Duplicate ignored

        System.out.println("TreeSet: " + numbers); // TreeSet: [10, 20, 30, 40, 50]


        // 2. size(): Returns total elements
        System.out.println("Size: " + numbers.size()); // Size: 5


        // 3. contains(): Checks whether element exists
        System.out.println("Contains 30: " +
                numbers.contains(30)); // true


        // 4. first(): Returns smallest element
        System.out.println("First: " + numbers.first()); // 10


        // 5. last(): Returns largest element
        System.out.println("Last: " + numbers.last()); // 50


        // 6. higher(): Returns next greater element
        System.out.println("Higher than 30: " +
                numbers.higher(30)); // 40


        // 7. lower(): Returns next smaller element
        System.out.println("Lower than 30: " +
                numbers.lower(30)); // 20


        // 8. ceiling(): Returns equal or greater element
        System.out.println("Ceiling of 30: " +
                numbers.ceiling(30)); // 30


        // 9. floor(): Returns equal or smaller element
        System.out.println("Floor of 30: " +
                numbers.floor(30)); // 30


        // 10. pollFirst(): Retrieves and removes smallest
        System.out.println("Poll First: " +
                numbers.pollFirst()); // 10

        System.out.println("After pollFirst: " + numbers); // [20, 30, 40, 50]


        // 11. pollLast(): Retrieves and removes largest
        System.out.println("Poll Last: " +
                numbers.pollLast()); // 50

        System.out.println("After pollLast: " + numbers); // [20, 30, 40]


        // 12. descendingSet(): Returns reverse order view
        System.out.println("Descending: " +
                numbers.descendingSet()); // [40, 30, 20]


        // 13. headSet(): Elements smaller than 40
        System.out.println("HeadSet: " +
                numbers.headSet(40)); // [20, 30]


        // 14. tailSet(): Elements greater than or equal to 20
        System.out.println("TailSet: " +
                numbers.tailSet(20)); // [20, 30, 40]


        // 15. subSet(): Elements from 20 (inclusive) ==> 20 included
        // to 50 (exclusive) => 50 skiped
        System.out.println("SubSet: " +
                numbers.subSet(20, 50)); // [20, 30, 40]


        // 16. remove(): Removes specified element
        numbers.remove(30);

        System.out.println("After remove: " + numbers); //  [20, 40]


        // 17. isEmpty(): Checks whether set is empty
        System.out.println("Is Empty: " + numbers.isEmpty()); //  false


        // 18. clear(): Removes all elements
        numbers.clear();

        System.out.println("After clear: " + numbers); // []
    }
}
