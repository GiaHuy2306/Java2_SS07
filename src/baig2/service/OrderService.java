package baig2.service;

import baig2.model.Order;

public class OrderService {
    private OrderRepository orderRepository;
    private NotificationService notificationService;

    public OrderService(OrderRepository orderRepository, NotificationService notificationService) {
        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
    }

    public void createOrder (Order order) {
        orderRepository.save(order);
        orderRepository.findAll();
        notificationService.send("Don hang " + order.getOrderId() + " da duoc tao", "email@gmail.com");
    }
}
