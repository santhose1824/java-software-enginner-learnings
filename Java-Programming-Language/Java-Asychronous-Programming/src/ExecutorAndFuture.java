import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

// Example 3: ExecutorService and Future
// A thread pool reuses threads. submit() returns a Future, a handle to a
// result that will exist later. Limitation: Future.get() blocks.
public class ExecutorAndFuture {

    public static void main(String[] args) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(4);

        try {
            // Submit a task that returns a value
            Future<Integer> future = pool.submit(() -> {
                Thread.sleep(1000);
                return 42;
            });

            System.out.println("Doing other work while the task runs...");

            // get() BLOCKS the current thread until the result is ready
            Integer result = future.get();
            System.out.println("Result = " + result);
        } finally {
            // Always shut the pool down, or the JVM may never exit
            pool.shutdown();
        }
    }
}
