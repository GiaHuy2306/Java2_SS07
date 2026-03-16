package baix.factory;

import baix.notification.EmailNotification;
import baix.notification.INotificationService;
import baix.service.discount.DiscountStrategy;
import baix.service.discount.PercentageDiscount;
import baix.service.payment.CreditCardPayment;
import baix.service.payment.IPaymentMethod;

public class WebsiteFactory implements SalesChannelFactory {

    @Override
    public DiscountStrategy createDiscount() {
        return new PercentageDiscount(10);
    }

    @Override
    public IPaymentMethod createPayment() {
        return new CreditCardPayment();
    }

    @Override
    public INotificationService createNotification() {
        return new EmailNotification();
    }
}
