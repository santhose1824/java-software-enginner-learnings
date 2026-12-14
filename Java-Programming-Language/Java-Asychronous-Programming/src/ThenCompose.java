import java.util.List;
import java.util.concurrent.CompletableFuture;

// Example 6: thenCompose
// Use it when the NEXT step is itself asynchronous (returns a CompletableFuture).
// It flattens the result, like flatMap. thenApply would give you a nested future.
public class ThenCompose {

    record User(int id, String name) {}

    static void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    // Simulated async call #1
    static CompletableFuture<User> getUser(int id) {
        return CompletableFuture.supplyAsync(() -> {
            sleep(300);
            return new User(id, "Asha");
        });
    }

    // Simulated async call #2, which depends on the result of #1
    static CompletableFuture<List<String>> getOrders(User user) {
        return CompletableFuture.supplyAsync(() -> {
            sleep(300);
            return List.of(user.name() + "-order-1", user.name() + "-order-2");
        });
    }

    public static void main(String[] args) {
        // Correct: thenCompose gives CompletableFuture<List<String>>
        getUser(1)
                .thenCompose(user -> getOrders(user))
                .thenAccept(orders -> System.out.println("Orders: " + orders))
                .join();

        // Wrong: thenApply gives a NESTED future, CompletableFuture<CompletableFuture<...>>
        CompletableFuture<CompletableFuture<List<String>>> nested =
                getUser(1).thenApply(user -> getOrders(user));
        System.out.println("Nested needs two joins: " + nested.join().join());
    }
}
