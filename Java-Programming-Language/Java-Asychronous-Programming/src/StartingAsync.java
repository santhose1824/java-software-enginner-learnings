import java.util.concurrent.CompletableFuture;

// Example 4: Starting async work with CompletableFuture
// supplyAsync -> task that RETURNS a value
// runAsync    -> task that returns nothing
// Both run on ForkJoinPool.commonPool() by default.
public class StartingAsync {

    public static void main(String[] args) {
        // Returns a value
        CompletableFuture<String> withValue = CompletableFuture.supplyAsync(() -> {
            System.out.println("supplyAsync on: " + Thread.currentThread().getName());
            return "Hello";
        });

        // Returns nothing
        CompletableFuture<Void> noValue = CompletableFuture.runAsync(() ->
                System.out.println("runAsync on: " + Thread.currentThread().getName()));

        // join() waits for completion (use it sparingly, mostly at the very end)
        System.out.println("Value: " + withValue.join());
        noValue.join();
    }
}
