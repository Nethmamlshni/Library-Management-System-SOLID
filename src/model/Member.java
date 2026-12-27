package model;

// LSP: Both RegularMember and StudentMember can be used wherever Member is expected.
public abstract class Member {
    private String id;
    private String name;
    private String email;

    public Member(String id, String name, String email) {
        this.id = id; this.name = name; this.email = email;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }

    // Each member type supplies its own fine rule and loan limit.
    public abstract double getFinePerDay();
    public abstract int getLoanLimit();

    @Override public String toString() {
        return String.format("%-8s | %-20s | %-28s | %s",
                id, name, email, getClass().getSimpleName());
    }
}
