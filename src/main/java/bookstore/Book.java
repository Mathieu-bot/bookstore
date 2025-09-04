package bookstore;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@AllArgsConstructor
@Getter
public class Book {
    final private String id;
    final private String title;
    final private String author;
    final private String isbn;
    final PriceHistory priceHistory;

    public double getPrideAt(Instant t) {
        return priceHistory.getPrice(t);
    }
}
