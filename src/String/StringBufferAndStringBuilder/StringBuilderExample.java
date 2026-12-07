package String.StringBufferAndStringBuilder;

public class StringBuilderExample {
    public static void main(String[] args) {

      //  StringBuilder is a class that offers an append() method to perform string concatenation operation.

        // Create a new StringBuilder object.
        StringBuilder sb = new StringBuilder();

        // Call append() method to concatenate strings and other data types.
        sb.append("Hello, "); // Appending a string
        sb.append("Java!"); // Appending another string
        sb.append(2023); // Appending an integer

        // Convert the StringBuilder object to a String.
        String result = sb.toString();

        // Display the concatenated strig
        System.out.println(result);
    }
}
