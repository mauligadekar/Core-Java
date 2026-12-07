package String;

public class StringMethods {
    public static void main(String[] args) {

        String str = "Hello Java Developer";
//        1. length()
//        Returns the number of characters in a String.


        System.out.println(str.length()); //20

        System.out.println(str.charAt(0));  //H
        System.out.println(str.charAt(2));  // l

        System.out.println(str.toUpperCase()); // HELLO JAVA DEVELOPER

        System.out.println(str.toLowerCase());  // hello java developer


//        String name = "   Mauli   ";
//
//        System.out.println(name.trim()); // Mauli
//        System.out.println(name.strip()); // Mauli

        String name = "Java Developer";

        System.out.println(name.contains("Java")); // true
        System.out.println(name.contains("Python")); // false

        System.out.println(str.replace("Java", "Spring"));  // Hello Spring Developer


        String result = String.join("-", "2026", "12", "04");

        System.out.println(result); // 2026-12-04


        System.out.println(str.lastIndexOf('a')); //9


        String text = "\u2000Hello World\u2000";

        System.out.println(text.trim());  // Output: " Hello World " (Unchanged)
        System.out.println(text.strip()); // Output: "Hello World"   (Whitespace removed) unicode
    }
}
