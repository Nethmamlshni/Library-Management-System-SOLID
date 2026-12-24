package service;
import interfaces.NotificationSender;
import java.util.ArrayList;
import java.util.List;

// SRP: stores and displays notification history; actual sending is delegated.
public class NotificationService {
    private final NotificationSender sender;
    private final List<String> history = new ArrayList<>();
    public NotificationService(NotificationSender sender) { this.sender = sender; }
    public void sendNotification(String recipient, String message) {
        history.add("To: " + recipient + " | " + message);
        sender.send(recipient, message);
    }
    public void displayNotification() {
        System.out.println("\n--- NOTIFICATION HISTORY ---");
        if (history.isEmpty()) { System.out.println("No notifications yet."); return; }
        for (String item : history) System.out.println(item);
    }
}

