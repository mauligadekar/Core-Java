import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalInt;
import java.util.stream.Collectors;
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

        // 7.Sorting the names according to natural order
        names.stream().sorted().forEach(System.out::println);

        System.out.println("----------------------------------------");

        //Sorting the names according to their length
        names.stream().sorted((String name1, String name2) -> name1.length() - name2.length()).forEach(System.out::println);

        // 8.reduce() : Produces a single value
        // Type Of Operation : Terminal Operation
        //What It Does? : This method performs reduction operation on elements of a stream using initial value
        //                and binary operation.

        int sum = Arrays.stream(new int []{7, 5, 9, 2, 8, 1}).reduce(0,(a, b)-> a + b); // 32
        System.out.println(sum);

        // Methods min(), max(), count() and collect() are special cases of reduction operation.

     // 9. min() : Finding the minimum
    // Type Of Operation : Terminal Operation
   // What It Does? : It returns minimum element in a stream wrapped in an Optional object.

        OptionalInt min = Arrays.stream(new int[] {7, 5, 9, 2, 8, 1}).min();
        System.out.println(min);

       //Output : OptionalInt[1]
      //Here, min() of IntStream will be used as we are passing an array of ints

        OptionalInt max = Arrays.stream(new int [] {7, 5, 9, 2, 8, 1}).max(); // OptionalInt[9]
        System.out.println(max);

        // 10. collect() : converts stream into a collection Container
        // Type Of Operation : Terminal Operation
        List<String> first3elements = names.stream().limit(3).collect(Collectors.toList());
        System.out.println(first3elements);

        // 11. anyMatch() : Any one element matches
        // Type Of Operation : Short-circuiting Terminal Operation

        if(names.stream().anyMatch((String name) -> name.length() == 5 )){
            System.out.println("Yes... There is a name exist with 5 letters");
        }

        // allMatch() : All elements matches
        if(names.stream().allMatch((String name) -> name.length() > 5))
        {
            System.out.println("All are big names");
        }

    }
}