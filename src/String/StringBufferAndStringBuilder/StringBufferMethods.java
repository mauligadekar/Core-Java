package String.StringBufferAndStringBuilder;

public class StringBufferMethods {
    public static void main(String[] args) {


        // 1. Create StringBuffer object
        StringBuffer sb = new StringBuffer("Java");

        System.out.println("Original String: " + sb);


        // 2. append()
        // Adds data at the end of the existing StringBuffer.
        sb.append(" Developer");
        System.out.println("append(): " + sb); //  Java Developer


        // 3. insert()
        // Inserts data at the specified index.
        sb.insert(5, "Full Stack ");
        System.out.println("insert(): " + sb); // Java Full Stack Developer


        // 4. replace()
        // Replaces characters between start and end indexes.
        // Start index is included, end index is excluded.
        sb.replace(5, 15, "Backend");
        System.out.println("replace(): " + sb); // Java Backend Developer


        // 5. delete()
        // Deletes characters from start index to end index - 1.
        sb.delete(5, 12);
        System.out.println("delete(): " + sb); // Java  Developer


        // 6. deleteCharAt()
        // Deletes a single character at the specified index.
        sb.deleteCharAt(4);
        System.out.println("deleteCharAt(): " + sb); // Java Developer => space deleted


        // 7. reverse()
        // Reverses the sequence of characters.
        sb.reverse();
        System.out.println("reverse(): " + sb); // repoleveD avaJ


        // Reverse again to restore the original order.
        sb.reverse(); // : Java Developer


        // 8. capacity()
        // Returns the current allocated character capacity.
        System.out.println("capacity(): " + sb.capacity()); //  42


        // 9. ensureCapacity()
        // Ensures that the capacity is at least the given value.
        sb.ensureCapacity(100);
        System.out.println("After ensureCapacity(100): " + sb.capacity()); //  100


        // 10. length()
        // Returns the number of characters currently stored.
        System.out.println("length(): " + sb.length()); //  14


        // 11. charAt()
        // Returns the character at the specified index.
        System.out.println("charAt(0): " + sb.charAt(0)); //  J


        // 12. setCharAt()
        // Changes the character at the specified index.
        sb.setCharAt(0, 'J');
        System.out.println("setCharAt(): " + sb); // Java Developer


        // 13. setLength()
        // Changes the length of the StringBuffer.
        // If increased, new positions are filled with null characters.
        sb.setLength(4);
        System.out.println("setLength(4): " + sb); // Java


        // 14. substring()
        // Returns a new String from the specified range.
        String sub = sb.substring(0, 2);
        System.out.println("substring(0, 2): " + sub); //  Ja


        // 15. subSequence()
        // Returns a character sequence from the specified range.
        CharSequence sequence = sb.subSequence(0, 3);
        System.out.println("subSequence(0, 3): " + sequence); // Jav


        // 16. indexOf()
        // Returns the index of the first occurrence of a String.
        StringBuffer sb2 = new StringBuffer("Java Programming Java");

        System.out.println("indexOf(Java): " + sb2.indexOf("Java")); // 0


        // 17. lastIndexOf()
        // Returns the index of the last occurrence of a String.
        System.out.println("lastIndexOf(Java): " + sb2.lastIndexOf("Java")); // 17


        // 18. indexOf(String, fromIndex)
        // Searches for a String starting from the specified index.
        System.out.println("indexOf(Java, 1): " + sb2.indexOf("Java", 1)); // 17


        // 19. lastIndexOf(String, fromIndex)
        // Searches backwards, starting at the specified index.
        System.out.println("lastIndexOf(Java, 15): " +
                sb2.lastIndexOf("Java", 15)); //0


        // 20. capacity() and length() difference
        // Capacity = allocated storage.
        // Length = actual number of characters.
        //Default initial capacity = 16
        //String length = 21
        System.out.println("StringBuffer: " + sb2); // Java Programming Java
        System.out.println("Length: " + sb2.length()); // 21
        System.out.println("Capacity: " + sb2.capacity()); // 37


        // 21. trimToSize()
        // Reduces capacity to match the current length.
        sb2.trimToSize();
        System.out.println("After trimToSize(): " + sb2.capacity()); // 21


        // 22. getChars()
        // Copies characters from StringBuffer into a char array.
        char[] arr = new char[4];

        sb2.getChars(0, 4, arr, 0);

        System.out.print("getChars(): "); // Java

        for (char ch : arr) {
            System.out.print(ch);
        }

        System.out.println();


        // 23. codePointAt()
        // Returns the Unicode code point at the specified index.
        System.out.println("codePointAt(0): " + sb2.codePointAt(0));


        // 24. codePointBefore()
        // Returns the Unicode code point before the given index.
        System.out.println("codePointBefore(1): " + sb2.codePointBefore(1));


        // 25. toString()
        // Converts StringBuffer into an immutable String.
        String result = sb2.toString();
        System.out.println("toString(): " + result); // Java Programming Java★


        // 26. isEmpty()
        // Checks whether StringBuffer length is zero.
        // Available since Java 15.
        StringBuffer emptyBuffer = new StringBuffer();

        System.out.println("isEmpty(): " + emptyBuffer.isEmpty());


        // 27. equals()
        // StringBuffer does not override equals() for content comparison.
        // Therefore, equals() checks object identity.
        StringBuffer a = new StringBuffer("Java");
        StringBuffer b = new StringBuffer("Java");

        System.out.println("equals(): " + a.equals(b)); //  false

        // Compare content by converting to String.
        System.out.println("Content comparison: " +
                a.toString().equals(b.toString())); // true
    }
}
