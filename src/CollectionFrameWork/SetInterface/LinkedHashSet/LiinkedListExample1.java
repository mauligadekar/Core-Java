package CollectionFrameWork.SetInterface.LinkedHashSet;

import java.util.LinkedHashSet;

public class LiinkedListExample1 {
    public static void main(String[] args) {

        LinkedHashSet<String> students = new LinkedHashSet<>();

        students.add("Rahul");
        students.add("Amit");
        students.add("Priya");
        students.add("Rahul");

        System.out.println(students);
    }
}

//1. Hashing mechanism to identify duplicate elements.
//2. Doubly linked list to maintain insertion order.