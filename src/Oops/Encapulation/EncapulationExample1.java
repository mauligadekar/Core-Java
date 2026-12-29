package Oops.Encapulation;

public class EncapulationExample1 {

    private String name;

    public String getName()
    {
        return name;
    }
    public void setName(String studentName)
    {
        name = studentName;
    }
    public static void main(String[] args) {

        // Create an object of Student class.
        EncapulationExample1 obj = new EncapulationExample1();

        // Set the value of private field.
        obj.setName("Mauli");

        // Read the value of private field.
        String studentName = obj.getName();
        System.out.println(studentName);
    }
}
