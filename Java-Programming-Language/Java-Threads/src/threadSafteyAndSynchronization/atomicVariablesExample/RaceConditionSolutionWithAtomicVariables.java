package threadSafteyAndSynchronization.atomicVariablesExample;


import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

class CouponCounter {
    private AtomicInteger couponCounter = new AtomicInteger(0);

    public void increment() {
        int prev, next;
        do{
            prev = couponCounter.get();
            next = prev + 1;
        }while (!couponCounter.compareAndSet(prev, next));
    }

    public int getCount() {
        return  couponCounter.get();
    }
}

public class RaceConditionSolutionWithAtomicVariables {
    public static void main(String[] args)  throws InterruptedException, ExecutionException {
        CouponCounter couponCounter = new CouponCounter();

        Runnable task = () -> {
            for(int i = 0; i < 1000; i++) {
                couponCounter.increment();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();
        /*
            Here we expect final count will be 200 because thread1 has 1000 to do and thread 2 has 1000.
            But it is not gives like that

            Initially it gives 2000 and 1784 and so on like this

            The increment method do 3 things read, increment and write, so when the thread 1 access it and read if it 5
            Exact same time the thread 2 is access and read it 5 when both try to update as 6 due to race conditions it left of 7
            so like this it works that's why the value always differ.
        */
        System.out.println("Final Count: " + couponCounter.getCount());
    }
}
