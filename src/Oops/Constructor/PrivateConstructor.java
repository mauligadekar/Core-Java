package Oops.Constructor;

public class PrivateConstructor {

    String name;
    int age;

    // Private constructor declaration.
    private PrivateConstructor(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {

        // Creating an object of a class within the same class.
        PrivateConstructor t = new PrivateConstructor("John", 35);
        t.display(); // Calling method.
    }
}
