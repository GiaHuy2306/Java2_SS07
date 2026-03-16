package baix.service;

import baix.dao.db.IOrderRepository;
import baix.model.Order;
import baix.notification.INotificationService;
import baix.service.discount.DiscountStrategy;
import baix.service.payment.IPaymentMethod;

public class OrderService {

    private IOrderRepository repository;
    private INotificationService notification;

    public OrderService(IOrderRepository repository,
                        INotificationService notification) {

        this.repository = repository;
        this.notification = notification;
    }

    public void placeOrder(Order order,
                           DiscountStrategy discount,
                           IPaymentMethod payment) {

        double total = order.getTotal();

        double discountValue = discount.applyDiscount(total);

        double finalAmount = total - discountValue;

        payment.pay(finalAmount);

        repository.save(order);

        notification.send("Đơn hàng thành công: " + order.getId());

        InvoiceGenerator invoice = new InvoiceGenerator();

        invoice.generate(order, discountValue);
    }
}
