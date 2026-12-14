package locksAndSynchronizationMechanism.reentrantLock;

import java.util.concurrent.locks.ReentrantLock;

public class TicketBooking {
    private int availableSeats = 1;
    private final ReentrantLock lock = new ReentrantLock();

    public void bookTicket(String user) {
        lock.lock();

        try {
            System.out.println(user+" acquired lock.");
            if(availableSeats>0){
                System.out.println(user+" successfully booked the ticket");
                availableSeats--;
            }else{
                System.out.println(user+" could not book the ticket. No seats available");
            }
        }finally {
            System.out.println(user+" is releasing lock.");
            lock.unlock();
        }
    }
}
