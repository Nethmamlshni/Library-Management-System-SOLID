import interfaces.*;
import model.*;
import repository.*;
import service.*;
import java.util.List;
import java.util.Scanner;

// Application entry point. It wires dependencies and handles console input only.
public class Main {
    private final Scanner scanner = new Scanner(System.in);
    private final BookRepository bookRepository = new InMemoryBookRepository();
    private final MemberRepository memberRepository = new InMemoryMemberRepository();
    private final LoanRepository loanRepository = new InMemoryLoanRepository();
    private final BookService bookService = new BookService(bookRepository);
    private final MemberService memberService = new MemberService(memberRepository);
    private final FineService fineService = new FineService(new RegularFineStrategy(), new StudentFineStrategy());
    private final NotificationService notificationService = new NotificationService(new ConsoleNotificationSender());
    private final LoanService loanService = new LoanService(bookRepository, memberRepository, loanRepository, fineService, notificationService);
    private boolean running = true;

    public static void main(String[] args) { new Main().start(); }

    private void start() {
        loadSampleData();
        System.out.println("\nWelcome! Sample books and members have been added for demonstration.");
        while (running) {
            displayMenu();
            handleUserInput();
        }
    }

    // Sample records make it easy to test the system immediately.
    private void loadSampleData() {
        bookService.addBook(new Book("B001", "Clean Code", "Robert C. Martin"));
        bookService.addBook(new Book("B002", "Effective Java", "Joshua Bloch"));
        memberService.registerMember(new RegularMember("M001", "Amal Perera", "amal@example.com"));
        memberService.registerMember(new StudentMember("M002", "Nimali Silva", "nimali@example.com"));
    }

