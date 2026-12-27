package service;
import interfaces.FineStrategy;

// OCP: Regular fine rule is one replaceable strategy.
public class RegularFineStrategy implements FineStrategy {
    public double calculate(int overdueDays) { return Math.max(0, overdueDays) * 50.0; }
}
