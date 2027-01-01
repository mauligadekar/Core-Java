package String.DeepCopyShallowCopy;

class Address {
    String city;

    Address(String city) {
        this.city = city;
    }
}

class Student implements Cloneable {
    int id;
    String name;
    Address address;

    Student(int id, String name, Address address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
      //  return super.clone(); // shallow copy

        // Deep Copy
        Student s = (Student) super.clone();
        s.address = new Address(address.city); // create new Address object
        return s;
    }
}

public class ShallowCopy {
    // Added 'throws CloneNotSupportedException' to handle the checked exception
    public static void main(String[] args) throws CloneNotSupportedException {

        Address addr = new Address("Delhi");
        Student s1 = new Student(101, "Aman", addr);
        Student s2 = (Student) s1.clone();

        s2.address.city = "Mumbai"; // change city in cloned object

      //  System.out.println(s1.address.city); // Output: Mumbai // shallow copy

        System.out.println("Original: " + s1.address.city); // Delhi
        System.out.println("Clone: " + s2.address.city);  // Mumbai
    }
}

// Both s1 and s2 share the same Address reference. So, changing the address in s2 affects s1 too.
// In deep copy, a new Address object is created during cloning, so changes to s2 do not affect s1.