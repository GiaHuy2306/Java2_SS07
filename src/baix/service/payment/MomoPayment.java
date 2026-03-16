package baix.service.payment;

public class MomoPayment implements IPaymentMethod {

    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán MoMo: " + amount);
    }
}
