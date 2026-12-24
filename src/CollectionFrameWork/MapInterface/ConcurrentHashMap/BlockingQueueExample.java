package CollectionFrameWork.MapInterface.ConcurrentHashMap;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class BlockingQueueExample {
    public static void main(String[] args) {

        // Producer–Consumer Example Using BlockingQueue

        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);

        // producer

        Runnable producer = () ->{

           try {
               for(int i = 0; i <= 10; i++){
                   System.out.println("producing : " +i);
                   queue.put(i); // // waits if full
               }
           }
           catch(InterruptedException e){
               Thread.currentThread().interrupt();
           }
        };

        // Consumer

        Runnable consumer = () ->{

           try {
              while (true){
                  int item = queue.take(); // // waits if empty
                  System.out.println("consuming : "+item);
              }
           }
           catch (InterruptedException e){
               Thread.currentThread().interrupt();
           }
        };

        new Thread(producer).start();
        new Thread(consumer).start();
    }
}
