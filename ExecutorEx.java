package adv_java;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorEx {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        executorService.submit(()->{
            System.out.println("Task 1 By "+Thread.currentThread().getName());
        });

        executorService.submit(()->{
            System.out.println("Task 2 By "+Thread.currentThread().getName());
        });
        executorService.shutdown();
    }
}
//callable -> it will return value
//runnable -> does not return value
//submit() -> return future, capture exception
// execute() -> return void, direct throw exception

