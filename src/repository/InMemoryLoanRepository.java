package repository;
import interfaces.LoanRepository;
import model.Loan;
import java.util.*;

// Repository: handles loan data storage only.
public class InMemoryLoanRepository implements LoanRepository {
    private final Map<String, Loan> loans = new LinkedHashMap<>();
    public void save(Loan loan) { loans.put(loan.getId(), loan); }
    public Optional<Loan> findById(String id) { return Optional.ofNullable(loans.get(id)); }
    public List<Loan> findAll() { return new ArrayList<>(loans.values()); }
}
