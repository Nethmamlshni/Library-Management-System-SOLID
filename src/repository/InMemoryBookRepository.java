package repository;
import interfaces.BookRepository;
import model.Book;
import java.util.*;

// Repository: handles book data storage only (SRP).
public class InMemoryBookRepository implements BookRepository {
    private final Map<String, Book> books = new LinkedHashMap<>();
    public void save(Book book) { books.put(book.getId(), book); }
    public Optional<Book> findById(String id) { return Optional.ofNullable(books.get(id)); }
    public List<Book> findAll() { return new ArrayList<>(books.values()); }
    public void deleteById(String id) { books.remove(id); }
}
