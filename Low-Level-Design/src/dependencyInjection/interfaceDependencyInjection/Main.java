package dependencyInjection.interfaceDependencyInjection;

import dependencyInjection.interfaceDependencyInjection.injector.Injector;
import dependencyInjection.interfaceDependencyInjection.services.EmailNotificationService;
import dependencyInjection.interfaceDependencyInjection.services.MockInventoryService;
import dependencyInjection.interfaceDependencyInjection.services.RazorPayPaymentService;

public class Main {
    public static void main(String[] args) {
        OrderService orderService = new OrderService();

        Injector.inject(orderService,
                new MockInventoryService(),
                new RazorPayPaymentService(),
                new EmailNotificationService());

        orderService.orderFood("Santhose", "Biryani", 250.0);
    }
}
