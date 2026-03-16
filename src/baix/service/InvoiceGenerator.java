package baix.service;

import baix.model.Order;
import baix.model.OrderItem;

public class InvoiceGenerator {

    public void generate(Order order, double discount) {

        System.out.println("=== HÓA ĐƠN ===");

        for (OrderItem item : order.getItems()) {

            System.out.println(
                    item.getProduct().getName()
                            + " - SL: " + item.getQuantity()
                            + " - Thành tiền: " + item.getTotalPrice()
            );
        }

        double total = order.getTotal();

        System.out.println("Tổng: " + total);
        System.out.println("Giảm: " + discount);
        System.out.println("Thanh toán: " + (total - discount));
    }
}
