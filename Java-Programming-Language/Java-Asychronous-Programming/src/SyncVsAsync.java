import java.util.concurrent.CompletableFuture;

// Example 1: Synchronous vs asynchronous
// Sync: each call waits for the previous one to finish.
// Async: both calls run at the same time, so total time is shorter.
public class SyncVsAsync {

    static void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        // --- Synchronous: 500 ms + 500 ms = about 1000 ms ---
        long start = System.currentTimeMillis();
        sleep(500);
        sleep(500);
        System.out.println("Sync took  ~" + (System.currentTimeMillis() - start) + " ms");

        // --- Asynchronous: both tasks overlap, about 500 ms ---
        start = System.currentTimeMillis();
        CompletableFuture<Void> a = CompletableFuture.runAsync(() -> sleep(500));
        CompletableFuture<Void> b = CompletableFuture.runAsync(() -> sleep(500));

        // Wait for both to finish before measuring
        CompletableFuture.allOf(a, b).join();
        System.out.println("Async took ~" + (System.currentTimeMillis() - start) + " ms");
    }
}
