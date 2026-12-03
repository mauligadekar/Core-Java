package Multhreading.synchrinization10;

class Table{
    synchronized void printTable(int n){

        for(int i = 1; i <=5; i++){

            System.out.println(n * i);

            try{
                Thread.sleep(400);
            }
            catch (InterruptedException ae){

                System.out.println(ae);
            }
        }
    }
}

class Thread3 extends Thread{
    // Declaration of variable t of class type Table.
    Table t;

    // Declare one parameterized constructor and pass variable t as a parameter.
    Thread3(Table t)
    {
        this.t = t;
    }
    public void run()
    {
        t.printTable(2);
    }
}

class Thread4 extends Thread{

    Table t;
    Thread4(Table t)
    {
        this.t = t;
    }
    public void run()
    {
        t.printTable(10);
    }
}

public class ThreadSynchronization {
    public static void main(String[] args) {

        // Create an object of class Table.
        Table obj = new Table();

        Thread3 t1 = new Thread3(obj);
        Thread4 t2 = new Thread4(obj);

        t1.start();
        t2.start();
    }
}
