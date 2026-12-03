
package Multhreading.ThreadLifeCycle;

class MultipleThread extends Thread {
    // Declare a String variable to represent task.
    String task;

    MultipleThread(String task)
    {
        this.task = task;
    }
    public void run()
    {
        for(int i = 1; i <= 5; i++)
        {
            System.out.println(task+ " : " +i);
            try {
                Thread.sleep(1000); // Pause the thread execution for 1000 milliseconds.
            } catch(InterruptedException ie) {
                System.out.println(ie.getMessage());
            }
        } // end of for loop.
    } // end of run() m
}

public class CreateMultipleThreads {

    public static void main(String[] args) {

        // Create two thread objects to represent two tasks.
// Passing task as an argument to its constructor.
        MultipleThread th1 = new MultipleThread("Cut the ticket");
        MultipleThread th2 = new MultipleThread("Show your seat number");

// Create two objects of Thread class and pass two objects as parameter to constructor of Thread class.
        Thread t1 = new Thread(th1);
        Thread t2 = new Thread(th2);
        t1.start();
        t2.start();
    }
}
