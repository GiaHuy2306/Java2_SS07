package baix.dao.db;

import baix.model.Order;

import java.util.*;

public class FileOrderRepository implements IOrderRepository {

    private List<Order> orders = new ArrayList<>();

    @Override
    public void save(Order order) {
        orders.add(order);
        System.out.println("Da them du lieu vao file");
    }

    @Override
    public List<Order> findAll() {
        return orders;
    }
}
