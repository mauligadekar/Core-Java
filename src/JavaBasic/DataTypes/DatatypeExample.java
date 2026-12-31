package JavaBasic.DataTypes;

public class DatatypeExample {
    public static void main(String[] args) {

        int age = 25;
        double salary = age * 1000.50;
        float tax = (float) (salary * 0.05); // Explicit casting
        String name = "John";

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Tax: " + tax);
    }
}
