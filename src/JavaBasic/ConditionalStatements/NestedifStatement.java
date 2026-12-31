package JavaBasic.ConditionalStatements;

public class NestedifStatement {
    public static void main(String[] args) {

        int age = 25;
        boolean hasID = true;

        if (age >= 18) {
            if (hasID) {
                System.out.println("Access Granted");
            } else {
                System.out.println("ID Required");
            }
        } else {
            System.out.println("Underage");
        }

    }
}
