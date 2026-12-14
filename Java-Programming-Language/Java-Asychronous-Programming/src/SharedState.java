import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;

// Example 15: Shared mutable state
// Async tasks run concurrently, so unsynchronized updates can be lost.
// Use AtomicInteger, ConcurrentHashMap, locks, or immutable data.
// Note: the unsafe counter may still look correct on a machine with few cores.
public class SharedState {

    public static void main(String[] args) {
        int[] unsafe = {0};                       // plain int: NOT thread-safe
        AtomicInteger safe = new AtomicInteger(); // thread-safe

        CompletableFuture<?>[] tasks = new CompletableFuture[100];
        for (int i = 0; i < tasks.length; i++) {
            tasks[i] = CompletableFuture.runAsync(() -> {
                for (int j = 0; j < 1000; j++) {
                    unsafe[0]++;            // race condition: updates can be lost
                    safe.incrementAndGet(); // atomic: always correct
                }
            });
        }
        CompletableFuture.allOf(tasks).join();

        System.out.println("Expected: 100000");
        System.out.println("Unsafe  : " + unsafe[0] + " (often less on multi-core machines)");
        System.out.println("Atomic  : " + safe.get());
    }
}
