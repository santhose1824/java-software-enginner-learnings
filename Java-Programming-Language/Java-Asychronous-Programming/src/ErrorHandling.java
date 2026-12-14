import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

// Example 9: Error handling
// Exceptions inside async stages do NOT crash the program. They are stored in
// the future, so you must handle them explicitly.
public class ErrorHandling {

    public static void main(String[] args) {
        // exceptionally: recover from an error with a fallback value
        String r1 = CompletableFuture.<String>supplyAsync(() -> {
                    throw new RuntimeException("Boom");
                })
                .exceptionally(ex -> "fallback (" + ex.getMessage() + ")")
                .join();
        System.out.println("exceptionally -> " + r1);

        // handle: receives BOTH result and exception, returns a new value
        String r2 = CompletableFuture.supplyAsync(() -> 10 / 0)
                .handle((result, ex) -> ex != null ? "failed: " + ex.getCause() : "ok: " + result)
                .join();
        System.out.println("handle        -> " + r2);

        // whenComplete: for side effects such as logging.
        // It does NOT change the result, so the exception still propagates.
        try {
            CompletableFuture.supplyAsync(() -> {
                        throw new IllegalStateException("bad");
                    })
                    .whenComplete((result, ex) -> System.out.println("whenComplete saw: " + ex))
                    .join();
        } catch (CompletionException e) {
            System.out.println("join() still threw: " + e.getCause());
        }
    }
}
