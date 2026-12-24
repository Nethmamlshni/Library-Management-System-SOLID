# Library-Management-System-SOLID

## Requirements
- Java JDK 17 or later
- No external libraries
- Console application; sample data is stored in memory and resets when the program closes.

## Compile
Open a terminal in the `Final_SOLID_Library_Management_System` folder and run:

```bash
javac -d out $(find src -name "*.java")
```

## Run
```bash
java -cp out Main
```

## Folder guide
- `model/` – Book, Member, Loan data classes.
- `interfaces/` – contracts used by services and repositories.
- `repository/` – in-memory data storage implementations.
- `service/` – business rules and operations.
- `Main.java` – console menu and dependency setup.

## Where the SOLID principles are demonstrated

1. **SRP – Single Responsibility Principle**
   - `BookService`, `MemberService`, `LoanService`, `NotificationService` and repository classes have separate responsibilities.
   - Models store data; repositories store/retrieve data; services implement business operations.

2. **OCP – Open/Closed Principle**
   - `FineStrategy` is an abstraction for fine calculation.
   - `RegularFineStrategy` and `StudentFineStrategy` implement different fine rules.
   - A new rule can be added as another implementation without editing the existing strategies.

3. **LSP – Liskov Substitution Principle**
   - `RegularMember` and `StudentMember` are both `Member` subtypes.
   - Services accept the common `Member` abstraction and use its fine rate and borrowing limit.

4. **ISP – Interface Segregation Principle**
   - `BookRepository`, `MemberRepository`, `LoanRepository`, `NotificationSender`, and `FineStrategy` are small, focused interfaces.
   - Classes do not need to implement unrelated operations.

5. **DIP – Dependency Inversion Principle**
   - Services receive repository and sender interfaces through constructors.
   - `Main` creates the concrete implementations and injects them.

## Function checklist
Book: `addBook`, `updateBook`, `deleteBook`, `getBookById`, `getAllBooks`.
Member: `registerMember`, `updateMember`, `getMemberById`, `getAllMembers`.
Loan: `borrowBook`, `returnBook`, `getAllLoans`, `getActiveLoans`, `calculateFine`, `checkBookAvailability`.
Notification: `sendNotification`, `displayNotification`.
Fine: `calculateRegularFine`, `calculateStudentFine`.
Main: `displayMenu`, `handleUserInput`, `exitSystem`.

## Notes
- The loan period is 14 days.
- Regular fine is Rs. 50 per overdue day; student fine is Rs. 25 per overdue day.
- These are example assignment rules. Change the values if your lecturer's requirements specify different rules.
- This is an educational in-memory implementation, not a production database application.
