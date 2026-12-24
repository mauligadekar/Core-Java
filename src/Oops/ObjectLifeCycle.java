package Oops;

public class ObjectLifeCycle {

    static {
        System.out.println("Class Loaded");
    }
    ObjectLifeCycle() {
        System.out.println("Constructor executed");
    }
    void display() {
        System.out.println("Object is in use");
    }
    public static void main(String[] args) {

        // Creating an object of class.
        ObjectLifeCycle s = new ObjectLifeCycle();

        // Calling method.
        s.display();
        // Setting reference to null.
        s = null;
        // Requesting JVM to run Garbage Collector (GC).
        System.gc();

        System.out.println("Object eligible for GC");
    }
}
