package Java8Features.StreamAPI6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparableAndComparator {

    public static void main(String[] args) {

        List<Integer> l = new ArrayList<>();

        l.add(10);
        l.add(20);
        l.add(50);
        l.add(60);
        l.add(9);
        l.add(7);

        // Insertion order
        System.out.println("Original List: " + l);

        // Ascending order
        Collections.sort(l);
        System.out.println("Ascending Order: " + l);

        // Descending order
        Collections.sort(l, Collections.reverseOrder());
        System.out.println("Descending Order: " + l);
    }
}