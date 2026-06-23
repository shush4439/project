package uri_levy_and_sagiv_abutbul;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@SuppressWarnings("all")
public class Department implements Serializable {
    private String departmentName;
    private int numberOfStudents;
    private Map<String, Lecturer> lecturers;

    public Department(String departmentName, int numberOfStudents) {
        this.departmentName = departmentName;
        this.numberOfStudents = numberOfStudents;
        this.lecturers = new HashMap<String, Lecturer>();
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

    public void setNumberOfStudents(int numberOfStudents) {
        this.numberOfStudents = numberOfStudents;
    }

    public Map<String, Lecturer> getLecturers() {
        return Collections.unmodifiableMap(lecturers);
    }

    public void setLecturers(Map<String, Lecturer> lecturers) {
        this.lecturers = lecturers != null ? new HashMap<>(lecturers) : new HashMap<>();
    }

    public boolean AddLecturer(Lecturer lecturer) {
        if (lecturer != null && !IsLecturerInDepartment(lecturer)) {
            this.lecturers.put(lecturer.getLecturerName(), lecturer);
            return true;
        }
        return false;
    }

    public boolean IsLecturerInDepartment(Lecturer lecturer) {
        if (lecturer == null) {
            return false;
        }
        return this.lecturers.containsKey(lecturer.getLecturerName());
    }

    public double GetAveregeWageOfLecturers() {
        if (lecturers.isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (Lecturer lecturer : lecturers.values()) {
            if (lecturer != null) {
                sum += lecturer.getLecturerWage();
            }
        }
        return sum / lecturers.size();
    }

    public int CountEssaysInDepartment() {
        int count = 0;
        for (Lecturer lecturer : lecturers.values()) {
            if (lecturer instanceof Doctor) {
                count += ((Doctor) lecturer).CountNumberOfEssays();
            }
        }
        return count;
    }

    public int CountNumberLecturer() {
        return lecturers.size();
    }

    @Override
    public String toString() {
        StringBuilder strOfLecturers = new StringBuilder();
        if (lecturers.isEmpty()) {
            strOfLecturers.append("has none");
        } else {
            for (Lecturer lecturer : lecturers.values()) {
                if (lecturer != null) {
                    strOfLecturers.append(lecturer.getLecturerName()).append(",");
                }
            }
        }

        return "Department Details:\n" +
                "  Name         : " + departmentName + "\n" +
                "  Number of students : " + numberOfStudents + "\n" +
                "  Lecturers in the department: " + strOfLecturers + "\n";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Department other = (Department) obj;
        
        if (!Objects.equals(this.departmentName, other.departmentName)) return false;
        if (this.numberOfStudents != other.numberOfStudents) return false;
        
        return Objects.equals(this.lecturers, other.lecturers);
    }
}