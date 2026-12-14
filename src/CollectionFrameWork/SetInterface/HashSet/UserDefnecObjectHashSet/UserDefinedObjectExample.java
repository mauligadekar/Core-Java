package CollectionFrameWork.SetInterface.HashSet.UserDefnecObjectHashSet;

import java.util.HashSet;

public class UserDefinedObjectExample {
    public static void main(String[] args) {

        // Create a HashSet of Student objects
        HashSet<Student> hset = new HashSet<Student>();

        // Create Student objects
        Student s1 = new Student("John", "RSVM", 12);
        Student s2 = new Student("Shubh", "DPS", 1234);
        Student s3 = new Student("Ricky", "DAV", 9876);

        // Add Student objects to HashSet
        hset.add(s1);
        hset.add(s2);
        hset.add(s3);

        // Traverse HashSet using enhanced for loop
        for (Student s : hset) {

            System.out.println(
                    s.name + " " + s.sName + " " + s.id
            );
        }
    }
}
