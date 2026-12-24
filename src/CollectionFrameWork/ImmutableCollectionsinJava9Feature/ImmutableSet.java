package CollectionFrameWork.ImmutableCollectionsinJava9Feature;

import java.util.Set;

public class ImmutableSet {
    public static void main(String[] args) {

        Set<String> set = Set.of("X", "Y", "Z");

        System.out.println(set); // [X, Y, Z]

        // set.add("A"); //  UnsupportedOperationException
    }
}
