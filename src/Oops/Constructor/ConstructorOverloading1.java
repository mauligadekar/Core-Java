package Oops.Constructor;

public class ConstructorOverloading1 {

    // Constructor overloading begins from here.
// Declare a non-parameterized constructor.
    ConstructorOverloading1() {
        System.out.println("Hello");
    }
    // Declare one parameterized constructor.
    ConstructorOverloading1(String name) {
        System.out.println(name);
    }
    // Main method.
    public static void main(String[] args) {

        // Creating objects of class.
        // JVM will call constructor depending on arguments passed.
        ConstructorOverloading1 p1 = new ConstructorOverloading1(); // calling non-parameterized constructor.
        ConstructorOverloading1 p2 = new ConstructorOverloading1("John"); // calling one parameterized constructor.
    }
}
