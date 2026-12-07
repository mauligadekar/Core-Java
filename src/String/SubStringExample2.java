package String;

public class SubStringExample2 {
    public static void main(String[] args) {

        String s = new String("SachinTendulkar");
        s.substring(5); // nTendulkar => no refrence pointing eligible for gc
        System.out.println(s);

        String s2 = s.substring(6, 15);
        System.out.println(s2);

        String s3 = s2.substring(3);
        System.out.println(s3);
    }
}
// a total of 5 objects have been created, one in the string constant pool and four in the heap area.