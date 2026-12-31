package JavaBasic.InputAndOutput;

import java.util.Scanner;

public class UsingScannerClass {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine(); // read a line

        System.out.print("Enter your age: ");
        int age = sc.nextInt(); // read an integer

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);

        // Always call sc.close() to release the input stream resource.
        sc.close(); // close scanner
    }
}
