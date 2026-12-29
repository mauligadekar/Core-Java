package Oops.Encapulation;

class Number {
    // Declare the instance variable as private (data hiding)
    private int y;

    // Public getter method to retrieve the value of y
    public int getY() {
        return y;
    }

    // Public setter method to update the value of y
    public void setY(int y) {
        this.y = y;
    }
}

public class EncapulationExample2 {
    public static void main(String[] args) {

        // Create an instance of the Number class
        Number n = new Number();

        // Call the setter method to assign a value
        n.setY(6);

        // Call the getter method to read the value
        int num = n.getY();

        // Display the retrieved value
        System.out.println(num);
    }
}
