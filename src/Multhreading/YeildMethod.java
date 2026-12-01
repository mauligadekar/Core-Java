package Multhreading;

import java.awt.geom.Dimension2D;

class D implements Runnable {
    public void run() {
        System.out.println(Thread.currentThread());
// Calling yield() method on current thread to move back into the runnable state from running state.
        Thread.yield();
        System.out.println(Thread.currentThread());
    }
}
public class YeildMethod {
    public static void main(String[] args) {

        D d1 = new D();
        Thread t1 = new Thread(d1, "Firat Chile Thread");

        D d2 = new D();
        Thread t2 = new Thread(d2, "Second Child Thread");

        t1.start();
        t2.start();


    }
}
