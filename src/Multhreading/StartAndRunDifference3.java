package Multhreading;

public class StartAndRunDifference3 {
    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            System.out.println("Name of My Thread is : " +Thread.currentThread().getName());
        });

        t1.start(); // create a new Thread Thread-0
       // t1.run();  //  main thread new thread wont create
        // we are calling run on main thread

        // interview question : can we start the same thread twice?
        // likw t1.start();
         //      t1.start();
        // NO we will get exception  IllegalThreadStateException
    }
}
