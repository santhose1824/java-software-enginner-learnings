package locksAndSynchronizationMechanism.reentrantLock;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class TicketBookingTryLock {
    private int availableSeats = 1;
    private final ReentrantLock lock = new ReentrantLock();

    public void bookTicket(String user){
        System.out.println(user+" is trying to book ticket.....");

        boolean lockedAcquired = false;

        try{
            lockedAcquired = lock.tryLock(2, TimeUnit.MILLISECONDS);

            if(lockedAcquired){
                System.out.println(user+" acquired lock");
                if(availableSeats > 0){
                    System.out.println(user+" successfully booked the ticket");
                    availableSeats--;
                }else{
                    System.out.println(user+" could not book the ticket. No seats left.");
                }
            }
        }catch(InterruptedException e){
            e.printStackTrace();
        }finally {
            if(lockedAcquired){
                System.out.println(user+" releasing the lock.");
                lock.unlock();
            }
        }
    }
}
