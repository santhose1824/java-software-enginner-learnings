package locksAndSynchronizationMechanism.reentrantLock;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class ExpiringReentrantLock {
    private final ReentrantLock lock = new ReentrantLock();
    private final ScheduledExecutorService executorService = Executors.newSingleThreadScheduledExecutor();
    private volatile  boolean isLocked = false;

    public boolean tryLockWithExpiry(long timeoutMills){
        boolean acquired = lock.tryLock();
        if(acquired){
            isLocked = true;

            // Schedule unlock after timeout

            executorService.schedule(()->{
                if(lock.isHeldByCurrentThread() || isLocked){
                    System.out.println("Auto-releasing lock after timeout");
                    unlockSafely();
                }
            }, timeoutMills, TimeUnit.MILLISECONDS);
        }

        return acquired;
    }


    public void unlockSafely(){
        if(lock.isHeldByCurrentThread() || isLocked){
            isLocked = false;
            if(lock.isHeldByCurrentThread()){
                lock.unlock();
                System.out.println("Lock is released");
            }
        }
    }

}
