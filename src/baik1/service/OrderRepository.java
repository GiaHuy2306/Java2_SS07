package baik1.service;

import baik1.model.Order;

import java.util.HashMap;
import java.util.Map;

public class OrderRepository {
    Map<String, Order> orderMap = new HashMap<>();
    public void save(Order order){
        orderMap.put(order.getOrderId(), order);
        System.out.println("Đã lưu đơn hàng: " + order.getOrderId());
    }

    public Order findByOrderId(String orderId){
        return orderMap.get(orderId);
    }
}
