package Multhreading;

class A implements Runnable{

    public void run(){

        System.out.println(Thread.currentThread());
    }
}

public class ThreadPriority {
    public static void main(String[] args) {

        A a = new A();

        Thread th = new Thread(a, "NewThread");
        th.setPriority(2); // Setting the priority of thread.

        System.out.println("Thread Priority is :" +th.getPriority());
        System.out.println("Thread Name is : " +th.getName());
        th.start();
    }
}

// Noraml or default priority is 5