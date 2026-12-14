import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

// Example 11: Using your own executor
// Don't rely on the common pool for blocking or important work.
// Pass your own executor so you control the thread count and names.
public class CustomExecutor {

    static void log(String msg) {
        System.out.println("[" + Thread.currentThread().getName() + "] " + msg);
    }

    public static void main(String[] args) {
        // Counter used to give each thread a readable name
        AtomicInteger counter = new AtomicInteger(1);

        // A pool of 3 threads with readable names
        ExecutorService ioPool = Executors.newFixedThreadPool(3, runnable -> {
            Thread t = new Thread(runnable);
            t.setName("io-pool-" + counter.getAndIncrement());
            return t;
        });

        try {
            CompletableFuture.supplyAsync(() -> {
                        log("querying database");
                        return "row";
                    }, ioPool)                                   // run on ioPool
                    .thenApplyAsync(row -> {
                        log("transforming " + row);
                        return row + "!";
                    }, ioPool)                                   // also on ioPool
                    .thenAccept(result -> log("result: " + result))
                    .join();
        } finally {
            ioPool.shutdown(); // always shut down your own pools
        }
    }
}