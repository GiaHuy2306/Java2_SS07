package baig2.service;

import baig2.model.Order;

import java.util.ArrayList;
import java.util.List;

public class FileOrderRepository implements OrderRepository {
    @Override
    public void save(Order order) {
        System.out.println("Da luu don hang vao file: " + order.getOrderId());
    }

    @Override
    public List<Order> findAll() {
        return new ArrayList<>();
    }
}
