package baix.dao.db;

import baix.model.Order;

import java.util.ArrayList;
import java.util.List;

public class DatabaseOrderRepository implements IOrderRepository {

    private List<Order> orders = new ArrayList<>();

    @Override
    public void save(Order order) {
        System.out.println("Da them du lieu vao database");
    }

    @Override
    public List<Order> findAll() {
        return orders;
    }
}
