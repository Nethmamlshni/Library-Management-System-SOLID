package interfaces;

// OCP: New fine rules can be added by implementing this interface.
public interface FineStrategy {
    double calculate(int overdueDays);
}
