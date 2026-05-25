package uri_levy_and_eden_lavi;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Department implements Serializable {
    private String departmentName;
    private int numberOfStudents;
    private Map<String,Lecturer> lecturers;

    public Department(String departmentName, int numberOfStudents) {
        this.departmentName = departmentName;
        this.numberOfStudents = numberOfStudents;
        this.lecturers = new HashMap<String,Lecturer>();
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

    public Map<String,Lecturer> getLecturers() {
        return lecturers;
    }

    public void setLecturers(Map<String,Lecturer> lecturers) {
        this.lecturers = lecturers;
    }

    public boolean AddLecturer(Lecturer lecturer) {
        if (lecturer != null && !IsLecturerInDepartment(lecturer)) {
            Map<String,Lecturer> lecturers = getLecturers();
            lecturers.put(lecturer.getLecturerName(), lecturer);
            setLecturers(lecturers);
            return true;
        }
        return false;
    }

    public boolean IsLecturerInDepartment(Lecturer lecturer) {
        if (lecturer == null) {
            return false;
        }
        return getLecturers().containsKey(lecturer.getLecturerName());
    }
    public double GetAveregeWageOfLecturers() {
        double sum = 0;
        for (String key : getLecturers().keySet()) {
            if (getLecturers().get(key) != null) {
                sum += getLecturers().get(key).getLecturerWage();
            }
        }
        if (getLecturers().size()!=0) {
            return (sum/getLecturers().size());
        }
        return 0;
    }
    public int CountEssaysInDepartment() {
        int count=0;
        for (String key : getLecturers().keySet()) {
            if (getLecturers().get(key) != null && getLecturers().get(key).getLecturerDegree().getRank()>=3){
                count+=((Doctor)getLecturers().get(key)).CountNumberOfEssays();
            }
        }
        return count;
    }
    public int CountNumberLecturer(){
        return getLecturers().size();
    }
    @Override
    public String toString() {
        String strOfLecturers = "";
        if (getLecturers().isEmpty()) {
            strOfLecturers = "has none";
        }
        else {
            for (String key : getLecturers().keySet()) {
                if (getLecturers().get(key)!=null) {
                    strOfLecturers += getLecturers().get(key).getLecturerName() + ",";
                }
            }
        }
        return "Committee Details:\n" +
                "  Name         : " + departmentName + "\n" +
                "  Number of students : " + numberOfStudents + "\n" +
                "  Lecturers in the committee: " + strOfLecturers + "\n";
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Department other = (Department) obj;
        if (departmentName.equals(other.getDepartmentName())) return false;
        if (numberOfStudents == other.getNumberOfStudents()) return false;
        boolean result=true;
        if (this.lecturers.size() != other.getLecturers().size()) {
            return false;
        }
        for (String key : lecturers.keySet()) {
            if (lecturers.get(key)!=null&&!other.IsLecturerInDepartment(lecturers.get(key))) {
                result = false;
            }
        }
        return result;
    }
}

