package baig2.main;

import baig2.model.Order;
import baig2.service.*;

public class MainApplication {
    public static void main(String[] args) {
        // Dung voi file + email
        OrderRepository fileRepo = new FileOrderRepository();
        NotificationService emailService = new EmailService();
        OrderService orderService1 = new OrderService(fileRepo, emailService);

        Order order1 = new Order("ORD001");
        orderService1.createOrder(order1);

        // Dung voi db + sms

        OrderRepository databaseRepo = new DatabaseOrderRepository();
        SMSNotification smsService = new SMSNotification();
        OrderService orderService2 = new OrderService(databaseRepo, smsService);

        Order order2 = new Order("ORD002");
        orderService2.createOrder(order2);
    }
}
