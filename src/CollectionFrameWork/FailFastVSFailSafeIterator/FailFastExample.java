package CollectionFrameWork.FailFastVSFailSafeIterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FailFastExample {
    public static void main(String[] args) {

        List<String> list = new ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");

//        for (String s : list) {
//            if (s.equals("B")) {
//                list.remove(s);  // Structural modification => all removed we willl get emopty result
//            }
//
//        }

        // How to Use Fail-Fast Safely
       // Use iterator.remove(), not list.remove():
        // This avoids fail-fast exception because removal happens through the iterator itself.

        Iterator<String> it = list.iterator();

        while (it.hasNext()) {
            String s = it.next();
            if (s.equals("B")) {
                // Using iterator.remove() prevents fail-fast errors
                it.remove(); // Safe
            }
        }
    }
}
