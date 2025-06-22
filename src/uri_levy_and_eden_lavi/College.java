package uri_levy_and_eden_lavi;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class College implements Serializable {
    private String collegeName;
    private ArrayList<Lecturer> lecturersOfCollege;
    private ArrayList<Committee> committeesOfCollege;
    private ArrayList<Department> departmentsOfCollege;

    public College(String collegeName) {
        this.collegeName = collegeName;
        lecturersOfCollege = new ArrayList<Lecturer>();
        committeesOfCollege = new ArrayList<Committee>();
        departmentsOfCollege = new ArrayList<Department>();
    }

    public String getCollegeName() {
        return collegeName;
    }

    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }

    public ArrayList<Lecturer> getLecturersOfCollege() {
        return lecturersOfCollege;
    }

    public void setLecturersOfCollege(ArrayList<Lecturer> lecturersOfCollege) {
        this.lecturersOfCollege = lecturersOfCollege;
    }

    public ArrayList<Committee> getCommitteesOfCollege() {
        return committeesOfCollege;
    }

    public void setCommitteesOfCollege(ArrayList<Committee> committeesOfCollege) {
        this.committeesOfCollege = committeesOfCollege;
    }

    public ArrayList<Department> getDepartmentsOfCollege() {
        return departmentsOfCollege;
    }

    public void setDepartmentsOfCollege(ArrayList<Department> departmentsOfCollege) {
        this.departmentsOfCollege = departmentsOfCollege;
    }
    public static College GetCollege(String collegeName) {
        File folder = new File("src/uri_levy_and_eden_lavi/College_Files");
        File file = new File(folder,collegeName);
        if (file.exists()) {
            try {
                FileInputStream fis = new FileInputStream(file);
                ObjectInputStream ois = new ObjectInputStream(fis);
                return (College) ois.readObject();
            }
            catch (Exception e){
               System.out.println("Error not found");
            }
        }
        College college = new College(collegeName);
        return college;
    }
    public void CreateLecturer(String lecturerName, int lectuereId, DegreeLevel degreeLevel, String degreeName, double wage) throws CustomException {
        Scanner scanner = new Scanner(System.in);
        Lecturer lecturer = null;
        if (degreeLevel.name().equals("DOCTOR") || degreeLevel.name().equals("PROFESSOR")) {
            System.out.print("Enter number of essays : ");
            int numberOfEssays = scanner.nextInt();
            scanner.nextLine();
            ArrayList<String> essays = new ArrayList<>();
            for (int i = 0; i < numberOfEssays; i++) {
                System.out.print("Enter name of essay : ");
                String essay = scanner.nextLine();
                essays.add(essay);
            }
            if (degreeLevel.name().equals("PROFESSOR")) {
                System.out.print("Enter the name of the college that gave the degree : ");
                String collegeName = scanner.nextLine();
                lecturer = new Professor(lecturerName, lectuereId, degreeLevel, degreeName, wage, essays, collegeName);
            } else {
                lecturer = new Doctor(lecturerName, lectuereId, degreeLevel, degreeName, wage, essays);
            }
        } else {
            lecturer = new Lecturer(lecturerName, lectuereId, degreeLevel, degreeName, wage);
        }
        try {
            AddLecturer(lecturer);
        } catch (Exception e) {
            throw new CustomException(e.getMessage());
        }
    }

    public void AddLecturer(Lecturer lecturer) throws CustomException {
        if (lecturer != null && !IsLectureInCollege(lecturer)) {
            ArrayList<Lecturer> lecturers= getLecturersOfCollege();
            lecturers.add(lecturer);
            setLecturersOfCollege(lecturers);
        } else if (IsLectureInCollege(lecturer)) {
            throw new CustomException("Lecturer already exists in this college.");
        }
    }

    public void AddCommittee(Committee committee) throws CustomException {
        if (committee != null && committee.getHeadOfCommittee() != null) {
            if (!IsCommitteeInCollege(committee) && CanBeAHeadOfTheCommittee(committee.getHeadOfCommittee(), committee)) {
                ArrayList<Committee> committees= getCommitteesOfCollege();
                committees.add(committee);
                setCommitteesOfCollege(committees);
                committee.getHeadOfCommittee().AddCommittee(committee);
            } else if (IsCommitteeInCollege(committee)) {
                throw new CustomException("Committee already exists in this college.");
            } else {
                throw new CustomException("The head of committee does not meet the criteria.");
            }
        } else if (committee.getHeadOfCommittee() == null) {
            throw new CustomException("The head of committee does not exist in this college.");
        }
    }

    public boolean IsLectureInCollege(Lecturer lecturer) {
        if (lecturer == null) {
            return false;
        }
        return getLecturersOfCollege().contains(lecturer);
    }

    public boolean IsCommitteeInCollege(Committee committee) {
        return  getCommitteesOfCollege().contains(committee);
    }

    public boolean CanBeAHeadOfTheCommittee(Lecturer lecturer, Committee committee) {
        if (lecturer.getLecturerDegree().HeadOfCommitteeRankCheck()) {
            return !committee.getLecturers().contains(lecturer);
        }
        return false;
    }

    public void AddLecturerToCommittee(String committeeName, String lecturerName) throws CustomException {
        Lecturer foundLecturer = GetLecturerFromLecturerName(lecturerName);
        boolean found = false;
        if (foundLecturer != null) {
            for (int i = 0; i < getCommitteesOfCollege().size(); i++) {
                if (getCommitteesOfCollege().get(i) != null && getCommitteesOfCollege().get(i).getCommitteeName().equals(committeeName)) {
                    found = true;
                    if (foundLecturer.getLecturerDegree().name().equals(getCommitteesOfCollege().get(i).getCommitteeDegreeLevel().name())) {
                        if (getCommitteesOfCollege().get(i).AddLecturer(foundLecturer)) {
                            foundLecturer.AddCommittee(getCommitteesOfCollege().get(i));
                            //setCommitteesOfCollege(getCommitteesOfCollege());
                        } else {
                            throw new CustomException("The lecturer already exists in this committee or is head of it.");
                        }
                    }
                    else {
                        throw new CustomException("The lecturer degree doesn't match the committee degree level.");
                    }
                }
            }
            if (!found) {
                throw new CustomException("The committee does not exist in this college.");
            }
        } else {
            throw new CustomException("The lecturer does not exist in this college.");
        }
    }

    public void RemoveLecturerFromCommittee(String committeeName, String lecturerName) throws CustomException {
        boolean found = false;
        for (int i = 0; i < getCommitteesOfCollege().size(); i++) {
            if (getCommitteesOfCollege().get(i) != null && getCommitteesOfCollege().get(i).getCommitteeName().equals(committeeName)) {
                Lecturer lecturer = GetLecturerFromLecturerName(lecturerName);
                found = true;
                if (lecturer != null) {
                    if (getCommitteesOfCollege().get(i).IsLecturerInCommittee(lecturer) && !getCommitteesOfCollege().get(i).getHeadOfCommittee().equals(lecturer)) {
                        //lecturer.RemoveCommittee(getCommitteesOfCollege().get(i));
                        getCommitteesOfCollege().get(i).RemoveLecturer(GetLecturerFromLecturerName(lecturerName));
                    } else {
                        throw new CustomException("The lecturer does not exist in this committee or he is head of it.");
                    }
                } else {
                    throw new CustomException("The lecturer does not exist in this college.");
                }
            }
        }
        if (!found) {
            throw new CustomException("The committee does not exist in this college.");
        }
    }

    public Lecturer GetLecturerFromLecturerName(String lecturerName) {
        for (int i = 0; i < getLecturersOfCollege().size(); i++) {
            if (getLecturersOfCollege().get(i) != null && getLecturersOfCollege().get(i).getLecturerName().equals(lecturerName)) {
                return getLecturersOfCollege().get(i);
            }
        }
        return null;
    }

    public void AddLecturerToDepartment(String DepartmentName, String lecturerName) throws CustomException {
        Lecturer foundLecturer = GetLecturerFromLecturerName(lecturerName);
        boolean found = false;
        if (foundLecturer != null) {
            for (int i = 0; i < getDepartmentsOfCollege().size(); i++) {
                if (getDepartmentsOfCollege().get(i) != null && getDepartmentsOfCollege().get(i).getDepartmentName().equals(DepartmentName)) {
                    found = true;
                    if (getDepartmentsOfCollege().get(i).AddLecturer(foundLecturer)) {
                        //setCommitteesOfCollege(getCommitteesOfCollege());
                        foundLecturer.setLecturerDepartment(getDepartmentsOfCollege().get(i));
                    } else {
                        throw new CustomException("The lecturer already exists in this department.");
                    }
                }
            }
            if (!found) {
                throw new CustomException("The department does not exist in this college.");
            }
        } else {
            throw new CustomException("The lecturer does not exist in this college.");
        }
    }

    public void AddDepartment(Department department) throws CustomException {
        if (department != null && !IsDepartmentInCollege(department)) {
            if (department.getNumberOfStudents() >= 0) {
                ArrayList<Department> departments=getDepartmentsOfCollege();
                departments.add(department);
                setDepartmentsOfCollege(departments);
            } else {
                throw new CustomException("The number of students isn't valid.");
            }
        } else if (IsDepartmentInCollege(department)) {
            throw new CustomException("The name of department already exists.");
        }
    }

    public boolean IsDepartmentInCollege(Department department) {
        if (department == null) {
            return false;
        }
        return getDepartmentsOfCollege().contains(department);
    }

    public double GetAverageWageOfLecturersInCollege() {
        double sum = 0;
        for (int i = 0; i < getLecturersOfCollege().size(); i++) {
            if (getLecturersOfCollege().get(i) != null) {
                sum += getLecturersOfCollege().get(i).getLecturerWage();
            }
        }
        if (!getLecturersOfCollege().isEmpty()) {
            return (sum / getLecturersOfCollege().size());
        }
        return 0;
    }

    public double GetAverageWageOfLecturersInSpecificDepartment(String DepartmentName) throws CustomException {
        for (int i = 0; i < getDepartmentsOfCollege().size(); i++) {
            if (getDepartmentsOfCollege().get(i) != null && getDepartmentsOfCollege().get(i).getDepartmentName().equals(DepartmentName)) {
                return getDepartmentsOfCollege().get(i).GetAveregeWageOfLecturers();
            }
        }
        throw new CustomException("The department does not exist in this college.");
    }

    public void PrintAllLecturers() {
        System.out.println("////////////////////////////////////////////////////");
        System.out.println("The details of the Lecturers in the college:");
        System.out.println();
        if (getLecturersOfCollege().isEmpty()) {
            System.out.println("No lecturers in this college.");
        } else {
            for (int i = 0; i < getLecturersOfCollege().size(); i++) {
                if (getLecturersOfCollege().get(i) != null) {
                    System.out.println(getLecturersOfCollege().get(i));
                    System.out.println();
                }
            }
        }
        System.out.println("////////////////////////////////////////////////////");
    }

    public void PrintAllCommittees() {
        System.out.println("////////////////////////////////////////////////////");
        System.out.println("The details of the Committees in the college:");
        System.out.println();
        if (getCommitteesOfCollege().isEmpty()) {
            System.out.println("No committees in this college.");
        } else {
            for (int i = 0; i < getCommitteesOfCollege().size(); i++) {
                if (getCommitteesOfCollege().get(i) != null) {
                    System.out.println(getCommitteesOfCollege().get(i));
                    System.out.println();
                }
            }
        }
        System.out.println("////////////////////////////////////////////////////");
    }

    public void ReplaceHeadOfCommittee(String committeeName, String lecturerName) throws CustomException {
        Lecturer lecturer = GetLecturerByLecturerName(lecturerName);
        Committee committee = GetCommitteeFromName(committeeName);
        try {
            if (!lecturer.equals(committee.getHeadOfCommittee())) {
                committee.RemoveLecturer(lecturer);
                if (CanBeAHeadOfTheCommittee(lecturer, committee)) {
                    lecturer.AddCommittee(committee);
                    committee.getHeadOfCommittee().RemoveCommittee(committee);
                    committee.setHeadOfCommittee(lecturer);
                } else {
                    throw new CustomException("The lecturer does not meet the criteria.");
                }
            } else {
                throw new CustomException("The lecturer is already head of this committee.");
            }
        } catch (NullPointerException e) {
            throw new CustomException("The committee/Lecturer is not in the college.");
        }
    }

    public Lecturer GetLecturerByLecturerName(String name) {
        Lecturer lecturer = null;
        for (int i = 0; i < getLecturersOfCollege().size(); i++) {
            if (getLecturersOfCollege().get(i) != null && getLecturersOfCollege().get(i).getLecturerName().equals(name)) {
                lecturer = getLecturersOfCollege().get(i);
            }
        }
        return lecturer;
    }

    public Department GetDepartmentByName(String name) {
        Department department = null;
        for (int i = 0; i < getDepartmentsOfCollege().size(); i++) {
            if (getDepartmentsOfCollege().get(i) != null && getDepartmentsOfCollege().get(i).getDepartmentName().equals(name)) {
                department = getDepartmentsOfCollege().get(i);
            }
        }
        return department;
    }

    public Committee GetCommitteeFromName(String committeeName) {
        for (int i = 0; i < getCommitteesOfCollege().size(); i++) {
            if (getCommitteesOfCollege().get(i) != null && getCommitteesOfCollege().get(i).getCommitteeName().equals(committeeName)) {
                return getCommitteesOfCollege().get(i);
            }
        }
        return null;
    }

    public int CompareBetweenHigherLectures(String lecturerName1, String lecturerName2) throws CustomException {
        Lecturer l1 = GetLecturerFromLecturerName(lecturerName1);
        Lecturer l2 = GetLecturerFromLecturerName(lecturerName2);
        try {
            if (l1.getLecturerDegree().getRank() >= 3 && l2.getLecturerDegree().getRank() >= 3) {
                LecturerEssaysCompare compare = new LecturerEssaysCompare();
                return compare.compare(l1, l2);
            } else {
                throw new CustomException("One or more of the lecturers are not doctor/professor.");
            }
        } catch (NullPointerException e) {
            throw new CustomException("One of the lecturers doesn't exist in this college.");
        }
    }

    public String CompareBetweenDepartments(String departmentName1, String departmentName2) throws CustomException {
        Department d1 = GetDepartmentByName(departmentName1);
        Department d2 = GetDepartmentByName(departmentName2);
        String str = "";
        if (d1!=null && d2!=null) {
            switch (CompareEssaysOfDepartments(d1, d2)) {
                case 1:
                    str += "The first department has more essays then the second department and ";
                    break;
                case 0:
                    str += "Equal number of essays and ";
                    break;
                case (-1):
                    str += "The second department has more essays then the first department and ";
                    break;
            }
            str += "\n";
            switch (CompareNumLecturersOfDepartments(d1, d2)) {
                case 1:
                    str += "the first department has more lecturers then the second department.";
                    break;
                case 0:
                    str += "equal number of lecturers.";
                    break;
                case (-1):
                    str += "the second department has more lecturers then the first department.";
                    break;
            }
            return str;
        }
        throw new CustomException("One of the departments doesn't exist in this college.");
    }
    public int CompareEssaysOfDepartments(Department d1,Department d2) {
        DepartmentCompareByEssays compare=new DepartmentCompareByEssays();
        return compare.compare(d1, d2);
    }
    public int CompareNumLecturersOfDepartments(Department d1,Department d2){
        DepartmentCompareByLecturers compare=new DepartmentCompareByLecturers();
        return compare.compare(d1, d2);
    }
    public void CloneCommittee(String committeeName) throws CustomException {
        Committee committee=GetCommitteeFromName(committeeName);
        if (committee!=null){
            Committee cloneCommittee = new Committee(committee);
            try{
                AddCommittee(cloneCommittee);
                for (int i=0;i<cloneCommittee.getLecturers().size();i++){
                    if (cloneCommittee.getLecturers().get(i)!=null) {
                        cloneCommittee.getLecturers().get(i).AddCommittee(cloneCommittee);
                    }
                }
            }
            catch (CustomException e){
                throw new CustomException(e.getMessage());
            }
        }
        else {
            throw new CustomException("Committee doesn't exist.");
        }
    }
}
