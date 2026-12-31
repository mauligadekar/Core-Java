package JavaBasic.InputAndOutput;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class UsingBufferReader {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        System.out.print("Enter your name: ");
        String name = br.readLine();

        System.out.print("Enter your age: ");
        int age = Integer.parseInt(br.readLine());

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

//BufferedReader =>  reads input as text (String) only.
//You must convert the input manually using methods like Integer.parseInt() or Double.parseDouble().

//InputStreamReader(System.in)   connects standard input (keyboard) to the BufferedReader stream.
//Throws IOException —        so either handle with try-catch or declare throws IOException in the method signature.