package Multhreading.ConceptExplored;

import java.util.concurrent.atomic.AtomicInteger;

public class AutomicIntegerExample2 {

    // Shared variable without AtomicInteger
//    static int count = 0;

    public static void main(String[] args) throws InterruptedException {

        // using Automic Integer
         AtomicInteger count = new AtomicInteger(0);

            Runnable task = () -> {

                for (int i = 0; i < 1000; i++) {

                    // using Automic Integer
                    count.incrementAndGet();

                    // without Automic Integer
                    // count++;
                }
            };

            Thread t1 = new Thread(task); // Thread 1 increments 1000 times.
            Thread t2 = new Thread(task); // Thread 2 increments 1000 times.
            Thread t3 = new Thread(task); // Thread 3 increments 1000 times.

            t1.start();
            t2.start();
            t3.start();

            t1.join();
            t2.join();
            t3.join();

            System.out.println("Final Count: " + count.get());

            // without Automic Integer => it will give different output sometime instead 3000
//        System.out.println("Expected Count: 3000"); // like 2700, 2400 like this
//        System.out.println("Actual Count: " + count);

    }
}

//    Why 3000?
//- Thread 1 increments 1000 times.
//- Thread 2 increments 1000 times.
//- Thread 3 increments 1000 times.
//            Total = 3000.
//
//    AtomicInteger ensures that each increment operation is thread-safe.