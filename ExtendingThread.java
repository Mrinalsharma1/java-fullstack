package adv_java;

class DemoThread extends Thread{
    @Override
    public void run() {
        System.out.println("threading is running : "+ Thread.currentThread().getName());
    }
}

public class ExtendingThread {
    public static void main(String[] args) {
        DemoThread t1 = new DemoThread();
        t1.start();
        System.out.println("main thread is running : "+ Thread.currentThread().getName());
    }
}


//multithreading allows multiple thread to execute/run concurrently within a process to improve performance and responsiveness.
// process is an independent program currently executing in own dedicated memory.
// thread is the smallest unit of execution within the process.

//Thread Lifecycle -> new -> Runnable -> running -> waithing/blocked ->terminated