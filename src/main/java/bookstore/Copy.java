package bookstore;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Copy {
    final private int number;
    final private Book book;
    final boolean available;

    public boolean isAvailable() {
        return number > 0 && available;
    }
}
