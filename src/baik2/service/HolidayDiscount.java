package baik2.service;

public class HolidayDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double totalAmout) {
        return totalAmout - totalAmout * 15 / 100;
    }
}
