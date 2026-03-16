package baig2.service;

import baig2.model.Order;

import java.util.List;

public interface OrderRepository {
    public void save(Order order);
    public List<Order> findAll();
}
