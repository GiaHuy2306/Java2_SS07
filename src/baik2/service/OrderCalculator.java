package baik2.service;

public class OrderCalculator {
    private DiscountStrategy discountStrategy;
    public OrderCalculator(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public double calculateTotal(double totalAmout) {
        return discountStrategy.applyDiscount(totalAmout);
    }
}
