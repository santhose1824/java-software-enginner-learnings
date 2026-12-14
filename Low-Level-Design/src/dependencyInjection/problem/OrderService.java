package dependencyInjection.problem;

public class OrderService {

    // PROBLEM: OrderService creates its own dependencies with "new".
    // It is tightly coupled to these concrete classes.
    private final InventoryService inventoryService = new InventoryService();
    private final RazorPayPaymentService paymentService = new RazorPayPaymentService();
    private final NotificationService notificationService = new NotificationService();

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
