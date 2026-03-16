package baix.main;

import baix.dao.db.FileOrderRepository;
import baix.dao.db.IOrderRepository;
import baix.factory.MobileFactory;
import baix.factory.POSFactory;
import baix.factory.SalesChannelFactory;
import baix.factory.WebsiteFactory;
import baix.model.Customer;
import baix.model.Order;
import baix.model.OrderItem;
import baix.model.Product;
import baix.notification.INotificationService;
import baix.service.OrderService;
import baix.service.discount.DiscountStrategy;
import baix.service.payment.IPaymentMethod;

import java.util.*;

public class MainApplication {
    static Scanner sc = new Scanner(System.in);

    static List<Product> products = new ArrayList<>();
    static List<Customer> customers = new ArrayList<>();
    static List<Order> orders = new ArrayList<>();

    static SalesChannelFactory factory;

    public static void main(String[] args) {

        chooseChannel();

        int choice;

        do {

            System.out.println("\n===== MENU =====");

            System.out.println("1. Them san pham");
            System.out.println("2. Them khach hang");
            System.out.println("3. Tao don hang");
            System.out.println("4. Xem don hang");
            System.out.println("5. Tong doanh thu");
            System.out.println("6. Chuyen kenh ban");
            System.out.println("7. Thoat");

            System.out.print("Chon: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1 -> addProduct();
                case 2 -> addCustomer();
                case 3 -> createOrder();
                case 4 -> showOrders();
                case 5 -> totalRevenue();
                case 6 -> chooseChannel();

            }

        } while (choice != 7);

    }

    static void chooseChannel() {

        System.out.println("Chon kenh ban");

        System.out.println("1 Website");
        System.out.println("2 Mobile App");
        System.out.println("3 Store POS");

        int c = sc.nextInt();

        switch (c) {

            case 1 -> {
                factory = new WebsiteFactory();
                System.out.println("Ban da chon kenh Website");
            }

            case 2 -> {
                factory = new MobileFactory();
                System.out.println("Ban da chon kenh Mobile");
            }

            case 3 -> {
                factory = new POSFactory();
                System.out.println("Ban da chon kenh POS");
            }
        }
    }

    static void addProduct() {

        System.out.print("Ma: ");
        String id = sc.nextLine();

        System.out.print("Ten: ");
        String name = sc.nextLine();

        System.out.print("Gia: ");
        double price = sc.nextDouble();
        sc.nextLine();

        System.out.print("Danh muc: ");
        String cate = sc.nextLine();

        products.add(new Product(id, name, price, cate));

        System.out.println("Da them san pham " + id);
    }

    static void addCustomer() {

        System.out.print("Ten: ");
        String name = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Phone: ");
        String phone = sc.nextLine();

        customers.add(new Customer(name, email, phone));

        System.out.println("Da them khach hang");
    }

    static void createOrder() {

        if (products.isEmpty() || customers.isEmpty()) {
            System.out.println("Chua co du lieu");
            return;
        }

        System.out.println("Chon khach hang");

        for (int i = 0; i < customers.size(); i++) {

            System.out.println(i + " " + customers.get(i).getName());
        }

        int c = sc.nextInt();

        Customer customer = customers.get(c);

        Order order = new Order("ORD" + (orders.size() + 1), customer);

        System.out.println("Chon san pham");

        for (int i = 0; i < products.size(); i++) {

            System.out.println(i + " " + products.get(i).getName());
        }

        int p = sc.nextInt();

        System.out.print("So luong: ");
        int qty = sc.nextInt();

        order.addItem(new OrderItem(products.get(p), qty));

        DiscountStrategy discount = factory.createDiscount();
        IPaymentMethod payment = factory.createPayment();
        INotificationService notification = factory.createNotification();

        IOrderRepository repo = new FileOrderRepository();

        OrderService service = new OrderService(repo, notification);

        service.placeOrder(order, discount, payment);

        orders.add(order);

    }

    static void showOrders() {

        for (Order o : orders) {

            System.out.println(
                    o.getId()
                            + " - "
                            + o.getCustomer().getName()
                            + " - "
                            + o.getTotal()
            );
        }
    }

    static void totalRevenue() {

        double sum = 0;

        for (Order o : orders) {

            sum += o.getTotal();
        }

        System.out.println("Tong doanh thu: " + sum);
    }
}