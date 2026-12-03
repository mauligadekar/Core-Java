package Multhreading.Methods;

class X implements Runnable {
    public void run() {
        System.out.println("Child thread is running");
        for (int i = 1; i <= 4; i++) {
            System.out.println("I: " + i);
        }
        System.out.println("Child thread is ending");
    }
}

public class JoinMethod {
    public static void main(String[] args) {

        X x = new X();
        Thread t = new Thread(x);
        t.start(); // thread t is ready to run.

// join() method is called inside the main thread (current thread) through Thread t.
        try
        {
            t.join(); // Wait for thread t to end.
            // overloaded version of join() method
            //  t.join(1000); // Wait for thread t to end till 1 sec.
        }
        catch(InterruptedException ie)
        {
            ie.printStackTrace();
        }
        System.out.println("Main Thread is ending");
    }

    }
// The main method will wait for thread t to end until thread t completes execution.
