package Multhreading.ThreadLifeCycle;

class MyThread implements Runnable{

    public void run(){
        System.out.println("New Thread is Running");

        for(int i = 0; i <=5; i++){

            System.out.println(i);
        }

        System.out.println(Thread.currentThread());
    }
}

public class ByImplementingRunableInterface {
    public static void main(String[] args) {

        System.out.println("Main Thread is Running");

        MyThread th = new MyThread();

        Thread t = new Thread(th);

        t.start();
    }
}
