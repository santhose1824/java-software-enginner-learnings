package dependencyInjection.interfaceDependencyInjection;

import dependencyInjection.interfaceDependencyInjection.interfaces.*;

// Interface injection: the class implements injector interfaces,
// and the injector calls these methods to supply the dependencies.
public class OrderService implements InventoryServiceInjector,
                                     PaymentServiceInjector,
        NotificationServiceInjector {

    private InventoryService inventoryService;
    private PaymentService paymentService;
    private NotificationService notificationService;

    @Override
    public void injectInventoryService(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @Override
    public void injectPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @Override
    public void injectNotificationService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void orderFood(String user, String item, double amount) {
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
