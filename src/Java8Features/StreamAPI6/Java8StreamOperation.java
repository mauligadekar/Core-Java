import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;


class Student {

    public Student() { // 2
    }
}

public class Java8StreamOperation {
    public static void main(String[] args) {

        // Stream Creation Operations
        // 1. empty() : Creates an empty stream
        // Type Of Method : Static Method

        Stream<String> myStream = Stream.empty();
        System.out.println(myStream.count()); // 0

        // 2. of(T t) : Creates a stream of single element of type T
        //Type Of Method : Static Method
        //What It Does? : Returns a single element stream of type T.

        Stream<Student> singleElement = Stream.of(new Student());
        System.out.println(singleElement.count()); // 1


//       3. distinct() : Selects only unique elements
//        Type Of Operation : Intermediate Operation
//        What It Does? : Returns a stream of unique elements.

        List<String> names = new ArrayList<>();

        names.add("David");
        names.add("Johnson");
        names.add("Samontika");
        names.add("Brijesh");
        names.add("John");
        names.add("David");
        names.add("Brijesh");

        //Selecting only unique names
        names.stream().distinct().forEach(System.out::println);

        System.out.println("------------------------------------");
       // 4. limit() : Selects first n elements
        // Type Of Operation : Intermediate Operation
        //What It Does? : Returns a stream containing first n elements

        names.stream().limit(4).forEach(System.out::println);

        System.out.println("--------------------------------");

//        5.skip() : Skips first n elements
//        Type Of Operation : Intermediate Operation
//        What It Does? : Returns a stream after skipping first n elements.

        names.stream().skip(4).forEach(System.out::println);

        System.out.println("---------------------------------");

        // 6. map()

        names.stream().map(String::length).forEach(System.out::println); // rerurn thr length of each string

        System.out.println("-------------------------------------");

        //Sorting the names according to natural order
        names.stream().sorted().forEach(System.out::println);

        System.out.println("----------------------------------------");

        //Sorting the names according to their length
        names.stream().sorted((String name1, String name2) -> name1.length() - name2.length()).forEach(System.out::println);


    }
}