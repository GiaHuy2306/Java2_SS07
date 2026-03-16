package baig1.model;

import baig1.service.CreditPayable;

public class CreditCardPayment implements CreditPayable {

    @Override
    public void pay(double amount) {
        System.out.println("Xu li thanh toan the tin dung: " +amount + " - " + "Thanh cong");
    }
}
