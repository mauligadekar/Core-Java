package Arrays.Sorting;

import java.util.Arrays;
import java.util.Collections;

public class UseBuildInMethodwithObjectArray {
    public static void main(String[] args) {

        Integer[] numbers = {42, 23, 4, 16, 8, 15};

        Arrays.sort(numbers); // Ascending order
        System.out.println("Ascending Order: " + Arrays.toString(numbers));

        Arrays.sort(numbers, Collections.reverseOrder()); // Descending order
        System.out.println("Descending Order: " + Arrays.toString(numbers));
    }
}
