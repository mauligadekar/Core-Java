package Multhreading;


class SharedResource {

    volatile boolean flag = true;

}

public class VolatileExample {

    public static void main(String[] args) {

        SharedResource resource = new SharedResource();

        // Thread 1
        Thread t1 = new Thread(() -> {

            while (resource.flag) {

                // Waiting for flag to become false

            }

            System.out.println("Thread 1 stopped");

        });

        t1.start();

        // Main thread
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        resource.flag = false;

        System.out.println("Main thread changed flag to false");
    }
}
