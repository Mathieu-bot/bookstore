package bookstore;

import lombok.AllArgsConstructor;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
public class Customer {
    final private String id;
    final private String firstName;
    final private String lastName;
    final private String email;
    final private String phone;
    final private List<Order> orders;

    public List<Order> getOrdersBetween(Instant start, Instant end) {
        return orders.stream()
                .filter(order -> order.getCreationDate().isAfter(start) && order.getCreationDate().isBefore(end))
                .collect(Collectors.toList());
    }
}
