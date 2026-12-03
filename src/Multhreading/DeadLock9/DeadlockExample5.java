package Multhreading.DeadLock9;

public class DeadlockExample5 {
    public static void main(String[] args) {

        // Creating two shared objects
        String lock1 = "Lock-1";
        String lock2 = "Lock-2";

        // Thread1

        Thread t1 = new Thread(() ->{

            synchronized (lock1){
                System.out.println("Thread1 Holding Lock-1");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                System.out.println("Thread 1: Waiting for Lock-2");

                synchronized (lock2) {
                    System.out.println("Thread 1: Holding Lock-1 and Lock-2");
                }
            }
        });


        // Thread 2
        Thread t2 = new Thread(() -> {

            synchronized (lock2) {

                System.out.println("Thread 2: Holding Lock-2");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                System.out.println("Thread 2: Waiting for Lock-1");

                synchronized (lock1) {
                    System.out.println("Thread 2: Holding Lock-2 and Lock-1");
                }
            }
        });

        t1.start();
        t2.start();
    }
}
