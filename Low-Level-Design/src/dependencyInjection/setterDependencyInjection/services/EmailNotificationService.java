package dependencyInjection.setterDependencyInjection.services;

import dependencyInjection.setterDependencyInjection.interfaces.NotificationService;

public class EmailNotificationService implements NotificationService {
    @Override
    public void send(String user, String message) {
        System.out.println("[Email] To " + user + ": " + message);
    }
}
