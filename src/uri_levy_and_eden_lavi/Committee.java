package uri_levy_and_eden_lavi;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Committee implements Serializable {
    private String CommitteeName;
    private Map<String,Lecturer> lecturers;
    private Lecturer headOfCommittee;
    private DegreeLevel CommitteeDegreeLevel;

    public Committee(String CommitteeName,Lecturer headOfCommittee,DegreeLevel committeeDegreeLevel) {
        this.CommitteeName = CommitteeName;
        this.lecturers = new HashMap<String,Lecturer>();
        this.headOfCommittee = headOfCommittee;
        this.CommitteeDegreeLevel = committeeDegreeLevel;
    }
    public Committee(Committee committee) {
        this.CommitteeName = committee.CommitteeName+"-new";
        this.headOfCommittee = committee.headOfCommittee;
        this.CommitteeDegreeLevel = committee.CommitteeDegreeLevel;
        this.lecturers = new HashMap<String,Lecturer>();
        for (int i = 0; i < committee.getLecturers().size(); i++) {
            AddLecturer(committee.getLecturers().get(i));
        }
    }
    public DegreeLevel getCommitteeDegreeLevel(){
        return this.CommitteeDegreeLevel;
    }
    public void setCommitteeDegreeLevel(DegreeLevel CommitteeDegreeLevel){
        this.CommitteeDegreeLevel = CommitteeDegreeLevel;
    }
    public String getCommitteeName() {
        return this.CommitteeName;
    }
    public void setCommitteeName(String committeeName) {
        this.CommitteeName = committeeName;
    }
    public Map<String,Lecturer> getLecturers() {
        return this.lecturers;
    }
    public void setLecturers(Map<String,Lecturer> lecturers) {
        this.lecturers = lecturers;
    }
    public Lecturer getHeadOfCommittee() {
        return this.headOfCommittee;
    }
    public void setHeadOfCommittee(Lecturer headOfCommittee) {
        this.headOfCommittee = headOfCommittee;
    }

    public boolean AddLecturer(Lecturer lecturer) {
        if (lecturer!=null) {
            if (!IsLecturerInCommittee(lecturer) && lecturer!=headOfCommittee) {
                Map<String,Lecturer> lecturers=getLecturers();
                lecturers.put(lecturer.getLecturerName(),lecturer);
                setLecturers(lecturers);
                return true;
            }
        }
        return false;
    }
    public boolean IsLecturerInCommittee(Lecturer lecturer) {
        if (lecturer ==null) {
            return false;
        }
        return  getLecturers().containsKey(lecturer.getLecturerName());
    }
    public boolean RemoveLecturer(Lecturer lecturer) {
        if(IsLecturerInCommittee(lecturer)){
            lecturer.RemoveCommittee(this);
            Map<String,Lecturer> lecturers=getLecturers();
            lecturers.remove(lecturer.getLecturerName());
            setLecturers(lecturers);
            return true;
        }
        return false;
    }
    public String toString() {
        String strOfLecturers = "";
        if (getLecturers().isEmpty()) {
            strOfLecturers = "has none";
        }
        else {
            for ( String key : getLecturers().keySet()) {
                if (getLecturers().get(key)!=null) {
                    strOfLecturers += getLecturers().get(key).getLecturerName() + ",";
                }
            }
        }
        return "Committee Details:\n" +
                "  Name         : " + CommitteeName + "\n" +
                "  Lecturers in the committee: " + strOfLecturers + "\n" +
                "  Committee Level : " + CommitteeDegreeLevel.name() + "\n" +
                "  Head of Committee Details   : " +"\n"
                +headOfCommittee.toString();
    }
    @Override
    public boolean equals(Object obj){
        if (this == obj) return true; // Same reference
        if (obj == null || getClass() != obj.getClass()) return false;
        boolean result=true;
        Committee other = (Committee) obj;
        if (this.lecturers.size() != other.getLecturers().size()) {
            return false;
        }
        ///special cloned lecturer case:
        if ((CommitteeName).equals(other.getCommitteeName()+"-new")) return false;
        ///
        for (String key : this.lecturers.keySet()) {
            if (this.lecturers.get(key)!=null&&!other.IsLecturerInCommittee(this.lecturers.get(key))){
                result=false;
            }
        }
        if (!this.headOfCommittee.equals(other.headOfCommittee)){
            result=false;
        }
        return result;
    }

}
