package CollectionFrameWork.MapInterface.EnumSetAndEnumMap;

import java.util.EnumMap;

public class EnumMapExample {
    public static void main(String[] args) {

        enum Status { NEW, IN_PROGRESS, COMPLETED }

        EnumMap<Status, String> map = new EnumMap<>(Status.class);

        map.put(Status.NEW, "Task Created");
        map.put(Status.IN_PROGRESS, "Task Running");
        map.put(Status.COMPLETED, "Task Done");

        System.out.println(map);

    }
}
