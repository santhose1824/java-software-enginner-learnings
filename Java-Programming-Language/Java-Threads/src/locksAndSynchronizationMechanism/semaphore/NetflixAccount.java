package locksAndSynchronizationMechanism.semaphore;

import java.util.concurrent.Semaphore;

public class NetflixAccount {
    private final Semaphore deviceSlots;

    public NetflixAccount(int maxDevices) {
        this.deviceSlots = new Semaphore(maxDevices);
    }

    public boolean login(String username, String password) throws InterruptedException {
        System.out.println(username+" trying to login......");

        if(deviceSlots.tryAcquire()){
            System.out.println(username+" successfully logged in...");
            return true;
        }else{
            System.out.println(username+" denied login - too many devices.....");
            return false;
        }
    }

    public void logout(String username){
        System.out.println(username+" successfully logged out.....");
        deviceSlots.release();
    }
}
