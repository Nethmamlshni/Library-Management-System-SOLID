package service;
import interfaces.BookRepository;
import model.Book;
import java.util.List;

// SRP: business rules for books are kept in this service.
public class BookService {
    private final BookRepository repository;
    public BookService(BookRepository repository) { this.repository = repository; }

    public void addBook(Book book) {
        if (repository.findById(book.getId()).isPresent()) throw new IllegalArgumentException("Book ID already exists.");
        repository.save(book);
    }
    public void updateBook(String id, String title, String author) {
        Book book = getBookById(id);
        book.setTitle(title); book.setAuthor(author); repository.save(book);
    }
    public void deleteBook(String id) {
        Book book = getBookById(id);
        if (!book.isAvailable()) throw new IllegalStateException("Cannot delete a book that is on loan.");
        repository.deleteById(id);
    }
    public Book getBookById(String id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Book not found."));
    }
    public List<Book> getAllBooks() { return repository.findAll(); }
}
