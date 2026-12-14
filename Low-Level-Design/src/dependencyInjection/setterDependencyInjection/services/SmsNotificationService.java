package dependencyInjection.setterDependencyInjection.services;

import dependencyInjection.setterDependencyInjection.interfaces.NotificationService;

public class SmsNotificationService implements NotificationService {
    @Override
    public void send(String user, String message) {
        System.out.println("[SMS] To " + user + ": " + message);
    }
}
