import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ForkJoinPool;

// Example 16: Don't block the common pool
// The common pool is small (about CPU cores - 1 threads) and shared by the whole
// JVM, including parallel streams. Blocking tasks can starve everything else.
// Give blocking work its own executor.
public class CommonPoolStarvation {

    static void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        System.out.println("Common pool parallelism: " + ForkJoinPool.commonPool().getParallelism());

        // BAD: a long blocking task occupies a scarce common-pool thread
        // CompletableFuture.supplyAsync(() -> { sleep(5000); return 1; });

        // GOOD: a dedicated pool for blocking work
        ExecutorService blockingPool = Executors.newFixedThreadPool(8);
        try {
            CompletableFuture.supplyAsync(() -> {
                        sleep(500);
                        return "blocking work done on " + Thread.currentThread().getName();
                    }, blockingPool)
                    .thenAccept(System.out::println)
                    .join();
        } finally {
            blockingPool.shutdown();
        }
    }
}
