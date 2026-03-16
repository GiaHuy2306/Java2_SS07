package baix.service.discount;

public class HolidayDiscount implements DiscountStrategy {

    @Override
    public double applyDiscount(double amount) {
        return amount * 0.2;
    }
}
