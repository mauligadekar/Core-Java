package Multhreading.ThreadLifeCycle;

class Mythread extends Thread {
    public void run() {
        System.out.println("Thread is Running");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println("Inside catch block!!!");
        }
      }
    }


public class ThreadLifeCycle {
    public static void main(String[] args) {

        Thread t = new Thread(() -> System.out.println("Thread is running"));
        t.start();
        System.out.println("Thread State: " + t.getState());

        //Thread.sleep(1000);

        try {
            // Main thread waits for the created thread to finish.
            t.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // After the complete execution of thread, it goes into the dead state.
        System.out.println("Is thread alive? " + t.isAlive());
        System.out.println("Thread has reached the Dead state.");
    }
}

// Thread is running
//Thread State: RUNNABLE