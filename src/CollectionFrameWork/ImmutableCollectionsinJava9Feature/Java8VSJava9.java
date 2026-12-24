package CollectionFrameWork.ImmutableCollectionsinJava9Feature;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Java8VSJava9 {
    public static void main(String[] args) {

        List<String> fruits = new ArrayList<>(); // java 8

      //  List<String> fruits = List.of("Apple", "Banana"); // java 9
       // Truly immutable and concise
        fruits.add("Apple");
        fruits.add("Banana");

        List<String> unmodifiableFruits = Collections.unmodifiableList(fruits);
        System.out.println(unmodifiableFruits);// [Apple, Banana]

        fruits.add("Mango");        // java 8 result [Apple, Banana, Mango]
        System.out.println(unmodifiableFruits); // UnsupportedOperationException

        // Java 8 => Still wraps a modifiable list; changes in original list affect the unmodifiable view.

    }
}
