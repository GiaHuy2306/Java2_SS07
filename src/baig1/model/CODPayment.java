package baig1.model;

import baig1.service.CODPayable;

public class CODPayment implements CODPayable {
    @Override
    public void pay(double amount) {
        System.out.println("Xu li thanh toan COD: " +amount + " - " + "Thanh cong");
    }
}
