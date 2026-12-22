package Multhreading.synchrinization10;

public class Synchronization implements Runnable {
    public static void main(String[] args) {

        Synchronization sync = new Synchronization();

        Thread t1 = new Thread(sync);
        t1.setName("Thread-1");
        t1.start();   // Runnable

        Thread t2 = new Thread(sync);
        t2.setName("Thread-2");
        t2.start();    // Runnable

    }

    @Override
    // this is method level synchronization
    public synchronized void run(){ // only one thread can execute particular block of code

        for(int i = 0; i < 3; i++){
               System.out.println("Counter is " + i + " Currently executing thread " +Thread.currentThread().getName());


        // this is block level synchronized
//        synchronized (this){ // this keywordss refer to the currect object or thread
//

//            for(int i = 0; i < 3; i++){
//                System.out.println("Counter is " + i + " Currently executing thread " +Thread.currentThread().getName());
////
            }
        }

    }

