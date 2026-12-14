package dependencyInjection.setterDependencyInjection;

import dependencyInjection.setterDependencyInjection.interfaces.InventoryService;
import dependencyInjection.setterDependencyInjection.interfaces.NotificationService;
import dependencyInjection.setterDependencyInjection.interfaces.PaymentService;

public class OrderService {

    // Not final: they are set AFTER the object is created
    private InventoryService inventoryService;
    private PaymentService paymentService;
    private NotificationService notificationService;

    // Setter injection: dependencies are given through setter methods
    public void setInventoryService(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void setNotificationService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void orderFood(String user, String item, double amount) {
        // Setters may never have been called, so we must guard against that
        if (inventoryService == null || paymentService == null || notificationService == null) {
            throw new IllegalStateException("OrderService is not fully configured");
        }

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
