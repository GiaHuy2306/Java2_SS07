package baik1.main;

import baik1.model.Customer;
import baik1.model.Order;
import baik1.model.Product;
import baik1.service.EmailService;
import baik1.service.OrderCalculator;
import baik1.service.OrderRepository;

import java.util.HashMap;
import java.util.Map;

public class MainApplication {
    public static void main(String[] args) {
        Product product1 = new Product("SP01", "Laptop", 15000000);
        Product product2 = new Product("SP02", "Chuột", 300000);
        System.out.println("Đã thêm sản phẩm SP01, SP02");

        Customer customer = new Customer("KH01", "a@gmail.com", "Hà Nội");
        System.out.println("Đã thêm khách hàng");

        Map<Product, Integer> items = new HashMap<>();
        items.put(product1, 1);
        items.put(product2, 2);

        Order order = new Order("ORD001", customer, items);
        System.out.println("Đơn hàng ORD001 được tạo");
        System.out.println("Tạo đơn hàng: SP01 (1 cái), SP02 (2 cái)");

        OrderCalculator orderCalculator = new OrderCalculator();
        double total = orderCalculator.calculateOrder(order);
        System.out.println("Tổng tiền: " +total);

        OrderRepository  orderRepository = new OrderRepository();
        orderRepository.save(order);

        EmailService emailService = new EmailService();
        emailService.sendEmailConfirm(order);
    }
}
