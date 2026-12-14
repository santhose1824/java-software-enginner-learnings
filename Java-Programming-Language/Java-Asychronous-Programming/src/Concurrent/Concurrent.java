package Concurrent;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;

public class Concurrent {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        var service = Executors.newFixedThreadPool(2);

        var futureTask1 =  service.submit(Concurrent::invokeTask1);
        var futureTask2 =  service.submit(Concurrent::invokeTask2);

        var task1 = futureTask1.get();
        var task2 = futureTask2.get();
        service.shutdown();
    }

    public static String invokeTask1() throws InterruptedException, ExecutionException {
        Thread.sleep(1000);
        return "Santhose";
    }

    public static String invokeTask2() throws InterruptedException, ExecutionException {
        Thread.sleep(4000);
        return "Hayagreevan";
    }
}
