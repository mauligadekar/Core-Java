package JavaBasic.ConditionalStatements;

public class Java14SwitchExpression {
    public static void main(String[] args) {

        int day = 2;
        String dayName = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            default -> "Invalid";
        };
        System.out.println(dayName);
    }
}
