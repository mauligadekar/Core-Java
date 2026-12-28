package Java8Features.InterfaceChanges1;

public class DefaultAndStaticMethodsEx implements Test {

    // Implementation of abstract method
    @Override
    public void display() {
        System.out.println("Abstract Method Implementation");
    }

    public void abs() {
        // Calling parent interface default method
        //InterfaceName.super.DefaultMethodName()
        Test.super.show(); // we cannnot write this inside the main method
                           // main method is static so we can only write static methods
    }

    public static void main(String[] args) {

        DefaultAndStaticMethodsEx ref =
                new DefaultAndStaticMethodsEx();

        ref.display();

        ref.show();

        ref.abs();

        // To access the static method use interfaceName.methodName()
        Test.add();
    }
}
