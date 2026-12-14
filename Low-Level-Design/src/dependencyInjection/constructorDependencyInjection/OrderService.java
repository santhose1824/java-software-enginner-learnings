package dependencyInjection.constructorDependencyInjection;

import dependencyInjection.constructorDependencyInjection.interfaces.InventoryService;
import dependencyInjection.constructorDependencyInjection.interfaces.NotificationService;
import dependencyInjection.constructorDependencyInjection.interfaces.PaymentService;

public class OrderService {

    // Depends only on interfaces, never on concrete classes
    private final InventoryService inventoryService;
    private final PaymentService paymentService;
    private final NotificationService notificationService;

    // Constructor injection: dependencies are GIVEN to the class from outside
    public OrderService(InventoryService inventoryService,
                        PaymentService paymentService,
                        NotificationService notificationService) {
        this.inventoryService = inventoryService;
        this.paymentService = paymentService;
        this.notificationService = notificationService;
    }

    public void orderFood(String user, String item, double amount) {
        if (!inventoryService.isAvailable(item)) {
            System.out.println(item + " is out of stock");
            return;
        }

        if (paymentService.pay(user, amount)) {
            inventoryService.reduceStock(item);
            notificationService.send(user, "Your order for " + item + " is confirmed");
        }
    }
}
