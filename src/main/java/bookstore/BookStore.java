package bookstore;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@AllArgsConstructor
@Getter
public class BookStore {
    final private String name;
    final private List<Book> catalogue;
    final private List<Copy> stock;

    public void addNewBook(Book book) {
        catalogue.add(book);
    }

    public boolean checkAvailability(Book book, int quantity) {
        for (Copy copy : stock) {
            if (copy.getBook() == book && copy.isAvailable() && copy.getNumber() >=  quantity) {
                return true;
            }
        }
        return false;
    }

    public Book searchBookByTitle(String title) {
        for (Book book : catalogue) {
            if (book.getTitle().equals(title)) {
                return book;
            }
        }
        return null;
    }

    public Book searchBookByAuthor(String author) {
        for (Book book : catalogue) {
            if (book.getAuthor().equals(author)) {
                return book;
            }
        }
        return null;
    }


}
