package CollectionFrameWork.ComparabeVSComparator.comparableExample;

public class Student implements Comparable<Student>{

    // Declaration of variables.
    String name;
    int rollno;
    int age;

    Student(String name, int rollno,int age){
        this.name = name;
        this.rollno = rollno;
        this.age = age;
    }
// Compare two students based on their roll numbers.

    @Override // Implementing the compareTo method defined in Comparable interface.

    public int compareTo(Student st){

        // Logic for sorting elements in ascending order.
        if(rollno == st.rollno)
            return 0;
        else if(rollno > st.rollno)
            return 1;
        else
            return -1;
    }
}
