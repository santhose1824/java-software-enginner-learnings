package dependencyInjection.interfaceDependencyInjection.injector;

import dependencyInjection.interfaceDependencyInjection.interfaces.*;

// A small injector that knows how to wire any class implementing the injector interfaces
public class Injector {

    public static void inject(Object client,
                              InventoryService inventory,
                              PaymentService payment,
                              NotificationService notification) {
        if (client instanceof InventoryServiceInjector) {
            ((InventoryServiceInjector) client).injectInventoryService(inventory);
        }
        if (client instanceof PaymentServiceInjector) {
            ((PaymentServiceInjector) client).injectPaymentService(payment);
        }
        if (client instanceof NotificationServiceInjector) {
            ((NotificationServiceInjector) client).injectNotificationService(notification);
        }
    }
}
