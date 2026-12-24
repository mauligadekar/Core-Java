package CollectionFrameWork.ImmutableCollectionsinJava9Feature;

import java.util.List;

public class ImmutableList {
    public static void main(String[] args) {

        List<String> list = List.of("A", "B", "C");

        System.out.println(list); // [A, B, C]

        // list.add("D"); //  Throws UnsupportedOperationException
        // list.remove("A"); //  Throws UnsupportedOperationException

    }
}

