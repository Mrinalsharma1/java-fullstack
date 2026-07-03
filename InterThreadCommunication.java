package adv_java;

class Shared{
    int data;
    boolean available = false;

    synchronized void producer(int value) throws InterruptedException {
        while (available) wait();

        data = value;
        System.out.println("producer "+ value);

        available = true;
        notify();
    }

    synchronized void consumer() throws Exception{
        while (!available) wait();
        System.out.println("Consumed "+ data);

        available = false;
        notify();
    }
}

public class InterThreadCommunication {
    public static void main(String[] args) {
        Shared obj = new Shared();

        Thread producer = new Thread(()-> {
            try{
                for (int i=1;i<=5;i++){
                    obj.producer(i);
                }
            } catch (InterruptedException e) {}
        });

        Thread consumer = new Thread(()-> {
            try{
                for (int i=1;i<=5;i++){
                    obj.consumer();
                }
            } catch (Exception e) {}
        });

        producer.start();
        consumer.start();

    }
}

//it will allow synchronized thread to communicate and share the resource.
//wait() - it will force the current thread to release it's lock and enter into waiting state until another thread invokes notift() or notifyAll().
//notify() - wakeup the thread
//notify All() - it will ensure all the thread wakeup and get work.
