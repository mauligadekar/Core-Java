package CollectionFrameWork.MapInterface;

import java.util.HashMap;
import java.util.Map;

public class MapRealLifeExample {
    public static void main(String[] args) {

        Map<Integer, String> students = new HashMap<>();

        students.put(101, "Rahul");
        students.put(102, "Mauli");
        students.put(103, "Priya");
        students.put(104, "Amit");

        System.out.println(students.get(102));

// Output: Mauli
    }
}
//If you want to find the student whose roll number is 102, you can directly retrieve Mauli using the key 102.