package interfaces;

// ISP: A small interface with only the notification operation.
public interface NotificationSender {
    void send(String recipient, String message);
}
