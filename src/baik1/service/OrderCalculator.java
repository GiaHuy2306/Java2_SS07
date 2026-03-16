package baik1.service;

import baik1.model.Order;

public class OrderCalculator {
    public double calculateOrder(Order order){
        double sum = 0;
        for (var entry : order.getProducts().entrySet()){
            sum += entry.getKey().getPrice() * entry.getValue();
        }
        order.setTotalPrice(sum);
        return sum;
    }
}
