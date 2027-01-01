package Arrays.Sorting;

import java.util.Arrays;

public class SortUsingBuiltInMethod {
    public static void main(String[] args) {

        int[] numbers = {42, 23, 4, 16, 8, 15};

        Arrays.sort(numbers); // Ascending order
        System.out.println("Ascending Order: " + Arrays.toString(numbers));
    }
}
