package deadLockAndPreventionTechniques.deadlock;

class BankAccount {
    private String username;
    private int balance;

    public BankAccount(String username, int balance) {
        this.username = username;
        this.balance = balance;
    }

    public String getUsername() {
        return username;
    }

    public synchronized void deposit(int amount) {
        balance += amount;
    }

    public synchronized void withdraw(int amount) {
        balance -= amount;
    }

    public int getBalance() {
        return balance;
    }

}


class  TransferBank implements Runnable {
    private final BankAccount bankAccountFrom;
    private final BankAccount bankAccountTo;
    private final int amount;

    public TransferBank(BankAccount bankAccountFrom, BankAccount bankAccountTo, int amount) {
        this.bankAccountFrom = bankAccountFrom;
        this.bankAccountTo = bankAccountTo;
        this.amount = amount;
    }

    @Override
    public void run() {
        synchronized (bankAccountFrom) {
            System.out.println(Thread.currentThread().getName() + " locked " + bankAccountFrom.getUsername());
            try {
                Thread.sleep(100);   // gives the other thread time to grab its first lock
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            synchronized (bankAccountTo) {   // nested: still holding From
                System.out.println(Thread.currentThread().getName() + " locked " + bankAccountTo.getUsername());
                bankAccountFrom.withdraw(amount);
                bankAccountTo.deposit(amount);
                System.out.println("Transferred " + amount + " from " + bankAccountFrom.getUsername()
                        + " to " + bankAccountTo.getUsername());
            }
        }
    }
}

public class DeadLockExample {
    public static void main(String[] args) throws InterruptedException {
        BankAccount bankAccountFrom = new BankAccount("Account-A", 1000);
        BankAccount bankAccountTo = new BankAccount("Account-B", 1000);

        Thread t1 = new Thread(new TransferBank(bankAccountFrom, bankAccountTo, 500),"T1");
        Thread t2 = new Thread(new TransferBank(bankAccountTo, bankAccountFrom, 100),"T2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Finished...");

    }
}
