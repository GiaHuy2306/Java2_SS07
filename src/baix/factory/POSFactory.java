package baix.factory;

import baix.notification.INotificationService;
import baix.notification.SMSNotification;
import baix.service.discount.DiscountStrategy;
import baix.service.discount.FixedDiscount;
import baix.service.payment.CODPayment;
import baix.service.payment.IPaymentMethod;

public class POSFactory implements SalesChannelFactory {

    @Override
    public DiscountStrategy createDiscount() {
        return new FixedDiscount(50000);
    }

    @Override
    public IPaymentMethod createPayment() {
        return new CODPayment();
    }

    @Override
    public INotificationService createNotification() {
        return new SMSNotification();
    }
}
