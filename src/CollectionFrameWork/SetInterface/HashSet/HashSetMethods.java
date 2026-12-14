package CollectionFrameWork.SetInterface.HashSet;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetMethods {
    public static void main(String[] args) {


        // 1. Create a HashSet
        // HashSet stores unique elements and does not maintain insertion order.
        HashSet<String> fruits = new HashSet<>();


        // 2. add()
        // Adds an element to the HashSet.
        // Returns false if the element already exists.
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Orange");
        fruits.add("Apple");  // Duplicate element will not be added.

        System.out.println("HashSet: " + fruits); // [Apple, Mango, Orange, Banana]


        // 3. size()
        // Returns the total number of unique elements.
        System.out.println("Size: " + fruits.size()); // 4


        // 4. contains()
        // Checks whether a particular element exists.
        // Returns true or false.
        System.out.println("Contains Apple: " + fruits.contains("Apple")); // true


        // 5. remove()
        // Removes the specified element.
        // Returns true if the element was removed.
        fruits.remove("Banana");

        System.out.println("After remove: " + fruits); // [Apple, Mango, Orange]


        // 6. isEmpty()
        // Checks whether the HashSet is empty.
        System.out.println("Is Empty: " + fruits.isEmpty()); // false


        // 7. addAll()
        // Adds all elements from another collection.
        HashSet<String> moreFruits = new HashSet<>();

        moreFruits.add("Grapes");
        moreFruits.add("Pineapple");

        fruits.addAll(moreFruits);

        System.out.println("After addAll: " + fruits); // [Apple, Grapes, Mango, Pineapple, Orange]


        // 8. containsAll()
        // Checks whether all elements of another collection exist.
        System.out.println("Contains All: " +
                fruits.containsAll(moreFruits)); //  true


        // 9. removeAll()
        // Removes all elements that are also present in another collection.
        fruits.removeAll(moreFruits);

        System.out.println("After removeAll: " + fruits); //  [Apple, Mango, Orange]


        // 10. retainAll()
        // Keeps only the common elements between two collections.
        HashSet<String> commonFruits = new HashSet<>();

        commonFruits.add("Apple");
        commonFruits.add("Mango");

        fruits.retainAll(commonFruits);

        System.out.println("After retainAll: " + fruits); //  [Apple, Mango]


        // 11. clone()
        // Creates a shallow copy of the HashSet.
        HashSet<String> copiedSet =
                (HashSet<String>) fruits.clone();

        System.out.println("Cloned HashSet: " + copiedSet); // [Mango, Apple]


        // 12. iterator()
        // Returns an Iterator to traverse elements one by one.
        Iterator<String> itr = fruits.iterator();

        System.out.println("Using Iterator:");

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }


        // 13. forEach()
        // Performs an action on every element.
        System.out.println("Using forEach:");

        fruits.forEach(System.out::println);
//Apple
//Mango

        // 14. toArray()
        // Converts HashSet elements into an array.
        Object[] arr = fruits.toArray();

        System.out.println("Using toArray:");

        for (Object element : arr) {
            System.out.println(element);
        }
// Apple
//Mango

        // 15. clear()
        // Removes all elements from the HashSet.
        fruits.clear();

        System.out.println("After clear: " + fruits); // After clear: []


        // 16. isEmpty() after clear
        System.out.println("Is Empty Now: " + fruits.isEmpty()); // true
    }
}
