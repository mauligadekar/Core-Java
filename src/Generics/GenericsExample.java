package Generics;

import java.util.ArrayList;
import java.util.List;

public class GenericsExample {
    public static void main(String[] args) {

        // Without generics.
        List list1 = new ArrayList();
        list1.add(20);  // adding integer number.
        list1.add("20");  // adding integer number in string form.

// With generics, it is required to specify the object type that we need to store into it.
// Here, we are declaring ArrayList to store integer objects only.

        List<Integer> list2 = new ArrayList<Integer>();
        list2.add(10);  // adding integer
       // list2.add("10");// compile-time error
    }
}
