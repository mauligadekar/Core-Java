package Multhreading.ThreadLifeCycle;

public class MainThread1 {
    public static void main(String[] args) {

        // Create a Thread object by calling currentThread() method of class Thread.
        Thread obj = Thread.currentThread();

        System.out.println("Current thread is " +obj); // line 7
        System.out.println("Name of current thread is " +obj.getName()); // returns the name of thread
    }
}

/*
currentThread() is a static method in a class Thread.

“Thread[main,5,main]” on screen.
In the square bracket, the first value,
main represents the name of thread; second value 5 represents the priority of main thread.

Every thread will have a priority number associated with it that can be range from 1 to 10.
1 is the minimum priority and 10 is the maximum priority of a thread.
if we cross the range the we will get IligalArgumentsException
The third value main represents the name of group to which main thread belongs.
 */