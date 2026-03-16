package baig1.service;

public interface CODPayable extends PaymentMethod {
    @Override
    public void pay(double amount);
}
