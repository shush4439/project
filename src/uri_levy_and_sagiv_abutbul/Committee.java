package uri_levy_and_sagiv_abutbul;

import uri_levy_and_sagiv_abutbul.Interfaces.CommitteeMember;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@SuppressWarnings("all")
public class Committee implements Serializable {
    private String committeeName;
    private Map<String, CommitteeMember> CommitteeMembers;
    private Lecturer headOfCommittee;
    private DegreeLevel committeeDegreeLevel;
    private static final int HeadOfCommitteeMinDegreeLevel = 2;

    public Committee(String committeeName, Lecturer headOfCommittee, DegreeLevel committeeDegreeLevel) {
        this.committeeName = committeeName;
        this.CommitteeMembers = new HashMap<>();
        this.headOfCommittee = headOfCommittee;
        this.committeeDegreeLevel = committeeDegreeLevel;
    }

    public Committee(Committee committee) {
        this.committeeName = committee.committeeName + "-new";
        this.headOfCommittee = committee.headOfCommittee;
        this.committeeDegreeLevel = committee.committeeDegreeLevel;
        this.CommitteeMembers = new HashMap<>();

        for (CommitteeMember member : committee.getMembers().values()) {
            if (member != null) {
                AddMember(member);
            }
        }
    }

    public DegreeLevel getCommitteeDegreeLevel() {
        return this.committeeDegreeLevel;
    }

    public void setCommitteeDegreeLevel(DegreeLevel committeeDegreeLevel) {
        this.committeeDegreeLevel = committeeDegreeLevel;
    }

    public String getCommitteeName() {
        return this.committeeName;
    }

    public void setCommitteeName(String committeeName) {
        this.committeeName = committeeName;
    }

    public Map<String, CommitteeMember> getMembers() {
        return Collections.unmodifiableMap(this.CommitteeMembers);
    }

    public void setMembers(Map<String, CommitteeMember> committeeMembers) {
        this.CommitteeMembers = committeeMembers != null ? new HashMap<>(committeeMembers) : new HashMap<>();
    }

    public Lecturer getHeadOfCommittee() {
        return this.headOfCommittee;
    }

    public void setHeadOfCommittee(Lecturer headOfCommittee) {
        this.headOfCommittee = headOfCommittee;
    }

    public boolean AddMember(CommitteeMember member) {
        if (member != null) {
            if (!IsMemeberInCommittee(member) && member != headOfCommittee) {
                this.CommitteeMembers.put(member.getMemberName(), member);
                return true;
            }
        }
        return false;
    }

    public boolean IsMemeberInCommittee(CommitteeMember member) {
        if (member == null) {
            return false;
        }
        return this.CommitteeMembers.containsKey(member.getMemberName());
    }

    public boolean RemoveMember(CommitteeMember member) {
        if (IsMemeberInCommittee(member)) {
            member.RemoveCommittee(this);
            this.CommitteeMembers.remove(member.getMemberName());
            return true;
        }
        return false;
    }

    public boolean HeadOfCommitteeRankCheck(Lecturer Member) {
        if ((Member.getLecturerDegree().getRank()) > HeadOfCommitteeMinDegreeLevel) {
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder strOfMembers = new StringBuilder();
        if (this.CommitteeMembers.isEmpty()) {
            strOfMembers.append("has none");
        } else {
            for (String key : this.CommitteeMembers.keySet()) {
                if (this.CommitteeMembers.get(key) != null) {
                    strOfMembers.append(this.CommitteeMembers.get(key).getMemberName()).append(",");
                }
            }
        }
        return "Committee Details:\n" +
                "  Name         : " + committeeName + "\n" +
                "  Members in the committee: " + strOfMembers + "\n" +
                "  Committee Level : " + committeeDegreeLevel.name() + "\n" +
                "  Head of Committee Details   : \n" +
                (headOfCommittee != null ? headOfCommittee.toString() : "None");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Committee other = (Committee) obj;

        if (!Objects.equals(this.committeeName, other.committeeName)) return false;
        if (!Objects.equals(this.committeeDegreeLevel, other.committeeDegreeLevel)) return false;
        if (!Objects.equals(this.headOfCommittee, other.headOfCommittee)) return false;

        return Objects.equals(this.CommitteeMembers, other.CommitteeMembers);
    }
}