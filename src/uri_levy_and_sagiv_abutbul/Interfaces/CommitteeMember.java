package uri_levy_and_sagiv_abutbul.Interfaces;
import uri_levy_and_sagiv_abutbul.Committee;
import java.io.Serializable;
@SuppressWarnings("all")
public interface CommitteeMember extends CollegeStaff, Serializable {
    public void RemoveCommittee(Committee committee);
    public boolean AddCommittee(Committee committee);
}
