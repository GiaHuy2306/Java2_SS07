package baig1.main;

import baig1.model.CODPayment;
import baig1.model.CreditCardPayment;
import baig1.model.MomoPayment;
import baig1.service.PaymentProcessor;

public class MainApplication {
    public static void main(String[] args) {
        PaymentProcessor COD = new PaymentProcessor(new CODPayment());
        COD.processor(500000);

        PaymentProcessor credit =  new PaymentProcessor(new CreditCardPayment());
        credit.processor(1000000);

        PaymentProcessor momo = new PaymentProcessor(new MomoPayment());
        momo.processor(750000);

        // Kiểm tra LSP: thay thế CreditCardPayment bằng MomoPayment
        PaymentProcessor testLSP = new PaymentProcessor(new MomoPayment());
        testLSP.processor(1000000);

    }
}
