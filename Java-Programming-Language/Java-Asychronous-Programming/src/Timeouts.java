import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.TimeUnit;

// Example 10: Timeouts (Java 9+)
// orTimeout         -> fails with TimeoutException
// completeOnTimeout -> completes with a default value instead
public class Timeouts {

    static void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        // orTimeout: the task takes 2 s but we only allow 500 ms
        try {
            CompletableFuture.supplyAsync(() -> { sleep(2000); return "slow result"; })
                    .orTimeout(500, TimeUnit.MILLISECONDS)
                    .join();
        } catch (CompletionException e) {
            System.out.println("orTimeout -> " + e.getCause().getClass().getSimpleName());
        }

        // completeOnTimeout: use a default instead of failing
        String value = CompletableFuture.supplyAsync(() -> { sleep(2000); return "slow result"; })
                .completeOnTimeout("default value", 500, TimeUnit.MILLISECONDS)
                .join();
        System.out.println("completeOnTimeout -> " + value);
    }
}
