package Java8Features.StreamAPI6;

import Java8Features.CollectionImprovements5.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class StreamExample {
    public static void main(String[] args) {

        List<Employee> empList=new ArrayList<Employee>();
        empList.add(new Employee(123, "karthik", 100000));//1
        empList.add(new Employee(123, "karthik1", 800000));//1
        empList.add(new Employee(124, "Aditya", 200000));//2
        empList.add(new Employee(125, "Atul", 300000));//3
        empList.add(new Employee(126, "Vaibhav", 400000));//4
        empList.add(new Employee(127, "Shesha", 500000));//5
        empList.add(new Employee(128, "karan", 600000));//5


        // write a program to print employee name start with s
        // using stream
        // filter() => filter record based on the give condition
//        empList.stream().
//                filter((r) -> r.getEmpName().startsWith("S")).forEach((t) -> System.out.println(t.getEmpName()));

        // Using of() methid of static class we cna create a stream in java
       // Stream<String> stream = Stream.of("hello","hola", "hallo", "ciao");

        // Intermediate operation will provide output when the terminal operation is invoked


    }
}
