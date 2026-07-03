package adv_java;

class MyRunnable implements Runnable{

    @Override
    public void run() {
        System.out.println("Runnable thread : "+ Thread.currentThread().getName());
    }
}

public class RunnableThreadEx {
    public static void main(String[] args) {
        Thread t1 = new Thread(new MyRunnable());
        t1.start();
        System.out.println("Main thread running");
    }
}
