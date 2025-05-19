package uri_levy_and_eden_lavi;

public class Lecturer {
    private String lecturerName;
    private int lecturerId;
    private DegreeLevel lecturerDegree;
    private String degreeName;
    private double lecturerWage;
    private Department lecturerDepartment;
    private Committee[] lecturerCommittees;
    private String[]essays;
    private int PlaceToInsertCommittee=0;

    public Lecturer(String lecturerName,int lecturerId,DegreeLevel lecturerDegree,String degreeName,double lecturerWage) {
        this.lecturerName=lecturerName;
        this.lecturerId=lecturerId;
        this.lecturerDegree=lecturerDegree;
        this.degreeName=degreeName;
        this.lecturerWage=lecturerWage;
        this.lecturerDepartment=null;
        this.lecturerCommittees=new Committee[10];
        this.essays=new String[10];
    }
    public String[] getEssays() {
        return essays;
    }
    public void setEssays(String[] essays) {}
    public Committee[] getLecturerCommittees() {
        return lecturerCommittees;
    }
    public void setLecturerCommittees(Committee[] lecturerCommittees) {
        this.lecturerCommittees = lecturerCommittees;
    }
    public String getLecturerName() {
        return lecturerName;
    }
    public void setLecturerName(String lecturerName) {
        this.lecturerName = lecturerName;
    }
    public int getLecturerId() {
        return lecturerId;
    }
    public void setLecturerId(int lecturerId) {
        this.lecturerId = lecturerId;
    }
    public DegreeLevel getLecturerDegree() {
        return lecturerDegree;
    }
    public void setLecturerDegree(DegreeLevel lecturerDegree) {
        this.lecturerDegree = lecturerDegree;
    }
    public String getDegreeName() {
        return degreeName;
    }
    public void setDegreeName(String degreeName) {
        this.degreeName = degreeName;
    }
    public double getLecturerWage() {
        return lecturerWage;
    }
    public void setLecturerWage(double lecturerWage) {
        this.lecturerWage = lecturerWage;
    }
    public Department getLecturerDepartment() {
        return lecturerDepartment;
    }
    public void setLecturerDepartment(Department lecturerDepartment) {
        this.lecturerDepartment = lecturerDepartment;
    }

    public boolean AddCommittee(Committee committee) {
        if (committee!=null) {
            setLecturerCommittees(College.AddCommitteeToArr(getLecturerCommittees(), committee, PlaceToInsertCommittee++));
            return true;
        }
        return false;
    }
    public void RemoveCommittee(Committee committee) {
        Committee[] upadteCommittees=new Committee[getLecturerCommittees().length];
        int indexOfUpadteCommittees=0;
        for(int i=0;i<getLecturerCommittees().length;i++) {
            if(getLecturerCommittees()[i]!=null&& !(getLecturerCommittees()[i].getCommitteeName().equals(committee.getCommitteeName()))) {
                upadteCommittees[indexOfUpadteCommittees]=getLecturerCommittees()[i];
                indexOfUpadteCommittees++;
            }
        }
        if(committee.IsLecturerInCommittee(this)){
            PlaceToInsertCommittee--;
            setLecturerCommittees(upadteCommittees);
        }
    }
    public boolean IsCommitteeInLecturerCommittees(Committee committee) {
        if (committee==null){
            return false;
        }
        for (int i=0;i<getLecturerCommittees().length;i++) {
            if (getLecturerCommittees()[i].equals(committee)) {
                return true;
            }
        }
        return false;
    }
    public int CountNumberOfEsaays(){
        int count=0;
        for (int i=0;i<getEssays().length;i++) {
            if (getEssays()[i]!=null) {
                count++;
            }
        }
        return count;
    }
    public String toString() {
        String strCommittes="";
        if (PlaceToInsertCommittee==0) {
            strCommittes = "has none";
        }
        else {
            for (int i=0;i<getLecturerCommittees().length;i++) {
                if (getLecturerCommittees()[i]!=null) {
                    strCommittes += getLecturerCommittees()[i].getCommitteeName() + ",";
                }
            }
        }
        String departmentName="";
        if (lecturerDepartment==null){
            departmentName="has none";
        }
        else {
            departmentName=lecturerDepartment.getDepartmentName();
        }
        return "Lecturer Details:\n" +
                "  Name         : " + lecturerName + "\n" +
                "  ID           : " + lecturerId + "\n" +
                "  Degree level    : " + lecturerDegree.name() + "\n" +
                "  Degree Name  : " + degreeName + "\n" +
                "  Wage         : $" + lecturerWage+"\n"+
                "  Lecturer Department : " + departmentName + "\n"+
                "  Lecturer Committees : " + strCommittes;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Lecturer lecturer = (Lecturer) obj;

        if (lecturerId != lecturer.lecturerId) return false;
        if (lecturerDegree != lecturer.lecturerDegree) return false;
        if (degreeName.equals(lecturer.degreeName)) return false;
        if (lecturerWage != lecturer.lecturerWage) return false;
        if (lecturerDepartment.equals(lecturer.lecturerDepartment)) return false;
        boolean result=true;
        if (this.lecturerCommittees.length != lecturer.getLecturerCommittees().length) {
            return false;
        }
        for (int i=0;i<this.lecturerCommittees.length;i++){
            if (this.lecturerCommittees[i]!=null&&!lecturer.IsCommitteeInLecturerCommittees(this.lecturerCommittees[i])){
                result=false;
            }
        }
        return result;
    }
}
enum DegreeLevel {
    FIRST_DIPLOMA(1),
    SECOND_DIPLOMA(2),
    DOCTOR(3),
    PROFESSOR(4);

    private int rank;

    DegreeLevel(int rank) {
        this.rank = rank;
    }
    public int getRank() {
        return rank;
    }
    public boolean HeadOfCommitteeRankCheck() {
        if (getRank()>2) {
            return true;
        }
        return false;
    }
    public static String IsValidInput(String input) {
        String normalized = input.toUpperCase().trim();
        for (DegreeLevel degreeLevel : DegreeLevel.values()) {
            if (degreeLevel.name().toUpperCase().trim().equals(input.toUpperCase().trim())) {
                return degreeLevel.name().trim().toUpperCase();
            }
        }
        switch (normalized) {
            case "DOC":
                return "DOCTOR";
            case "PROF":
                return "PROFESSOR";
            case "FIRST":
                return "FIRST_DIPLOMA";
            case "SECOND":
                return "SECOND_DIPLOMA";
            case "FIRST DIPLOMA":
                return "FIRST_DIPLOMA";
            case "SECOND DIPLOMA":
                return "SECOND_DIPLOMA";
            case "1":
                return "FIRST_DIPLOMA";
            case "2":
                return "SECOND_DIPLOMA";
            case "3":
                return "DOCTOR";
            case "4":
                return "PROFESSOR";
            default:
                return null;
        }
    }

}

