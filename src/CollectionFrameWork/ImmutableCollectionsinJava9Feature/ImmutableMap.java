package CollectionFrameWork.ImmutableCollectionsinJava9Feature;

import java.util.Map;

public class ImmutableMap {
    public static void main(String[] args) {

        Map<Integer, String> map = Map.of(1, "One", 2, "Two", 3, "Three");

        System.out.println(map); // {1=One, 2=Two, 3=Three}

        // map.put(4, "Four"); //  UnsupportedOperationException
    }
}
