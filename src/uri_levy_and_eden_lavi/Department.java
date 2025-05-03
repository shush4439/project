package uri_levy_and_eden_lavi;

public class Department {
    private String departmentName;
    private int numberOfStudents;
    private Lecturer[] lecturers;
    private int PlaceToInsertLecturer = 0;

    public Department(String departmentName, int numberOfStudents) {
        this.departmentName = departmentName;
        this.numberOfStudents = numberOfStudents;
        this.lecturers = new Lecturer[10];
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

    public Lecturer[] getLecturers() {
        return lecturers;
    }

    public void setLecturers(Lecturer[] lecturers) {
        this.lecturers = lecturers;
    }

    public boolean AddLecturer(Lecturer lecturer) {
        if (lecturer != null && !IsLecturerInDepartment(lecturer)) {
            setLecturers(College.AddLecturerToArr(getLecturers(), lecturer, PlaceToInsertLecturer++));
            return true;
        }
        return false;
    }

    public boolean IsLecturerInDepartment(Lecturer lecturer) {
        for (int i = 0; i < getLecturers().length; i++) {
            if (getLecturers()[i] != null && getLecturers()[i].getLecturerName().equals(lecturer.getLecturerName())) {
                return true;
            }
        }
        return false;
    }
    public double GetAveregeWageOfLecturers() {
        double sum = 0;
        for (int i = 0; i < getLecturers().length; i++) {
            if (getLecturers()[i] != null) {
                sum += getLecturers()[i].getLecturerWage();
            }
        }
        if (PlaceToInsertLecturer!=0) {
            return (sum/PlaceToInsertLecturer);
        }
        return 0;
    }
}

