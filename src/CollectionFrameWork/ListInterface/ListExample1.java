package CollectionFrameWork.ListInterface;

import java.util.ArrayList;
import java.util.Collection;

public class ListExample1 {
    public static void main(String[] args) {

        Collection<String> students = new ArrayList<>();

        students.add("Rahul");
        students.add("Amit");
        students.add("Priya");

        System.out.println(students.size());
// 3

        System.out.println(students.contains("Amit"));
// true
    }
}

// - Collection is the interface.
//- ArrayList is the implementation class.
//- students is the reference variable.

//Why use an interface reference?
//Because tomorrow, you can change the implementation without changing much of your code.
// The reference type remains the same.