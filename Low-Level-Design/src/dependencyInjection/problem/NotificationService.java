package dependencyInjection.problem;

public class NotificationService {
    public void send(String user, String message) {
        System.out.println("[Notification] To " + user + ": " + message);
    }
}
