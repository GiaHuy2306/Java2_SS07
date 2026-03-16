package baix.notification;

public class SMSNotification implements INotificationService {

    @Override
    public void send(String message) {
        System.out.println("Gửi SMS: " + message);
    }
}
