package Asynchronous;

import java.util.concurrent.CompletableFuture;

public class Asynchronous {
    public static void main(String[] args) {
        var task1 = CompletableFuture.supplyAsync(Asynchronous::invokeTask1);
        var task2 = CompletableFuture.supplyAsync(Asynchronous::invokeTask2);

        CompletableFuture.allOf(task1, task2)
                .thenAccept(v-> System.out.println(task1.join() + " " + task2.join()));
    }


    public static String invokeTask1(){
        return "Hello World! from task 1";
    }

    public static String invokeTask2(){
        return "Hello World! from task 2";
    }
}
