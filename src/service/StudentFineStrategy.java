package service;
import interfaces.FineStrategy;

// OCP: Student fine rule is another strategy; no need to change LoanService.
public class StudentFineStrategy implements FineStrategy {
    public double calculate(int overdueDays) { return Math.max(0, overdueDays) * 25.0; }
}
