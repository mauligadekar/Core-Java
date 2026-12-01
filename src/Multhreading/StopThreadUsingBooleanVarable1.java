package Multhreading;

class Thread1 extends Thread {
    boolean stop = false;

    public void run() {
        System.out.println("Thread is running");
        int i = 0;
        while (i < 10) {
            System.out.println("i: " + i);
            if (i == 5)
                if (stop == true) // Come out of run() method.
                    return;
            i = i + 1;
        }
    }
}

public class StopThreadUsingBooleanVarable1 {
    public static void main(String[] args) {

        Thread1 th1 = new Thread1();
        Thread t1 = new Thread(th1);
        t1.start();
        th1.stop = true;
    }
}
