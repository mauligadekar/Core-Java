package String;

public class HowManyObjectcreated {
    public static void main(String[] args) {

        String s1 = new String("Scientech"); // heap
        String s2 = new String("Scientech"); // heap

        String s3 = "Scientech"; // scp reusable
        String s4 = "Scientech"; // scp

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
    }
}

// three objects are created, two in the heap area and one in string constant pool.
