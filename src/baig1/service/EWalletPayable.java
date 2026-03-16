package baig1.service;

public interface EWalletPayable extends PaymentMethod {
    @Override
    public void pay(double amount);
}
