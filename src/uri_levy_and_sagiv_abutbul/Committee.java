package uri_levy_and_sagiv_abutbul;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@SuppressWarnings("all")
public class Committee implements Serializable {
    private String committeeName;
    private Map<String, Lecturer> lecturers;
    private Lecturer headOfCommittee;
    private DegreeLevel committeeDegreeLevel;

    public Committee(String committeeName, Lecturer headOfCommittee, DegreeLevel committeeDegreeLevel) {
        this.committeeName = committeeName;
        this.lecturers = new HashMap<>();
        this.headOfCommittee = headOfCommittee;
        this.committeeDegreeLevel = committeeDegreeLevel;
    }

    public Committee(Committee committee) {
        this.committeeName = committee.committeeName + "-new";
        this.headOfCommittee = committee.headOfCommittee;
        this.committeeDegreeLevel = committee.committeeDegreeLevel;
        this.lecturers = new HashMap<>();
        
        for (Lecturer lecturer : committee.getLecturers().values()) {
            if (lecturer != null) {
                AddLecturer(lecturer);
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

    public Map<String, Lecturer> getLecturers() {
        return Collections.unmodifiableMap(this.lecturers);
    }

    public void setLecturers(Map<String, Lecturer> lecturers) {
        this.lecturers = lecturers != null ? new HashMap<>(lecturers) : new HashMap<>();
    }

    public Lecturer getHeadOfCommittee() {
        return this.headOfCommittee;
    }

    public void setHeadOfCommittee(Lecturer headOfCommittee) {
        this.headOfCommittee = headOfCommittee;
    }

    public boolean AddLecturer(Lecturer lecturer) {
        if (lecturer != null) {
            if (!IsLecturerInCommittee(lecturer) && lecturer != headOfCommittee) {
                this.lecturers.put(lecturer.getLecturerName(), lecturer);
                return true;
            }
        }
        return false;
    }

    public boolean IsLecturerInCommittee(Lecturer lecturer) {
        if (lecturer == null) {
            return false;
        }
        return this.lecturers.containsKey(lecturer.getLecturerName());
    }

    public boolean RemoveLecturer(Lecturer lecturer) {
        if (IsLecturerInCommittee(lecturer)) {
            lecturer.RemoveCommittee(this);
            this.lecturers.remove(lecturer.getLecturerName());
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder strOfLecturers = new StringBuilder();
        if (this.lecturers.isEmpty()) {
            strOfLecturers.append("has none");
        } else {
            for (String key : this.lecturers.keySet()) {
                if (this.lecturers.get(key) != null) {
                    strOfLecturers.append(this.lecturers.get(key).getLecturerName()).append(",");
                }
            }
        }
        return "Committee Details:\n" +
                "  Name         : " + committeeName + "\n" +
                "  Lecturers in the committee: " + strOfLecturers + "\n" +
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
        
        return Objects.equals(this.lecturers, other.lecturers);
    }
}