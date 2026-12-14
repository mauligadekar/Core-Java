package Multhreading.ConceptExplored;

public class WithoutAutomicInteger {


    // Shared variable without AtomicInteger
    static int count = 0;

    public static void main(String[] args) throws InterruptedException {

        Runnable task = () -> {

            for (int i = 0; i < 1000; i++) {

                // Not thread-safe
                count++;
            }
        };

        // Creating three threads
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        Thread t3 = new Thread(task);

        // Starting threads
        t1.start();
        t2.start();
        t3.start();

        // Waiting for all threads to complete
        t1.join();
        t2.join();
        t3.join();

        // Displaying results
        System.out.println("Expected Count: 3000");
        System.out.println("Actual Count: " + count);
   }
}
