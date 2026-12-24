package interfaces;
import model.Book;
import java.util.List;
import java.util.Optional;

// DIP: The BookRepository interface is used by the BookService to access book data.
public interface BookRepository {
    void save(Book book);
    Optional<Book> findById(String id);
    List<Book> findAll();
    void deleteById(String id);
}
