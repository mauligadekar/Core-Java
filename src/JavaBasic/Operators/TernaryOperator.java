package JavaBasic.Operators;

public class TernaryOperator {
    public static void main(String[] args) {

        // variable = (condition) ? value_if_true : value_if_false;
        int age = 20;
        String result = (age >= 18) ? "Eligible" : "Not Eligible";
        System.out.println(result);
    }
}
