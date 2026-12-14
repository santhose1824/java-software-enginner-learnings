import java.util.concurrent.CompletableFuture;

// Example 5: thenApply, thenAccept, thenRun
// thenApply  -> receives the result, returns a NEW value (like map)
// thenAccept -> receives the result, returns nothing (consume it)
// thenRun    -> receives nothing, just runs an action afterward
public class ThenApplyAcceptRun {

    public static void main(String[] args) {
        CompletableFuture.supplyAsync(() -> "hello")
                .thenApply(s -> s.toUpperCase())                    // "HELLO"
                .thenApply(s -> s + "!")                            // "HELLO!"
                .thenAccept(s -> System.out.println("Got: " + s))   // consume
                .thenRun(() -> System.out.println("All done"))      // final action
                .join(); // only here so the program waits before exiting
    }
}
