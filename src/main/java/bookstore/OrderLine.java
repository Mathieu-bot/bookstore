package bookstore;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class OrderLine {
    final private Book book;
    final private int quantity;
}
