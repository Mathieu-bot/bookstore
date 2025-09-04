package bookstore;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@AllArgsConstructor
@Getter
public class PriceHistory {
    final private double price;
    final private Instant date;
    final private String reason;

    public double getPrice(Instant t) {
        if (date.isBefore(t)) {
            return price;
        } else {
            return 0.0;
        }
    }
}
