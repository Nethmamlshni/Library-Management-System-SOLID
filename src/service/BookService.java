package service;
import interfaces.BookRepository;
import model.Book;
import java.util.List;

// SRP: The BookService class adheres to the Single Responsibility Principle (SRP) by focusing solely on the business logic related to managing books. It does not handle any persistence logic directly, which is delegated to the BookRepository interface. This separation of concerns ensures that the BookService class has one reason to change: changes in the business rules for managing books.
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
