package deadLockAndPreventionTechniques.preventionTechiniques;

import java.util.Arrays;

class LockOrderSimple {
    static class Resource{
        int id;
        int value;
        public Resource(int id, int value){
            this.id = id;
            this.value = value;
        }
    }


    public static void main(String[] args) throws InterruptedException {
        Resource r1 = new Resource(1,500);
        Resource r2 = new Resource(2,300);

        Runnable task1 = () -> transfer(r1,r2,50);
        Runnable task2 = () -> transfer(r2,r1,30);

        Thread t1 = new Thread(task1);
        Thread t2 = new Thread(task2);


        t1.start();
        t2.start();
    }


    public static void transfer(Resource r1, Resource r2, int amount){
        Resource[] locks = new Resource[]{r1,r2};
        Arrays.sort(locks,(x,y)->Integer.compare(x.id ,y.id));

        synchronized (locks[0]){
            System.out.println(Thread.currentThread().getName()+" locked "+locks[0].id);
            try {
                Thread.sleep(60);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            synchronized (locks[1]){
                System.out.println(Thread.currentThread().getName()+" locked "+locks[1].id);
                System.out.println("Transfered "+amount+" from "+r1.id+" to "+r2.id);
            }
        }

    }
}
