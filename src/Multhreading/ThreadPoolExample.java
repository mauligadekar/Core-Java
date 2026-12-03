package Multhreading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPoolExample {
    public static void main(String[] args) {

        // Create a Thread Pool containing 3 threads.
        ExecutorService executor = Executors.newFixedThreadPool(3);

        // Submit 5 tasks.
        for (int i = 1; i <= 5; i++) {

            int taskId = i;

            executor.execute(() -> {

                System.out.println(
                        "Task " + taskId +
                                " executed by " +
                                Thread.currentThread().getName()
                );

            });
        }

        // Shutdown the ExecutorService.
        executor.shutdown();
    }
}

// - We created only 3 threads.
//- We submitted 5 tasks.
//- Thread 1 executed Task 1 and Task 4.
//- Thread 2 executed Task 2 and Task 5.
//- Thread 3 executed Task 3.
//This demonstrates Thread Reusability.