import java.util.concurrent.CompletableFuture;

// Example 7: thenCombine
// Run two INDEPENDENT tasks in parallel and merge their results.
// The combining function runs once both are finished.
public class ThenCombine {

    static void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        long start = System.currentTimeMillis();

        // Both tasks start immediately and run in parallel
        CompletableFuture<Integer> price = CompletableFuture.supplyAsync(() -> {
            sleep(500);
            return 100;
        });
        CompletableFuture<Integer> tax = CompletableFuture.supplyAsync(() -> {
            sleep(500);
            return 18;
        });

        // Merge when both are done
        int total = price.thenCombine(tax, (p, t) -> p + t).join();

        System.out.println("Total: " + total);
        System.out.println("Took ~" + (System.currentTimeMillis() - start) + " ms (not 1000)");
    }
}
