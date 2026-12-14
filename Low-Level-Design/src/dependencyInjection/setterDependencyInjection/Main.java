package dependencyInjection.setterDependencyInjection;

import dependencyInjection.setterDependencyInjection.services.EmailNotificationService;
import dependencyInjection.setterDependencyInjection.services.MockInventoryService;
import dependencyInjection.setterDependencyInjection.services.RazorPayPaymentService;
import dependencyInjection.setterDependencyInjection.services.SmsNotificationService;

public class Main {
    public static void main(String[] args) {
        OrderService orderService = new OrderService();   // created with no dependencies

        orderService.setInventoryService(new MockInventoryService());
        orderService.setPaymentService(new RazorPayPaymentService());
        orderService.setNotificationService(new EmailNotificationService());

        orderService.orderFood("Santhose", "Biryani", 250.0);

        System.out.println("---- swap notification at runtime using the setter ----");

        orderService.setNotificationService(new SmsNotificationService());
        orderService.orderFood("Santhose", "Dosa", 80.0);
    }
}
