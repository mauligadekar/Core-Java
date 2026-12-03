package Multhreading.Methods;

class Message{

    private String message;
    private boolean hasMessage = false;

    public synchronized void sendMessage(String msg){

        while(hasMessage){
            try{
                wait();
            }
            catch (InterruptedException e){
                System.out.println("Inside catch block for sendMessage() method");
            }
        }

        this.message = msg;
        hasMessage = true;
        System.out.println("sent : " +msg);
        notify();// notify the receiver thread
    }

    public synchronized void receiveMessage() {
        while (!hasMessage) {  // If no message is available, then wait
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println("Inside catch block for receiveMessage() method");
            }
        }
        System.out.println("Received: " + message);
        hasMessage = false;
        notify();  // Notify the sender thread
    }
}

public class WaitNotifyExample {
    public static void main(String[] args) {

        Message msg = new Message();

        Thread sender = new Thread(() -> {
            String[] messages = {
                    "Hello", "How are you?", "How's your day going?", "Goodbye"
            };

            for (String m : messages) {
                msg.sendMessage(m);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "Sender");

        Thread receiver = new Thread(() -> {
            for (int i = 0; i < 4; i++) {
                msg.receiveMessage();
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }, "Receiver");

        sender.start();
        receiver.start();
    }
}
