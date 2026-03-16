package baix.factory;

import baix.notification.INotificationService;
import baix.notification.SMSNotification;
import baix.service.discount.DiscountStrategy;
import baix.service.discount.PercentageDiscount;
import baix.service.payment.IPaymentMethod;
import baix.service.payment.MomoPayment;

public class MobileFactory implements SalesChannelFactory {

    @Override
    public DiscountStrategy createDiscount() {
        return new PercentageDiscount(15);
    }

    @Override
    public IPaymentMethod createPayment() {
        return new MomoPayment();
    }

    @Override
    public INotificationService createNotification() {
        return new SMSNotification();
    }
}
