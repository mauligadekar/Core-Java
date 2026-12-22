package CollectionFrameWork.ComparabeVSComparator.comparatorExample;

import java.util.TreeSet;

public class ComparatorExample {
    public static void main(String[] args) {

        // Create an object of Ascend class.
        Ascend as = new Ascend();

// Create a tree set and pass the reference variable of Ascend class as a parameter.
        TreeSet<Integer> ts = new TreeSet<Integer>(as);

// Adds elements into treeset.
        ts.add(25);
        ts.add(15);
        ts.add(30);
        ts.add(10);
        ts.add(40);
        ts.add(05);

// Display the elements in ascending order.
        System.out.println("Sorted in Ascending order");

        for(Integer element : ts)
            System.out.print(element + " ");
        System.out.println();
    }
}
