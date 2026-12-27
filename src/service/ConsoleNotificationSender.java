package service;
import interfaces.NotificationSender;

// ISP: this class only sends notifications; it does not manage books or loans.
public class ConsoleNotificationSender implements NotificationSender {
    public void send(String recipient, String message) {
        System.out.println("  [NOTIFICATION to " + recipient + "] " + message);
    }
}
