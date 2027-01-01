package Arrays.Sorting;
import java.util.*;

class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class SortingCustomObjectsUsingComparator {
    public static void main(String[] args) {

// You can sort user-defined objects (like Student, Employee) based on any property such as id, name, or salary.

        List<Student> students = new ArrayList<>();

        students.add(new Student(3, "Aman"));
        students.add(new Student(1, "Ravi"));
        students.add(new Student(2, "Neha"));

        // Sort by ID
        students.sort((s1, s2) -> s1.id - s2.id);

        System.out.println("Sorted by ID:");
        for (Student s : students)
            System.out.println(s.id + " " + s.name);
    }
}
