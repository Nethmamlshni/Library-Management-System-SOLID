package model;

// Regular member: standard borrowing limit and fine rate.
public class RegularMember extends Member {
    public RegularMember(String id, String name, String email) { super(id, name, email); }
    @Override public double getFinePerDay() { return 50.0; }
    @Override public int getLoanLimit() { return 3; }
}
