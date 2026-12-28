package Java8Features.StreamAPI6;

import java.util.Arrays;
import java.util.List;

public class StreamExample2 {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        numbers.stream()
                .filter(n -> n % 2 == 0)
                .forEach(System.out::println);
    }
}

// stream() → converts the collection into a stream
//filter() → selects only even numbers
//forEach() → processes and prints each element
