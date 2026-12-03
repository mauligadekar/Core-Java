package Multhreading.Methods;

class C implements Runnable {
    public void run() {
        System.out.println("Hello");
        try {
            Thread.sleep(2000); // Pausing running thread for 2 sec.
        } catch (InterruptedException ie) {
            System.out.println(ie.getMessage());
        }
        System.out.println("Java");
        System.out.println(Thread.currentThread());
    }

    void m1() {
        System.out.println("m1 method");
    }
}
public class ThreadSleepMethod {
    public static void main(String[] args) {

        C a = new C();
        Thread t = new Thread(a, "Child Thread");
        t.start();
        System.out.println("Number of active threads: " +Thread.activeCount());
        a.m1();
    }
}
