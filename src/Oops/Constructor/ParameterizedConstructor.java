package Oops.Constructor;

public class ParameterizedConstructor {

// Declare non-parameterized constructor.
        ParameterizedConstructor()
        {
            System.out.println("Zero argument constructor");
        }
// Declare parameterized constructor with one argument.
        ParameterizedConstructor(int a)
        {
            System.out.println("One argument constructor");
        }
// Declare parameterized constructor with two arguments.
        ParameterizedConstructor(int a, int b)
        {
            System.out.println("Two arguments constructor");
        }
    public static void main(String[] args) {

        // Create an object of class.
        ParameterizedConstructor d = new ParameterizedConstructor(); // Calling Default constructor.
        d = new ParameterizedConstructor(20); // Calling one argument constructor.
        d = new ParameterizedConstructor(10,15); // Calling two arguments constructor.
    }
}
