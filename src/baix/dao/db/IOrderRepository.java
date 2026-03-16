package baix.dao.db;

import baix.model.Order;

import java.util.List;

public interface IOrderRepository {

    void save(Order order);

    List<Order> findAll();
}
