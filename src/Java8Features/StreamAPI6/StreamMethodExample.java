package Java8Features.StreamAPI6;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamMethodExample {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 3, 2, 5, 4);

       //  1. filter => Used to select elements based on a condition.
        // 2. map() => Used to transform each element in the stream.
//        numbers.stream()
//                .sorted()
//                .filter(n -> n % 2 == 0)
//                .map(n -> n * n)
//                .forEach(System.out::println); // filter result -> 2, 4 , map reslt 4, 16


//        3. sorted() => Used to sort elements in natural order.

//        numbers.stream()
//                .sorted()
//                .forEach(System.out::println);

//        4. collect() => Used to convert stream into a collection like List.
 //       This example filters numbers greater than 2 and stores them in a list.
        List<Integer> list = numbers.stream()
                .filter(n -> n > 2)
                .collect(Collectors.toList());

        System.out.println(list); // [3, 5, 4]

       //  5. reduce()  => used to combine elements into a single result.

        int sum = numbers.stream()
                .reduce(0, (a, b) -> a + b);

        System.out.println(sum); // 15


// Parallel Streams:
//Stream API also supports parallel processing, which allows tasks to run on multiple threads.

        numbers.parallelStream()
                .forEach(System.out::println);

    }

}
