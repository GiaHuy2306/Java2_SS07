package baik2.service;

public class PercentageDiscount implements DiscountStrategy{
    private double percent;

    public PercentageDiscount(double percent){
        this.percent = percent;
    }

    @Override
    public double applyDiscount(double totalAmout) {
        return totalAmout - totalAmout * percent / 100;
    }
}
