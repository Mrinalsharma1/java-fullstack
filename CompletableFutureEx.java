package adv_java;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureEx {
    public static void main(String[] args) throws InterruptedException {
        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(()->{
            try{
                Thread.sleep(2000);
            }catch (Exception e){};
            return 10;
        });

        future.thenApply(res -> res *2)
                .thenAccept(res -> System.out.println("final res : "+ res));

        System.out.println("Main thread not blocked");

        Thread.sleep(3000);
    }
}


// CompletableFuture<User> user = getUser();
// CompletableFuture<Orders> order = getOrders();
// CompletableFuture.allOf(user,orders).join();
