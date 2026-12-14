package Multhreading.ConceptExplored;

import java.util.concurrent.atomic.AtomicInteger;

public class AutomicIntegerExample {
    public static void main(String[] args) {

        // Creates an atomic integer with an initial value of 0.
        AtomicInteger count = new AtomicInteger(0);

       // Increases the value by 1 and returns the updated value.
        count.incrementAndGet();

        // Returns the current value.
        System.out.println(count.get()); // 1
    }
}
