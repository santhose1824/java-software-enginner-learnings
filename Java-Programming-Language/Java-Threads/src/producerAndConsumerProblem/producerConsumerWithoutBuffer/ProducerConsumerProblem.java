package producerAndConsumerProblem.producerConsumerWithoutBuffer;

class CoffeeMachine {
    private boolean isCoffeeReady = false;

    public synchronized  void makeCoffee() throws InterruptedException {
        /*
            while because of spurious wakeup
            Java threads can sometimes wake up from wait()
            without being notified - this is called spurious wakeup
        */
        while (isCoffeeReady) {
            wait();
        }

        System.out.println("Coffee is begin prepared....");
        Thread.sleep(1000);
        isCoffeeReady = true;
        System.out.println("Coffee is ready....");
        notify();
    }


    public synchronized void drinkCoffee() throws InterruptedException {
        while (!isCoffeeReady) {
            wait();
        }

        System.out.println("Coffee is being consumed.....");
        Thread.sleep(1000);
        isCoffeeReady = false;
        System.out.println("Ready for next coffee");
        notify();
    }

}

public class ProducerConsumerProblem {
    public static void main(String[] args) {
        CoffeeMachine coffeeMachine = new CoffeeMachine();
        Thread producer = new Thread(() -> {
            while(true) {
                try {
                    coffeeMachine.makeCoffee();
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
            }
        });


        Thread consumer = new Thread(() -> {
            try {
                while(true) {
                    coffeeMachine.drinkCoffee();
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        producer.start();
        consumer.start();
    }
}
