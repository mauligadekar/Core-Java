package Arrays;
import java.util.Arrays;
public class TraversingArrays {
    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        // 1. Using a for loop
//        for(int i = 0; i < numbers.length; i++) {
//            System.out.println("Element at index " + i + ": " + numbers[i]);
//        }

//       2. Using an enhanced for-each loop
//        for(int num : numbers) {
//            System.out.println(num);
//        }

        //3. Using Arrays.toString() (for quick printing)
        System.out.println(Arrays.toString(numbers)); // [10, 20, 30, 40, 50]

        // common Arrays Operation

        // Operation 1
        System.out.println("Array length: " + numbers.length); // 5

        // Operation 2
        int sum = 0;
        for(int num : numbers) {
            sum += num;
        }
        System.out.println("Sum: " + sum); // 150

        // Operation 3
        int max = numbers[0];
        int min = numbers[0];

        for(int num : numbers) {
            if(num > max) max = num;
            if(num < min) min = num;
        }

        System.out.println("Max: " + max + ", Min: " + min); // Max: 50, Min: 10

        // Operation 4
        int target = 30;
        boolean found = false;

        for(int num : numbers) {
            if(num == target) {
                found = true;
                break;
            }
        }

        System.out.println(found ? "Found" : "Not Found"); // Found



//        int[] arr = {1, 2, 3};
//        System.out.println(arr[5]); // ArrayIndexOutOfBoundsException
    }
}
