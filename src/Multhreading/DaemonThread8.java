package Multhreading;

public class DaemonThread8 {
    public static void main(String[] args) {

        // Creating a thread
        Thread t1 = new Thread(() -> {

            while (true) {

                System.out.println("Daemon thread is running...");

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    return;
                }
            }
        });

        // Making thread a daemon thread

//        Main thread completes after 3 seconds.
//       Daemon thread is still running.
//       No user threads remain.
//       JVM can terminate.

        t1.setDaemon(true); // daenib thread

//        Your t1 thread is still running.
//        JVM must wait for t1 to finish.
//         But while(true) never finishes.

//        t1.setDaemon(false); // user thread

        // Starting the thread
        //true means daemon thread
        //false means user thread.
        t1.start();

        // Main thread work
        System.out.println("Main thread is running...");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Main thread completed!");

    }
}
