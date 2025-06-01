package uri_levy_and_eden_lavi;

public class Committee {
    private String CommitteeName;
    private Lecturer[] lecturers;
    private Lecturer headOfCommittee;
    private int PlaceToInsertLecturer=0;

    public Committee(String CommitteeName,Lecturer headOfCommittee) {
        this.CommitteeName = CommitteeName;
        this.lecturers = new Lecturer[10];
        this.headOfCommittee = headOfCommittee;
    }
    public Committee(Committee committee) {
        this.CommitteeName = committee.CommitteeName+"-new";
        this.headOfCommittee = committee.headOfCommittee;
        this.lecturers = new Lecturer[10];
        for (int i = 0; i < committee.getLecturers().length; i++) {
            AddLecturer(committee.getLecturers()[i]);
        }
    }
    public String getCommitteeName() {
        return this.CommitteeName;
    }
    public void setCommitteeName(String committeeName) {
        this.CommitteeName = committeeName;
    }
    public Lecturer[] getLecturers() {
        return this.lecturers;
    }
    public void setLecturers(Lecturer[] lecturers) {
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
                setLecturers(College.AddLecturerToArr(getLecturers(), lecturer, PlaceToInsertLecturer++));
                return true;
            }
        }
        return false;
    }
    public boolean IsLecturerInCommittee(Lecturer lecturer) {
        for (int i = 0; i < getLecturers().length; i++) {
            if (getLecturers()[i]!=null && getLecturers()[i].getLecturerName().equals(lecturer.getLecturerName())) {
                return true;
            }
        }
        return false;
    }
    public boolean RemoveLecturer(Lecturer lecturer) {
        Lecturer[] updatedLecturers = new Lecturer[getLecturers().length];
        int updateLecturerIndex = 0;
        for (int i = 0; i < getLecturers().length; i++) {
            if (getLecturers()[i]!=null && !(getLecturers()[i].getLecturerName().equals(lecturer.getLecturerName()))) {
                updatedLecturers[updateLecturerIndex]=getLecturers()[i];
                updateLecturerIndex++;
            }
        }
        if(IsLecturerInCommittee(lecturer)){
            lecturer.RemoveCommittee(this);
            PlaceToInsertLecturer--;
            setLecturers(updatedLecturers);
            return true;
        }
        return false;
    }
    public String toString() {
        String strOfLecturers = "";
        if (PlaceToInsertLecturer==0) {
            strOfLecturers = "has none";
        }
        else {
            for ( int i=0;i<getLecturers().length;i++) {
                if (getLecturers()[i]!=null) {
                    strOfLecturers += getLecturers()[i].getLecturerName() + ",";
                }
            }
        }
        return "Committee Details:\n" +
                "  Name         : " + CommitteeName + "\n" +
                "  Lecturers in the committee: " + strOfLecturers + "\n" +
                "  Head of Committee Details   : " +"\n"
                +headOfCommittee.toString();
    }
    @Override
    public boolean equals(Object obj){
        if (this == obj) return true; // Same reference
        if (obj == null || getClass() != obj.getClass()) return false;
        boolean result=true;
        Committee other = (Committee) obj;
        if (this.lecturers.length != other.getLecturers().length) {
            return false;
        }
        for (int i=0;i<this.lecturers.length;i++){
            if (this.lecturers[i]!=null&&!other.IsLecturerInCommittee(this.lecturers[i])){
                result=false;
            }
        }
        if (!this.headOfCommittee.equals(other.headOfCommittee)){
            result=false;
        }
        return result;
    }

}
