package Multhreading.DeadLock9;
import java.util.concurrent.locks.ReentrantLock;
public class DeadlockUsingTryLock7 {
    public static void main(String[] args) {

        ReentrantLock lock1 = new ReentrantLock();
        ReentrantLock lock2 = new ReentrantLock();

        Thread t1 = new Thread(() -> {

            try {
                if (lock1.tryLock()) {

                    try {
                        System.out.println("Thread 1 acquired Lock-1");

                        if (lock2.tryLock()) {

                            try {
                                System.out.println("Thread 1 acquired Lock-2");
                            } finally {
                                lock2.unlock();
                            }

                        } else {
                            System.out.println("Thread 1 could not acquire Lock-2");
                        }

                    } finally {
                        lock1.unlock();
                    }
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        Thread t2 = new Thread(() -> {

            try {
                if (lock2.tryLock()) {

                    try {
                        System.out.println("Thread 2 acquired Lock-2");

                        if (lock1.tryLock()) {

                            try {
                                System.out.println("Thread 2 acquired Lock-1");
                            } finally {
                                lock1.unlock();
                            }

                        } else {
                            System.out.println("Thread 2 could not acquire Lock-1");
                        }

                    } finally {
                        lock2.unlock();
                    }
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        t1.start();
        t2.start();
    }
}
