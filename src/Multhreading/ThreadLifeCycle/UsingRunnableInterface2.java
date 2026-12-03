package Multhreading.ThreadLifeCycle;

class MyRunnable implements Runnable{

    public void run(){
        System.out.println("Thread is running ");
    }
}
public class UsingRunnableInterface2 {
    public static void main(String[] args) {

       // MyRunnable r1 = new MyRunnable();

        Thread t1 = new Thread(() -> System.out.println("Thread is running"));

        t1.start();

    }
}
