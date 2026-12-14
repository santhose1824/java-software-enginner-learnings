// Example 2: Raw threads
// The most basic way to run code in the background.
// Drawbacks: no return value, awkward error handling, expensive to create many.
public class RawThread {

    public static void main(String[] args) throws InterruptedException {
        // Create a thread and give it the work to do
        Thread worker = new Thread(() -> {
            System.out.println("Background work on: " + Thread.currentThread().getName());
        }, "my-thread");

        worker.start(); // starts running concurrently
        System.out.println("Main continues immediately");

        worker.join();  // wait until the worker finishes
        System.out.println("Worker finished");
    }
}
