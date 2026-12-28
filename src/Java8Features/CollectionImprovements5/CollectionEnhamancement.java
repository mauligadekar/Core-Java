package Java8Features.CollectionImprovements5;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class CollectionEnhamancement {
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        // before java 8 we have to use this method to iterate over the collection object
        for(int i = 0; i < list.size(); i++){
            System.out.println(list.get(i));
        }

        System.out.println("----------");

        // in java 8 we can use forEach() method to iterate over collection object

        Consumer<Integer> c = (x) -> System.out.println(x);
        list.forEach(c);

        // custom class Employee is called herel.add(new Employee("Mauli", 18, 100000));

        List<Employee> l = new ArrayList<>();

        l.add(new Employee(18, "Mauli", 100000));
        l.add(new Employee(15, "Rahul", 50000));
        l.add(new Employee(13, "Chetan", 60000));
        l.add(new Employee(12, "Ram", 70000));

        // Using traditional for loop

        for (int i = 0; i < l.size(); i++) {
            System.out.println("EmpName is : " + l.get(i).getEmpName()
                    + " EmpId is : " + l.get(i).getEmpId());
        }

        System.out.println("----------------------------------------");
       // Using forEach() method - Java 8

        l.forEach(v -> System.out.println(
                "EmpName is : " + v.getEmpName()
                        + " EmpId is : " + v.getEmpId()));

        System.out.println("--------------------------------------");

        // removeIf() Method
        // before that we have remove method which delement elements using index

        l.removeIf(p -> p.getEmpName().startsWith("C"));

        // Display remaining employees
        l.forEach(p -> System.out.println(
                "EmpId is : " + p.getEmpId()
                        + "  EmpName is : " + p.getEmpName()));
    }
}
