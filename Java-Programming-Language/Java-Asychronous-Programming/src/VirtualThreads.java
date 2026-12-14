import java.util.concurrent.Executors;
import java.util.concurrent.Future;

// Example 14: Virtual threads (Java 21+)
// Write simple blocking code. The JVM runs huge numbers of lightweight virtual
// threads on a few OS threads, so blocking is cheap.
public class VirtualThreads {

    static void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) throws Exception {
        // Part 1: two blocking calls in parallel, written in plain style
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            Future<String> user = executor.submit(() -> { sleep(1000); return "Asha"; });
            Future<String> cart = executor.submit(() -> { sleep(1500); return "3 items"; });
            System.out.println(user.get() + " / " + cart.get());
        }

        // Part 2: 10,000 blocking tasks, which would be painful with platform threads
        long start = System.currentTimeMillis();
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 10_000; i++) {
                executor.submit(() -> sleep(1000));
            }
        } // close() waits for all tasks to finish
        System.out.println("10,000 tasks took ~" + (System.currentTimeMillis() - start) + " ms");
    }
}
