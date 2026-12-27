package service;
import interfaces.BookRepository;
import interfaces.LoanRepository;
import interfaces.MemberRepository;
import model.*;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

// SRP: manages borrowing and returning. DIP: depends on repository interfaces.
public class LoanService {
    private final BookRepository books;
    private final MemberRepository members;
    private final LoanRepository loans;
    private final FineService fineService;
    private final NotificationService notifications;

    public LoanService(BookRepository books, MemberRepository members, LoanRepository loans,
                       FineService fineService, NotificationService notifications) {
        this.books = books; this.members = members; this.loans = loans;
        this.fineService = fineService; this.notifications = notifications;
    }
    public Loan borrowBook(String bookId, String memberId) {
        Book book = books.findById(bookId).orElseThrow(() -> new IllegalArgumentException("Book not found."));
        Member member = members.findById(memberId).orElseThrow(() -> new IllegalArgumentException("Member not found."));
        if (!checkBookAvailability(bookId)) throw new IllegalStateException("Book is not available.");
        long activeCount = getActiveLoans().stream().filter(l -> l.getMember().getId().equals(memberId)).count();
        if (activeCount >= member.getLoanLimit()) throw new IllegalStateException("Member has reached the borrowing limit.");
        book.setAvailable(false);
        LocalDate today = LocalDate.now();
        Loan loan = new Loan(UUID.randomUUID().toString().substring(0, 8).toUpperCase(),
                book, member, today, today.plusDays(14));
        books.save(book); loans.save(loan);
        notifications.sendNotification(member.getEmail(), "Book '" + book.getTitle() + "' borrowed. Due date: " + loan.getDueDate());
        return loan;
    }
    public double returnBook(String loanId) {
        Loan loan = loans.findById(loanId).orElseThrow(() -> new IllegalArgumentException("Loan not found."));
        if (!loan.isActive()) throw new IllegalStateException("This loan has already been returned.");
        loan.markReturned(LocalDate.now());
        loan.getBook().setAvailable(true);
        books.save(loan.getBook()); loans.save(loan);
        double fine = calculateFine(loanId);
        notifications.sendNotification(loan.getMember().getEmail(), "Book returned. Fine: Rs. " + String.format("%.2f", fine));
        return fine;
    }
    public List<Loan> getAllLoans() { return loans.findAll(); }
    public List<Loan> getActiveLoans() {
        return loans.findAll().stream().filter(Loan::isActive).collect(Collectors.toList());
    }
    public double calculateFine(String loanId) {
        Loan loan = loans.findById(loanId).orElseThrow(() -> new IllegalArgumentException("Loan not found."));
        return fineService.calculateFine(loan.getMember(), (int) loan.getOverdueDays());
    }
    public boolean checkBookAvailability(String bookId) {
        Book book = books.findById(bookId).orElseThrow(() -> new IllegalArgumentException("Book not found."));
        return book.isAvailable();
    }
}
