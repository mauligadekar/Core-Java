package Oops.Constructor;

public class ConstructorOverloading2 {

    // Declaring a non-parameterized constructor.
    ConstructorOverloading2() {
        System.out.println("Introduction:");
    }
    // Declaring one parameterized constructor.
    ConstructorOverloading2(String name){
        System.out.println("Name: " +name);
    }
    // Declaring two parameterized constructor.
    ConstructorOverloading2(String scname, int rollNo) {
        System.out.println("School name: "+scname+ ", "+"Roll no:"+rollNo);
    }
    public static void main(String[] args) {

        // JVM will call constructor depending on arguments passed.
        ConstructorOverloading2 p1 = new ConstructorOverloading2(); // calling with zero argument.
        ConstructorOverloading2 p2 = new ConstructorOverloading2("John"); // calling with one argument.
        ConstructorOverloading2 p3 = new ConstructorOverloading2("DPS", 12); // calling with two arguments.
    }
}
