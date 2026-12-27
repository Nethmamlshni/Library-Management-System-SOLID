package model;

// Student member: lower fine rate and a different borrowing limit.
public class StudentMember extends Member {
    public StudentMember(String id, String name, String email) { super(id, name, email); }
    @Override public double getFinePerDay() { return 25.0; }
    @Override public int getLoanLimit() { return 5; }
}
