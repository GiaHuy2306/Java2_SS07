package baix.factory;

import baix.notification.INotificationService;
import baix.service.discount.DiscountStrategy;
import baix.service.payment.IPaymentMethod;

public interface SalesChannelFactory {

    DiscountStrategy createDiscount();

    IPaymentMethod createPayment();

    INotificationService createNotification();
}
