package String.StrignComparision;

public class EqualMethodTest {
    public static void main(String[] args) {
        // Creating two string literals.
        String s1 = "Hello";
        String s2 = "Hello";

// Creating two string objects with values "Good bye" and "Hello".
        String s3 = new String("Good bye");
        String s4 = new String("Hello");

// Compares the content of s1 and s2 using the equals method.
        System.out.println(s1.equals(s2)); // true because content and case is same.

// Compares the content of s1 and s3 using the equals method.
        System.out.println(s1.equals(s3)); // false because the content is different.

// Compares the content of s1 and the argument 'args'.
        System.out.println(s1.equals(args)); // false because 'args' is not equal to "Hello".

// Compares the content of s1 and a null value.
        System.out.println(s1.equals(null)); // false because null is not equal to "Hello".

// Compares the content of s2 and s4 using the equals method and if-else statement.
// Since s2 and s4 have the same content ("Hello"), it prints "Both strings are equal".
        if (s2.equals(s4))
        {
            System.out.println("Both strings are equal");
        }
        else {
            System.out.println("Both strings are unequal");
        }
   }
}
