package baix.notification;

public class EmailNotification implements INotificationService {

    @Override
    public void send(String message) {
        System.out.println("Gửi Email: " + message);
    }
}
