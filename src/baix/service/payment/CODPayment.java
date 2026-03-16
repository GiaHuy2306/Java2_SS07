package baix.service.payment;

public class CODPayment implements IPaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán khi nhận hàng: " + amount);
    }
}
