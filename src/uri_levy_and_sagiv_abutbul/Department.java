package uri_levy_and_sagiv_abutbul;

import uri_levy_and_sagiv_abutbul.Interfaces.DepartmentMember;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@SuppressWarnings("all")
public class Department implements Serializable {
    private String departmentName;
    private int numberOfStudents;
    private Map<String, DepartmentMember> DepartmentMembers;

    public Department(String departmentName, int numberOfStudents) {
        this.departmentName = departmentName;
        this.numberOfStudents = numberOfStudents;
        this.DepartmentMembers = new HashMap<String, DepartmentMember>();
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public int getNumberOfStudents() {
        return numberOfStudents;
    }

    public void setNotebookStudents(int numberOfStudents) {
        this.numberOfStudents = numberOfStudents;
    }

    public Map<String, DepartmentMember> getLecturers() {
        return Collections.unmodifiableMap(this.DepartmentMembers);
    }

    public void setLecturers(Map<String, DepartmentMember> departmentMembers) {
        this.DepartmentMembers = departmentMembers != null ? new HashMap<>(departmentMembers) : new HashMap<>();
    }

    public boolean AddLecturer(DepartmentMember member) {
        if (member != null && !IsLecturerInDepartment(member)) {
            this.DepartmentMembers.put(member.getMemberName(), member);
            return true;
        }
        return false;
    }

    public boolean IsLecturerInDepartment(DepartmentMember member) {
        if (member == null) {
            return false;
        }
        return this.DepartmentMembers.containsKey(member.getMemberName());
    }

    public double GetAveregeWageOfLecturers() {
        if (this.DepartmentMembers.isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (DepartmentMember member : this.DepartmentMembers.values()) {
            if (member != null) {
                sum += member.getLecturerWage();
            }
        }
        return sum / this.DepartmentMembers.size();
    }

    public int CountEssaysInDepartment() {
        int count = 0;
        for (DepartmentMember member : this.DepartmentMembers.values()) {
            if (member != null) {
                count += member.CountNumberOfEssays();
            }
        }
        return count;
    }

    public int CountNumberLecturer() {
        return this.DepartmentMembers.size();
    }

    @Override
    public String toString() {
        StringBuilder strOfLecturers = new StringBuilder();
        if (this.DepartmentMembers.isEmpty()) {
            strOfLecturers.append("has none");
        } else {
            for (DepartmentMember member : this.DepartmentMembers.values()) {
                if (member != null) {
                    strOfLecturers.append(member.getMemberName()).append(",");
                }
            }
        }

        return "Department Details:\n" +
                "  Name         : " + departmentName + "\n" +
                "  Number of students : " + numberOfStudents + "\n" +
                "  Members in the department: " + strOfLecturers + "\n";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Department other = (Department) obj;

        if (!Objects.equals(this.departmentName, other.departmentName)) return false;
        if (this.numberOfStudents != other.numberOfStudents) return false;

        return Objects.equals(this.DepartmentMembers, other.DepartmentMembers);
    }
}