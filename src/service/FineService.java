package service;
import interfaces.FineStrategy;
import model.Member;

// FineService selects a rule; calculation algorithms remain separate.
public class FineService {
    private final FineStrategy regularStrategy;
    private final FineStrategy studentStrategy;
    public FineService(FineStrategy regularStrategy, FineStrategy studentStrategy) {
        this.regularStrategy = regularStrategy; this.studentStrategy = studentStrategy;
    }
    public double calculateRegularFine(int overdueDays) { return regularStrategy.calculate(overdueDays); }
    public double calculateStudentFine(int overdueDays) { return studentStrategy.calculate(overdueDays); }
    public double calculateFine(Member member, int overdueDays) {
        return member.getFinePerDay() * Math.max(0, overdueDays);
    }
}
