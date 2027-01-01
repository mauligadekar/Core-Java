package Arrays.Searching;

import java.util.Arrays;

public class BinarySearch {
    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};
        int key = 40;

        int result = Arrays.binarySearch(numbers, key);

        if (result >= 0)
            System.out.println("Element found at index: " + result);
        else
            System.out.println("Element not found!");
    }
}
