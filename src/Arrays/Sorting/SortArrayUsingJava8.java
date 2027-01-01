package Arrays.Sorting;

import java.util.Arrays;

public class SortArrayUsingJava8 {
    public static void main(String[] args) {

        int[] numbers = {9, 1, 5, 7, 3, 8, 2};

        Arrays.parallelSort(numbers);
        System.out.println("Parallel Sorted Array: " + Arrays.toString(numbers));
    }
}
