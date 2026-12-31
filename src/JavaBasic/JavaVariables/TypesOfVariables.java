package JavaBasic.JavaVariables;

public class TypesOfVariables {

    static String schoolName = "Orchid";
    String name;   // instance variable
    int age;       // instance variable


    public static void main(String[] args) {

        // Local Variable
        int number = 10;  // local variable
        System.out.println("Local Variable: " + number);

       // static variable
        System.out.println("SchoolNem" + schoolName);
    }
}
