package baik2.service;

public class NoDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double totalAmout) {
        return totalAmout;
    }
}
