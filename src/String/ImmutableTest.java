package String;

public class ImmutableTest {
    public static void main(String[] args) {

        // Creating a sting literal object with content.
        String s = "hello";

        // Calling concat() method to add string at the end.
        s.concat("world"); // The concat() method creates a new String instead of modifying the original String.

        String s1 = s.concat("world");

        System.out.println(s); // It will print "hello" because string is an immutable object.
        System.out.println(s1); // helloworld
    }
}

// 1. String concatenation cannot be resolved at the compile time. It is always executed at runtime.
// This causes an extra object to be generated.
