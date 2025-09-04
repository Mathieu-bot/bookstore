package bookstore;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;
import java.util.List;

@AllArgsConstructor
@Getter
public class Order {
    final private String id;
    final private List<OrderLine> lines;
    final private Instant creationDate;

    public double getTotalPrice(Instant t) {
        return lines.stream()
                .reduce(0.0, (acc, curr) -> acc + (curr.getBook().getPrideAt(t) * curr.getQuantity()), Double::sum);
    }
}
