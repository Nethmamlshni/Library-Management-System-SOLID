package interfaces;
import model.Member;
import java.util.List;
import java.util.Optional;

// DIP: The MemberRepository interface is used by the MemberService to access member data.
public interface MemberRepository {
    void save(Member member);
    Optional<Member> findById(String id);
    List<Member> findAll();
}
