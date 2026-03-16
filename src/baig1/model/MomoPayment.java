package baig1.model;

import baig1.service.EWalletPayable;

public class MomoPayment implements EWalletPayable {
    @Override
    public void pay(double amount) {
        System.out.println("Xu li thanh toan Momo: " +amount + " - " + "Thanh cong");
    }
}
