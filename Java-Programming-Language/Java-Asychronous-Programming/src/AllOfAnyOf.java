import java.util.concurrent.CompletableFuture;

// Example 8: allOf and anyOf
// allOf -> completes when EVERY future has completed
// anyOf -> completes when the FIRST future completes
public class AllOfAnyOf {

    static void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        // ----- allOf -----
        CompletableFuture<String> a = CompletableFuture.supplyAsync(() -> { sleep(300); return "A"; });
        CompletableFuture<String> b = CompletableFuture.supplyAsync(() -> { sleep(600); return "B"; });
        CompletableFuture<String> c = CompletableFuture.supplyAsync(() -> { sleep(900); return "C"; });

        CompletableFuture.allOf(a, b, c)
                // join() is safe here because all three are already complete
                .thenRun(() -> System.out.println("All results: " + a.join() + b.join() + c.join()))
                .join();

        // ----- anyOf -----
        CompletableFuture<String> slow = CompletableFuture.supplyAsync(() -> { sleep(800); return "slow"; });
        CompletableFuture<String> fast = CompletableFuture.supplyAsync(() -> { sleep(100); return "fast"; });

        // anyOf returns Object because the futures could have different types
        Object first = CompletableFuture.anyOf(slow, fast).join();
        System.out.println("First to finish: " + first);
    }
}
