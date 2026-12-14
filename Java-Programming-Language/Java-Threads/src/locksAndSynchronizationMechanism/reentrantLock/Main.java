package locksAndSynchronizationMechanism.reentrantLock;

import java.util.concurrent.FutureTask;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        TicketBooking bookingSystem = new TicketBooking();
        Thread user1 =
                new Thread(() -> bookingSystem.bookTicket("User 1"));
        Thread user2 =
                new Thread(() -> bookingSystem.bookTicket("User 2"));

        user1.start();
        user2.start();

        user1.join();
        user2.join();


    }
}
