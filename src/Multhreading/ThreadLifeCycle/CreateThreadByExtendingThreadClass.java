package Multhreading.ThreadLifeCycle;

class Myclass extends Thread{

    public void run(){

        System.out.println("New Thread is Running");
    }
}

public class CreateThreadByExtendingThreadClass {
    public static void main(String[] args) {

        System.out.println("Main Thread is Running ");

        Myclass obj = new Myclass();

        Thread th = new Thread(obj);

        th.start();
    }
}

// Thread class start method is responsible to start to start our thread
// start method internally calls run() method