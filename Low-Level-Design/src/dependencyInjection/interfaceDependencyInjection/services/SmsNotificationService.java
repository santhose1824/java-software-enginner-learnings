package dependencyInjection.interfaceDependencyInjection.services;

import dependencyInjection.interfaceDependencyInjection.interfaces.NotificationService;

public class SmsNotificationService implements NotificationService {
    @Override
    public void send(String user, String message) {
        System.out.println("[SMS] To " + user + ": " + message);
    }
}
