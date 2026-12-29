package ex11;

import java.util.Optional;

public class NullException {
    public static void main(String[] args) {
        BookRepository repo = new BookRepository();
        Optional<Book> found = repo.findById(1);

        System.out.println(found.isPresent());

        try {
            Book b= repo.findById(88).orElseThrow(()->new BookNotFoundException(88));
            System.out.println(b);
        } catch (BookNotFoundException e) {
            System.out.println("에러: "+e.getMessage());
        }
    }
}
