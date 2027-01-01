package String;

public class SubStringExample1 {
    public static void main(String[] args) {

        String s1 = "HelloJava";
        String s2 = s1.substring(5);
        System.out.println(s2);  // Java

        String s3 = s1.substring(3, 9);
        System.out.println(s3); // loJava
    }
}
//Substring in Java is a subset of the main string specified by start and end indices.