package Arrays.Sorting;

import java.util.*;

public class SortUsingCollectionsForList {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(5, 3, 9, 1, 7);

        Collections.sort(list);
        System.out.println("Ascending Order: " + list);

        Collections.sort(list, Collections.reverseOrder());
        System.out.println("Descending Order: " + list);
    }
}
