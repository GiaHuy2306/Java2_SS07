package baig2.service;

public class SMSNotification implements NotificationService {

    @Override
    public void send(String message, String recipient) {
        System.out.println("Gui SMS: " + message);
    }
}
