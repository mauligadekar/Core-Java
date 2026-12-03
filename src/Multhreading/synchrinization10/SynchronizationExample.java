package Multhreading.synchrinization10;


class BankAccount {

    int balance = 10000;

    void withdraw(int amount) {

        System.out.println(
                Thread.currentThread().getName() + " is trying to withdraw...");

        synchronized (this) { // synchronized blcok

            System.out.println(
                    Thread.currentThread().getName() + " entered synchronized block");

            if (balance >= amount) {

                System.out.println("Processing withdrawal...");

                balance = balance - amount;

                System.out.println("Withdrawal successful!");

            } else {

                System.out.println("Insufficient balance!");

            }

            System.out.println("Remaining Balance: " + balance);
        }
    }
}
public class SynchronizationExample {
    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        Thread t1 = new Thread(() -> account.withdraw(6000), "Thread-1");

        Thread t2 = new Thread(() -> account.withdraw(5000), "Thread-2");

        t1.start();
        t2.start();
    }
}




//Why?
//- Initial balance = ₹10,000.
//- Thread-1 withdraws ₹6,000.
//- Remaining balance = ₹4,000.
//- Thread-2 tries to withdraw ₹5,000.
//- ₹4,000 is insufficient.