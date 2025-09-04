package bookstore;

import lombok.AllArgsConstructor;

public class OnlineOrder extends Order {
    final private PaymentMethod paymentMethod;
    final private String deliveryAddress;

    OnlineOrder(String id, PaymentMethod paymentMethod, String deliveryAddress) {
        super(id, null, null);
        this.paymentMethod = paymentMethod;
        this.deliveryAddress = deliveryAddress;
    }

}
