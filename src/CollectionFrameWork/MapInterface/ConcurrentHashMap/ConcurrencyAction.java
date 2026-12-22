package CollectionFrameWork.MapInterface.ConcurrentHashMap;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrencyAction {
    public static void main(String[] args) {

        ConcurrentHashMap<Integer, String> map = new ConcurrentHashMap<>();
        Runnable writer = () -> {
            for(int i = 0; i < 100; i++) {
                map.put(i, Thread.currentThread().getName() + "-" + i);
            }
        };

        Thread t1 = new Thread(writer, "Thread-1");
        Thread t2 = new Thread(writer, "Thread-2");

        t1.start(); t2.start();

    }
}
// Multiple threads can safely write to the map simultaneously.
//No ConcurrentModificationException occurs.