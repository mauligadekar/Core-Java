package String;

import java.util.Arrays;

public class splitMethod {
    public static void main(String[] args) {

        String text = "My name is Deepak. I am 26 years old. I live in Dhanbad.";

// Split strings by the delimiter passed as an argument.
        //split a String into multiple parts whenever a dot (.) occurs and store those parts in a String array.
        String[] str = text.split("\\.");

// Display the extracted strings.
        System.out.println(Arrays.toString(str));
    }
}
