package Oops.Constructor;

public class ConstructorUsingThisrefrence {

    // Declaration of instance variables.
    String name;
    String schoolName;
    int rollNo;

    ConstructorUsingThisrefrence(String name, String sName)
    {
        this.name = name; // Here, 'this' reference is used.
        schoolName = sName;
    }
    ConstructorUsingThisrefrence(String name, String sName, int rollNo)
    {
        this.name = name; // this reference.
        schoolName = sName;
        this.rollNo = rollNo;
    }
    void detail()
    {
        System.out.println(name+ " " +schoolName+ " " +rollNo);
    }
    public static void main(String[] args) {

        // Create objects of a class and pass arguments to their constructors.
        ConstructorUsingThisrefrence st = new ConstructorUsingThisrefrence("Riddhi", "DPS");

        ConstructorUsingThisrefrence st2 = new ConstructorUsingThisrefrence("Siddhi", "RSVM", 05);

        st.detail();
        st2.detail();
    }
}
