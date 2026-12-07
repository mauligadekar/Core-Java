package String.StringBufferAndStringBuilder;

import java.util.List;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CollectorsJoiningExample {
    public static void main(String[] args) {
        // Create a list of Strings.
        List<String> liststr =
                Arrays.asList("Apple", "Banana", "Orange");

        // Perform joining operation.
        String result = liststr.stream()
                .collect(Collectors.joining(", "));

        // Display the result.
        System.out.println(result);
    }
}
//Collectors.joining() is a method provided by the Java Stream API.
//It is used to combine multiple String elements into a single String.