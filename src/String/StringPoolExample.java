package String;

public class StringPoolExample {
    public static void main(String[] args) {

        String s1 = "Java";
        String s2 = "Java";

        System.out.println(s1 == s2); // true

        String s3 = new String("Java");
        String s4 = new String("Java");

        System.out.println(s3 == s4); // false
    }
}
// why true? Because both variables refer to the same String object in the String Pool.
// why false? Because two different objects are explicitly created in heap memory.
