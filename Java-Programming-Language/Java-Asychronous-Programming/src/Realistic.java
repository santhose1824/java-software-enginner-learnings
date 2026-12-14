import java.util.concurrent.CompletableFuture;

// Example 13: A realistic example
// Fetch a user and their cart in parallel, combine them, handle errors.
// Total time is about the slowest call (1500 ms), not the sum (2500 ms).
public class Realistic {

    static void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    static String fetchUser() { sleep(1000); return "Asha"; }
    static String fetchCart() { sleep(1500); return "3 items"; }

    public static void main(String[] args) {
        long start = System.currentTimeMillis();

        // Both calls start right away
        CompletableFuture<String> user = CompletableFuture.supplyAsync(Realistic::fetchUser);
        CompletableFuture<String> cart = CompletableFuture.supplyAsync(Realistic::fetchCart);

        String result = user
                .thenCombine(cart, (u, c) -> u + " has " + c)       // merge results
                .exceptionally(ex -> "Error: " + ex.getMessage())   // handle failures
                .join();

        System.out.println(result);
        System.out.println("Took ~" + (System.currentTimeMillis() - start) + " ms");
    }
}
