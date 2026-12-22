package CollectionFrameWork.FailFastVSFailSafeIterator;

import java.util.concurrent.CopyOnWriteArrayList;

public class FailSafeExample {
    public static void main(String[] args) {

        CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();
        list.add("A");
        list.add("B");

        for (String s : list) {
            list.add("C");  // No exception
        }

        System.out.println(list);
    }
}
