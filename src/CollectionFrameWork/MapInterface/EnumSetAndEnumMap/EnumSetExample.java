package CollectionFrameWork.MapInterface.EnumSetAndEnumMap;

import java.time.DayOfWeek;
import java.util.EnumSet;

public class EnumSetExample {
    public static void main(String[] args) {

        EnumSet<DayOfWeek> workdays = EnumSet.range(DayOfWeek.MONDAY, DayOfWeek.FRIDAY); // .range method used here

        EnumSet<DayOfWeek> weekend = EnumSet.complementOf(workdays); // Returns all enums not in the given set

        //  Create a set with selected enum constants
        EnumSet<DayOfWeek> meetings = EnumSet.of(DayOfWeek.TUESDAY, DayOfWeek.THURSDAY);

        EnumSet<DayOfWeek> focusDays = EnumSet.copyOf(workdays); //

        focusDays.removeAll(meetings); //

        EnumSet<DayOfWeek> custom = EnumSet.noneOf(DayOfWeek.class); //

        custom.add(DayOfWeek.FRIDAY); //

        custom.add(DayOfWeek.MONDAY); //

        System.out.println("Workdays: " + workdays);  // [MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY]

        System.out.println("Weekend: " + weekend); // [SATURDAY, SUNDAY]

        System.out.println("Meetings : " +meetings); // [TUESDAY, THURSDAY]

        System.out.println("Focus days: " + focusDays); // [MONDAY, WEDNESDAY, FRIDAY]

        System.out.println("Custom (enum order): " + custom); // [MONDAY, FRIDAY]

        System.out.println("Has Saturday? " + workdays.contains(DayOfWeek.SATURDAY)); // Has Saturday? false
    }
}
