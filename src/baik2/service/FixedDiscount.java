package baik2.service;

public class FixedDiscount implements DiscountStrategy {
    private double discountAmout;
    public FixedDiscount(double discountAmout) {
        this.discountAmout = discountAmout;
    }
    @Override
    public double applyDiscount(double totalAmout) {
        return totalAmout - discountAmout;
    }
}
