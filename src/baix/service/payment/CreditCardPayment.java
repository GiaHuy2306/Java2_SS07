package baix.service.payment;

public class CreditCardPayment implements IPaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán thẻ tín dụng: " + amount);
    }
}
