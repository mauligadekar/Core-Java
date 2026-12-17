package CollectionFrameWork.Enum;

public class EnumExample {
    public static void main(String[] args) {

        enum Day { MONDAY, FRIDAY, SUNDAY }

        switch (Day.FRIDAY) {
            case MONDAY:
                System.out.println("Start of week");
                break;
            case FRIDAY:
                System.out.println("Weekend is coming!");
                break;
            case SUNDAY:
                System.out.println("Weekend!");
                break;
        }
    }
}
