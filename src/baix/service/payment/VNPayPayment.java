package baix.service.payment;

public class VNPayPayment implements IPaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán VNPay: " + amount);
    }
}
