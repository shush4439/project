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
    public int CountEssaysInDepartment() {
        int count=0;
        for (int i = 0; i < getLecturers().length; i++) {
            if (getLecturers()[i] != null && getLecturers()[i].getLecturerDegree().getRank()>=3){
                count+=((Doctor)getLecturers()[i]).CountNumberOfEsaays();
            }
        }
        return count;
    }
    public int CountNumberLecturer(){
        int count=0;
        for (int i = 0; i < getLecturers().length; i++) {
            if (getLecturers()[i] != null){
                count++;
            }
        }
        return count;
    }
    @Override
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
        if (this.lecturers.length != other.getLecturers().length) {
            return false;
        }
        for (int i = 0; i < lecturers.length; i++) {
            if (lecturers[i]!=null&&!other.IsLecturerInDepartment(lecturers[i])) {
                result = false;
            }
        }
        return result;
    }
}

