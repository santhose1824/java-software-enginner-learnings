package dependencyInjection.constructorDependencyInjection;

import dependencyInjection.constructorDependencyInjection.services.EmailNotificationService;
import dependencyInjection.constructorDependencyInjection.services.MockInventoryService;
import dependencyInjection.constructorDependencyInjection.services.RazorPayPaymentService;
import dependencyInjection.constructorDependencyInjection.services.SmsNotificationService;

public class Main {
    public static void main(String[] args) {
        // Main acts as the "injector" (composition root): it decides which implementations to use
        OrderService emailOrderService = new OrderService(
                new MockInventoryService(),
                new RazorPayPaymentService(),
                new EmailNotificationService());
        emailOrderService.orderFood("Santhose", "Biryani", 250.0);

        System.out.println("---- same OrderService, different Notification, no code change ----");

        OrderService smsOrderService = new OrderService(
                new MockInventoryService(),
                new RazorPayPaymentService(),
                new SmsNotificationService());
        smsOrderService.orderFood("Santhose", "Dosa", 80.0);
    }
}
