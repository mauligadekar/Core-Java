package Oops.Encapulation;

public class ValidationUsingEncapsulation2 {

    private int age;

    // Setter with validation
    public void setAge(int age) {
        if (age >= 5 && age <= 18) {
            this.age = age;
        } else {
            System.out.println("Invalid age! Age must be between 5 and 18.");
        }
    }
    public int getAge() {
        return age;
    }
    public static void main(String[] args) {

        ValidationUsingEncapsulation2 st = new ValidationUsingEncapsulation2();

        st.setAge(15);   // Valid age
        System.out.println("Student Age: " + st.getAge());

        st.setAge(-10);  // Invalid age
        System.out.println("Student Age: " + st.getAge());
    }
}
