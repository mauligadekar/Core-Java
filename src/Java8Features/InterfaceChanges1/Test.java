
package Java8Features.InterfaceChanges1;

interface Test {

    // Abstract method
    // Implementing concrete classes must provide implementation to all classes
    public void display();

    // Default method - introduced in Java 8
    //  // no need to give implementation to all classes it has its own
    default void show() {
        System.out.println("Default Method");
    }

    // Static method - introduced in Java 8
    static void add() {
        System.out.println("Static Method");
    }

    // Private methods are allowed from Java 9
    // private void add1() {
    //     System.out.println("Private Method");
    // }
}
