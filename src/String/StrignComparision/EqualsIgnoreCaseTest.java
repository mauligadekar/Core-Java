package String.StrignComparision;

public class EqualsIgnoreCaseTest {
    public static void main(String[] args) {
        String s1 = "GOOD BYE";
        String s2 = new String("Good bye");

// This statement will print false because content is the same, but the case is different.
        System.out.println(s1.equals(s2)); // false

// This statement will print true because the content is the same
// due to ignoring differences in letter casing (uppercase or lowercase).

        System.out.println(s1.equalsIgnoreCase(s2));  // true  ingnore the difference in characters or letters
    }
}
