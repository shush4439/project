package uri_levy_and_sagiv_abutbul;

import uri_levy_and_sagiv_abutbul.Interfaces.CollegeStaff;
import uri_levy_and_sagiv_abutbul.Interfaces.CommitteeMember;
import uri_levy_and_sagiv_abutbul.Interfaces.DepartmentMember;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@SuppressWarnings("all")
public class Lecturer implements Serializable, CollegeStaff, CommitteeMember, DepartmentMember {
    private String lecturerName;
    private int lecturerId;
    private DegreeLevel lecturerDegree;
    private String degreeName;
    private double lecturerWage;
    private Department lecturerDepartment;
    private Map<String, Committee> lecturerCommittees;

    public Lecturer(String lecturerName, int lecturerId, DegreeLevel lecturerDegree, String degreeName, double lecturerWage) {
        this.lecturerName = lecturerName;
        this.lecturerId = lecturerId;
        this.lecturerDegree = lecturerDegree;
        this.degreeName = degreeName;
        this.lecturerWage = lecturerWage;
        this.lecturerDepartment = null;
        this.lecturerCommittees = new HashMap<String, Committee>();
    }

    public Map<String, Committee> getLecturerCommittees() {
        return Collections.unmodifiableMap(lecturerCommittees);
    }

    public void setLecturerCommittees(Map<String, Committee> lecturerCommittees) {
        this.lecturerCommittees = lecturerCommittees != null ? new HashMap<>(lecturerCommittees) : new HashMap<>();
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
    public String getMemberName() {
        return lecturerName;
    }
    public boolean AddCommittee(Committee committee) {
        if (committee != null) {
            this.lecturerCommittees.put(committee.getCommitteeName(), committee);
            return true;
        }
        return false;
    }

    public void RemoveCommittee(Committee committee) {
        if (committee != null) {
            this.lecturerCommittees.remove(committee.getCommitteeName());
        }
    }

    public boolean IsCommitteeInLecturerCommittees(Committee committee) {
        if (committee == null) {
            return false;
        }
        return this.lecturerCommittees.containsKey(committee.getCommitteeName());
    }

    public int CountNumberOfEssays() {
        return 0;
    }

    @Override
    public String toString() {
        String strCommittees;
        if (this.lecturerCommittees.isEmpty()) {
            strCommittees = "has none";
        } else {
            strCommittees = String.join(", ", this.lecturerCommittees.keySet());
        }

        String deptName = (lecturerDepartment == null) ? "has none" : lecturerDepartment.getDepartmentName();

        return "Lecturer Details:\n" +
                "  Name         : " + lecturerName + "\n" +
                "  ID           : " + lecturerId + "\n" +
                "  Degree level    : " + lecturerDegree.name() + "\n" +
                "  Degree Name  : " + degreeName + "\n" +
                "  Wage         : $" + lecturerWage + "\n" +
                "  Lecturer Department : " + deptName + "\n" +
                "  Lecturer Committees : " + strCommittees;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Lecturer other = (Lecturer) obj;
        if (lecturerId != other.lecturerId) return false;
        if (lecturerWage != other.lecturerWage) return false;
        if (lecturerDegree != other.lecturerDegree) return false;
        
        if (!Objects.equals(degreeName, other.degreeName)) return false;
        if (!Objects.equals(lecturerDepartment, other.lecturerDepartment)) return false;
        
        return Objects.equals(this.lecturerCommittees, other.lecturerCommittees);
    }
}