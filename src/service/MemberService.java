package service;
import interfaces.MemberRepository;
import model.Member;
import java.util.List;

// SRP: member registration and member lookup are handled here.
public class MemberService {
    private final MemberRepository repository;
    public MemberService(MemberRepository repository) { this.repository = repository; }

    public void registerMember(Member member) {
        if (repository.findById(member.getId()).isPresent()) throw new IllegalArgumentException("Member ID already exists.");
        repository.save(member);
    }
    public void updateMember(String id, String name, String email) {
        Member member = getMemberById(id);
        member.setName(name); member.setEmail(email); repository.save(member);
    }
    public Member getMemberById(String id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Member not found."));
    }
    public List<Member> getAllMembers() { return repository.findAll(); }
}
