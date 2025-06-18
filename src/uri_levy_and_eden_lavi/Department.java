package uri_levy_and_eden_lavi;

import java.io.Serializable;
import java.util.ArrayList;

public class Department implements Serializable {
    private String departmentName;
    private int numberOfStudents;
    private ArrayList<Lecturer> lecturers;

    public Department(String departmentName, int numberOfStudents) {
        this.departmentName = departmentName;
        this.numberOfStudents = numberOfStudents;
        this.lecturers = new ArrayList<Lecturer>();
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

    public ArrayList<Lecturer> getLecturers() {
        return lecturers;
    }

    public void setLecturers(ArrayList<Lecturer> lecturers) {
        this.lecturers = lecturers;
    }

    public boolean AddLecturer(Lecturer lecturer) {
        if (lecturer != null && !IsLecturerInDepartment(lecturer)) {
            ArrayList<Lecturer> lecturers = getLecturers();
            lecturers.add(lecturer);
            setLecturers(lecturers);
            return true;
        }
        return false;
    }

    public boolean IsLecturerInDepartment(Lecturer lecturer) {
        if (lecturer == null) {
            return false;
        }
        return getLecturers().contains(lecturer);
    }
    public double GetAveregeWageOfLecturers() {
        double sum = 0;
        for (int i = 0; i < getLecturers().size(); i++) {
            if (getLecturers().get(i) != null) {
                sum += getLecturers().get(i).getLecturerWage();
            }
        }
        if (getLecturers().size()!=0) {
            return (sum/getLecturers().size());
        }
        return 0;
    }
    public int CountEssaysInDepartment() {
        int count=0;
        for (int i = 0; i < getLecturers().size(); i++) {
            if (getLecturers().get(i) != null && getLecturers().get(i).getLecturerDegree().getRank()>=3){
                count+=((Doctor)getLecturers().get(i)).CountNumberOfEssays();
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
        if (getLecturers().size()==0) {
            strOfLecturers = "has none";
        }
        else {
            for ( int i=0;i<getLecturers().size();i++) {
                if (getLecturers().get(i)!=null) {
                    strOfLecturers += getLecturers().get(i).getLecturerName() + ",";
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
        for (int i = 0; i < lecturers.size(); i++) {
            if (lecturers.get(i)!=null&&!other.IsLecturerInDepartment(lecturers.get(i))) {
                result = false;
            }
        }
        return result;
    }
}

