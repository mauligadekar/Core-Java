package Multhreading.DeadLock9;

// Maintain a fixed lock ordering

public class DeadlockHandling6 {
    public static void main(String[] args) {

        String lock1 = "Lock-1";
        String lock2 = "Lock-2";

        // Thread 1
        Thread t1 = new Thread(() -> {

            synchronized (lock1) {

                System.out.println("Thread 1 acquired Lock-1");

                synchronized (lock2) {

                    System.out.println("Thread 1 acquired Lock-2");

                    System.out.println("Thread 1 completed");
                }
            }
        });

        // Thread 2
        Thread t2 = new Thread(() -> {

            synchronized (lock1) {

                System.out.println("Thread 2 acquired Lock-1");

                synchronized (lock2) {

                    System.out.println("Thread 2 acquired Lock-2");

                    System.out.println("Thread 2 completed");
                }
            }
        });

        t1.start();
        t2.start();
    }
}
