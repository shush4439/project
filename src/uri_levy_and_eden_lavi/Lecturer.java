package uri_levy_and_eden_lavi;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class Lecturer implements Serializable {
    private String lecturerName;
    private int lecturerId;
    private DegreeLevel lecturerDegree;
    private String degreeName;
    private double lecturerWage;
    private Department lecturerDepartment;
    private Map<String,Committee> lecturerCommittees;

    public Lecturer(String lecturerName,int lecturerId,DegreeLevel lecturerDegree,String degreeName,double lecturerWage) {
        this.lecturerName=lecturerName;
        this.lecturerId=lecturerId;
        this.lecturerDegree=lecturerDegree;
        this.degreeName=degreeName;
        this.lecturerWage=lecturerWage;
        this.lecturerDepartment=null;
        this.lecturerCommittees=new HashMap<String,Committee>();
    }
    public Map<String,Committee> getLecturerCommittees() {
        return lecturerCommittees;
    }
    public void setLecturerCommittees(Map<String,Committee> lecturerCommittees) {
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
            Map<String,Committee> committees = getLecturerCommittees();
            committees.put(committee.getCommitteeName(),committee);
            setLecturerCommittees(committees);
            return true;
        }
        return false;
    }
    public void RemoveCommittee(Committee committee) {
        Map<String,Committee> committees = getLecturerCommittees();
        committees.remove(committee.getCommitteeName());
        setLecturerCommittees(committees);
    }
    public boolean IsCommitteeInLecturerCommittees(Committee committee) {
        if (committee==null){
            return false;
        }
        return getLecturerCommittees().containsKey(committee.getCommitteeName());
    }
    public String toString() {
        String strCommittes="";
        if (getLecturerCommittees().isEmpty()) {
            strCommittes = "has none";
        }
        else {
            for(String key : getLecturerCommittees().keySet()) {
                strCommittes += getLecturerCommittees().get(key).getCommitteeName() + ",";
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
        if (this.lecturerCommittees.size() != lecturer.getLecturerCommittees().size()) {
            return false;
        }
        for (String key : this.lecturerCommittees.keySet()) {
            if (!lecturer.IsCommitteeInLecturerCommittees(this.lecturerCommittees.get(key))) {
                result=false;
            }
        }
        return result;
    }
}
enum DegreeLevel implements Serializable{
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
    public static String IsValidInput(String input) throws CustomException {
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
                throw new CustomException("\nYour input isn't a valid degree level, please choose another one: ");
        }
    }

}