    // Required Main menu function.
    public void displayMenu() {
        System.out.println("\n╔══════════════════════════════════════════════╗");
        System.out.println("║       LIBRARY MANAGEMENT SYSTEM              ║");
        System.out.println("║            SOLID ARCHITECTURE                ║");
        System.out.println("╠══════════════════════════════════════════════╣");
        System.out.println("║                                              ║");
        System.out.println("║  1. Book Management                          ║");
        System.out.println("║  2. Member Management                        ║");
        System.out.println("║  3. Borrow Book                              ║");
        System.out.println("║  4. Return Book                              ║");
        System.out.println("║  5. Loan Management                          ║");
        System.out.println("║  6. Fine Management                          ║");
        System.out.println("║  7. Notification Management                  ║");
        System.out.println("║                                              ║");
        System.out.println("║  0. Exit                                     ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.print("Select an option: ");
    }

    // Required Main input function; each menu item is delegated to a focused method.
    public void handleUserInput() {
        String choice = scanner.nextLine().trim();
        try {
            switch (choice) {
                case "1": bookMenu(); break;
                case "2": memberMenu(); break;
                case "3": borrowMenu(); break;
                case "4": returnMenu(); break;
                case "5": loanMenu(); break;
                case "6": fineMenu(); break;
                case "7": notificationService.displayNotification(); pause(); break;
                case "0": exitSystem(); break;
                default: System.out.println("Invalid option. Please select 0-7."); pause();
            }
        } catch (RuntimeException ex) {
            System.out.println("\n[ERROR] " + ex.getMessage());
            pause();
        }
    }

    // Book menu calls the five BookService operations.
    private void bookMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n========== BOOK MANAGEMENT ==========");
            System.out.println("1 Add book   2 Update book   3 Delete book");
            System.out.println("4 Find book  5 List books    0 Back");
            System.out.print("Choose: ");
            switch (scanner.nextLine().trim()) {
                case "1":
                    bookService.addBook(new Book(input("Book ID: "), input("Title: "), input("Author: ")));
                    System.out.println("Book added successfully."); break;
                case "2":
                    bookService.updateBook(input("Book ID: "), input("New title: "), input("New author: "));
                    System.out.println("Book updated successfully."); break;
                case "3":
                    bookService.deleteBook(input("Book ID: "));
                    System.out.println("Book deleted successfully."); break;
                case "4":
                    System.out.println(bookService.getBookById(input("Book ID: "))); break;
                case "5":
                    System.out.println("\nID       | TITLE                     | AUTHOR               | STATUS");
                    bookService.getAllBooks().forEach(System.out::println); break;
                case "0": back = true; continue;
                default: System.out.println("Invalid option.");
            }
            pause();
        }
    }

    // Member menu demonstrates RegularMember and StudentMember as interchangeable Member types.
    private void memberMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n========== MEMBER MANAGEMENT ==========");
            System.out.println("1 Register regular member  2 Register student member");
            System.out.println("3 Update member            4 Find member");
            System.out.println("5 List members             0 Back");
            System.out.print("Choose: ");
            switch (scanner.nextLine().trim()) {
                case "1": registerMember(false); break;
                case "2": registerMember(true); break;
                case "3":
                    memberService.updateMember(input("Member ID: "), input("New name: "), input("New email: "));
                    System.out.println("Member updated successfully."); break;
                case "4": System.out.println(memberService.getMemberById(input("Member ID: "))); break;
                case "5":
                    System.out.println("\nID       | NAME                 | EMAIL                        | TYPE");
                    memberService.getAllMembers().forEach(System.out::println); break;
                case "0": back = true; continue;
                default: System.out.println("Invalid option.");
            }
            pause();
        }
    }
    private void registerMember(boolean student) {
        String id = input("Member ID: "), name = input("Name: "), email = input("Email: ");
        Member member = student ? new StudentMember(id, name, email) : new RegularMember(id, name, email);
        memberService.registerMember(member);
        System.out.println("Member registered successfully.");
    }

    private void borrowMenu() {
        System.out.println("\n========== BORROW A BOOK ==========");
        Loan loan = loanService.borrowBook(input("Book ID: "), input("Member ID: "));
        System.out.println("Borrowing successful. Loan ID: " + loan.getId());
        System.out.println("Due date: " + loan.getDueDate()); pause();
    }
    private void returnMenu() {
        System.out.println("\n========== RETURN A BOOK ==========");
        String id = input("Loan ID: ");
        double fine = loanService.returnBook(id);
        System.out.printf("Book returned successfully. Fine: Rs. %.2f%n", fine); pause();
    }
    private void loanMenu() {
        System.out.println("\n========== LOAN MANAGEMENT ==========");
        System.out.println("1 All loans  2 Active loans  3 Check book availability  0 Back");
        System.out.print("Choose: ");
        switch (scanner.nextLine().trim()) {
            case "1": printLoans(loanService.getAllLoans()); break;
            case "2": printLoans(loanService.getActiveLoans()); break;
            case "3":
                System.out.println(loanService.checkBookAvailability(input("Book ID: ")) ? "Book is available." : "Book is on loan.");
                break;
            case "0": return;
            default: System.out.println("Invalid option.");
        }
        pause();
    }
    private void printLoans(List<Loan> loans) {
        System.out.println("\nLOAN ID  | BOOK ID  | MEMBER   | BORROW DATE  | DUE DATE     | STATUS");
        if (loans.isEmpty()) System.out.println("No loan records found.");
        else loans.forEach(System.out::println);
    }
    private void fineMenu() {
        System.out.println("\n========== FINE MANAGEMENT ==========");
        System.out.println("1 Calculate regular fine (Rs. 50/day)");
        System.out.println("2 Calculate student fine (Rs. 25/day)");
        System.out.println("3 Calculate fine for a loan");
        System.out.print("Choose: ");
        switch (scanner.nextLine().trim()) {
            case "1": System.out.printf("Fine: Rs. %.2f%n", fineService.calculateRegularFine(readDays())); break;
            case "2": System.out.printf("Fine: Rs. %.2f%n", fineService.calculateStudentFine(readDays())); break;
            case "3": System.out.printf("Fine: Rs. %.2f%n", loanService.calculateFine(input("Loan ID: "))); break;
            default: System.out.println("Invalid option.");
        }
        pause();
    }
    private int readDays() {
        int days = Integer.parseInt(input("Overdue days: "));
        if (days < 0) throw new IllegalArgumentException("Days cannot be negative.");
        return days;
    }

    // Required exit function.
    public void exitSystem() {
        running = false;
        System.out.println("\nThank you for using the Library Management System. Goodbye!");
    }
    private String input(String prompt) { System.out.print(prompt); return scanner.nextLine().trim(); }
    private void pause() { System.out.print("\nPress Enter to continue..."); scanner.nextLine(); }
}
