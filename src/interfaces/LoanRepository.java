package interfaces;
import model.Loan;
import java.util.List;
import java.util.Optional;

// DIP: The LoanRepository interface is used by the LoanService to access loan data.
public interface LoanRepository {
    void save(Loan loan);
    Optional<Loan> findById(String id);
    List<Loan> findAll();
}
