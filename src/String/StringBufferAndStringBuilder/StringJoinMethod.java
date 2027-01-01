package String.StringBufferAndStringBuilder;

public class StringJoinMethod {
    public static void main(String[] args) {

        String s1 = new String("Scientech");
        String s2 = new String("Easy");

        String s = String.join(" ", s1,s2); // join is static method
        System.out.println(s.toString()); //Scientech Easy
    }
}
