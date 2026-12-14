import java.util.concurrent.CompletableFuture;

// Example 12: thenApply vs thenApplyAsync
// thenApply      -> runs on the thread that completed the previous stage
//                   (or on the CALLER if the previous stage is already done)
// thenApplyAsync -> always submitted to a pool, possibly a different thread
public class ApplyVsApplyAsync {

    static void log(String msg) {
        System.out.println("[" + Thread.currentThread().getName() + "] " + msg);
    }

    public static void main(String[] args) throws Exception {
        CompletableFuture<String> stage1 = CompletableFuture.supplyAsync(() -> {
            log("stage 1");
            return "x";
        });

        // Make sure stage 1 is already complete before attaching more stages
        Thread.sleep(200);

        stage1.thenApply(s -> {
            log("thenApply (runs on the caller because stage 1 is done)");
            return s;
        }).join();

        stage1.thenApplyAsync(s -> {
            log("thenApplyAsync (always submitted to a pool)");
            return s;
        }).join();
    }
}
