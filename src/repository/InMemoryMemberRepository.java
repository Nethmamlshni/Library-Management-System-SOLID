package repository;
import interfaces.MemberRepository;
import model.Member;
import java.util.*;

// Repository: handles member data storage only.
public class InMemoryMemberRepository implements MemberRepository {
    private final Map<String, Member> members = new LinkedHashMap<>();
    public void save(Member member) { members.put(member.getId(), member); }
    public Optional<Member> findById(String id) { return Optional.ofNullable(members.get(id)); }
    public List<Member> findAll() { return new ArrayList<>(members.values()); }
}
