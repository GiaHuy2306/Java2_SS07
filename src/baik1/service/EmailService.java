package baik1.service;

import baik1.model.Order;

public class EmailService {
    public void sendEmailConfirm(Order order) {
        System.out.println("Đã gửi email đến "
                + order.getCustomer().getEmail()
                +": " + "Đơn hàng "
                + order.getOrderId()
                + " đã được tạo");
    }
}
