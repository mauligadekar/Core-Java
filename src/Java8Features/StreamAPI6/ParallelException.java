package Java8Features.StreamAPI6;

import java.util.ArrayList;
import java.util.List;

public class ParallelException {
    public static void main(String[] args) {

        List<String> names = new ArrayList<>();

        names.add("David");
        names.add("Johnson");
        names.add("Samontika");
        names.add("Brijesh");
        names.add("John");

        //Normal Execution
        names.stream().filter((String name) -> name.length() > 5).skip(2).forEach(System.out::println);

      //Parallel Execution
        names.parallelStream().filter((String name) -> name.length() > 5).skip(2).forEach(System.out::println);

        // Stream => Runs on a single thread (the calling thread).
        // ParalleleStream() -> Splits data across multiple threads using the common ForkJoinPool.

    }
}
