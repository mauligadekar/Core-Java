package String.StringBufferAndStringBuilder;

import java.util.StringJoiner;

public class StringJoinerMethodJava8 {
    public static void main(String[] args) {

        // Create a StringJoiner object with a delimiter.
        StringJoiner joiner = new StringJoiner(", ");

        // Adding string elements to the StringJoiner.
        joiner.add("Apple");
        joiner.add("Banana");
        joiner.add("Cherry");

        // Get the concatenated string
        String result = joiner.toString();

        // Display the concatenated string
        System.out.println("Concatenated String: " + result);
    }
}
// useful to join elements with a separator, such as creating comma-separated lists or other formatted strings.