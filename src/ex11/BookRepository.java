package ex11;

import java.util.List;
import java.util.Optional;

class BookRepository {
    private final List<Book> books = List.of(
            new Book(1, "자바 입문", "김자바"),
            new Book(2, "스프링 입문", "김스프")
    );

    Optional<Book> findById(long id) {
        for (Book b : books) {
            if (b.id() == id) return Optional.of(b);
        }
        return Optional.empty();
    }
}
