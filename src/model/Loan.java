package model;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

// Model class: stores one borrowing transaction.
public class Loan {
    private String id;
    private Book book;
    private Member member;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    public Loan(String id, Book book, Member member, LocalDate borrowDate, LocalDate dueDate) {
        this.id = id; this.book = book; this.member = member;
        this.borrowDate = borrowDate; this.dueDate = dueDate;
    }
    public String getId() { return id; }
    public Book getBook() { return book; }
    public Member getMember() { return member; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public boolean isActive() { return returnDate == null; }
    public void markReturned(LocalDate date) { this.returnDate = date; }
    public long getOverdueDays() {
        LocalDate end = returnDate == null ? LocalDate.now() : returnDate;
        return Math.max(0, ChronoUnit.DAYS.between(dueDate, end));
    }
    @Override public String toString() {
        return String.format("%-8s | %-8s | %-8s | %-12s | %-12s | %s",
                id, book.getId(), member.getId(), borrowDate, dueDate,
                isActive() ? "ACTIVE" : "RETURNED");
    }
}
