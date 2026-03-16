package baik2.main;

import baik2.service.*;

public class MainApplication {
    public static void main(String[] args) {
        double totalPrice = 1000000;

        OrderCalculator order1 = new OrderCalculator(new PercentageDiscount(10));
        System.out.println("So tien sau giam: " + order1.calculateTotal(totalPrice));

        OrderCalculator order2 = new OrderCalculator(new FixedDiscount(50000));
        System.out.println("So tien sau giam: " + order2.calculateTotal(totalPrice));

        OrderCalculator order3 = new OrderCalculator(new NoDiscount());
        System.out.println("So tien sau giam: " + order3.calculateTotal(totalPrice));

        OrderCalculator order4 = new OrderCalculator(new HolidayDiscount());
        System.out.println("So tien sau giam: " + order4.calculateTotal(totalPrice));
    }
}
