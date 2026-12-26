
package Java8Features.InterfaceChanges1;

public class DefaultStaticExample2 implements Test {

    // Implementing abstract method
    @Override
    public void display() {
        System.out.println("Abstract Method Implementation");
    }

    // Overriding default method
    @Override
    public void show() {
        System.out.println("We Can Override Default Method");
    }

    public static void main(String[] args) {

        DefaultStaticExample2 ref2 = new DefaultStaticExample2();

        ref2.display();
        ref2.show();

        // Calling interface static method
        Test.add();
    }
}

