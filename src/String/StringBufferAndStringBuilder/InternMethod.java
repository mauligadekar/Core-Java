package String.StringBufferAndStringBuilder;

public class InternMethod {
    public static void main(String[] args) {

        String s1 = new String("Java"); // s1 references a separately created heap object.

        String s2 = s1.intern(); // s2 references Stored in the String Pool

        String s3 = "Java";  // s3 references that same pooled String.

        System.out.println(s1 == s2); //  false (different memory references)
        System.out.println(s2 == s3); // true (both point to the pool)
    }
}
