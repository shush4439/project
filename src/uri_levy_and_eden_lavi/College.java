package uri_levy_and_eden_lavi;

import java.io.*;
import java.util.*;
public class College implements Serializable {
    private String collegeName;
    private Map<String,Lecturer> lecturersOfCollege;
    private Map<String,Committee> committeesOfCollege;
    private Map<String,Department> departmentsOfCollege;

    public College(String collegeName) {
        this.collegeName = collegeName;
        lecturersOfCollege = new HashMap<String,Lecturer>();
        committeesOfCollege = new HashMap<String,Committee>();
        departmentsOfCollege = new HashMap<String,Department>();
        }

    public String getCollegeName() {
        return collegeName;
    }

    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }

    public Map<String,Lecturer> getLecturersOfCollege() {
        return lecturersOfCollege;
    }

    public void setLecturersOfCollege(Map<String,Lecturer> lecturersOfCollege) {
        this.lecturersOfCollege = lecturersOfCollege;
    }

    public Map<String,Committee> getCommitteesOfCollege() {
        return committeesOfCollege;
    }

    public void setCommitteesOfCollege(Map<String,Committee> committeesOfCollege) {
        this.committeesOfCollege = committeesOfCollege;
    }

    public Map<String,Department> getDepartmentsOfCollege() {
        return departmentsOfCollege;
    }

    public void setDepartmentsOfCollege(Map<String,Department> departmentsOfCollege) {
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
            Set<String> essays = new HashSet<>();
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
        boolean isLecturerInCollege=getLecturersOfCollege().containsKey(lecturer.getLecturerName());
        if (lecturer != null && !isLecturerInCollege) {
            Map<String,Lecturer> lecturers= getLecturersOfCollege();
            lecturers.put(lecturer.getLecturerName(),lecturer);
            setLecturersOfCollege(lecturers);
        } else if (isLecturerInCollege) {
            throw new CustomException("Lecturer already exists in this college.");
        }
    }

    public void AddCommittee(Committee committee) throws CustomException {
        if (committee != null && committee.getHeadOfCommittee() != null) {
            boolean isCommitteeInCollege=getCommitteesOfCollege().containsKey(committee.getCommitteeName());
            if (!isCommitteeInCollege&& CanBeAHeadOfTheCommittee(committee.getHeadOfCommittee(), committee)) {
                Map<String,Committee> committees= getCommitteesOfCollege();
                committees.put(committee.getCommitteeName(),committee);
                setCommitteesOfCollege(committees);
                committee.getHeadOfCommittee().AddCommittee(committee);
            } else if (isCommitteeInCollege) {
                throw new CustomException("Committee already exists in this college.");
            } else {
                throw new CustomException("The head of committee does not meet the criteria.");
            }
        } else if (committee.getHeadOfCommittee() == null) {
            throw new CustomException("The head of committee does not exist in this college.");
        }
    }
    public boolean CanBeAHeadOfTheCommittee(Lecturer lecturer, Committee committee) {
        if (lecturer.getLecturerDegree().HeadOfCommitteeRankCheck()) {
            return !committee.getLecturers().containsKey(lecturer.getLecturerName());
        }
        return false;
    }

    public void AddLecturerToCommittee(String committeeName, String lecturerName) throws CustomException {
        Lecturer foundLecturer = getLecturersOfCollege().get(lecturerName);
        if (foundLecturer != null) {
                if (getCommitteesOfCollege().get(committeeName) != null) {
                    if (foundLecturer.getLecturerDegree().name().equals(getCommitteesOfCollege().get(committeeName).getCommitteeDegreeLevel().name())) {
                        if (getCommitteesOfCollege().get(committeeName).AddLecturer(foundLecturer)) {
                            foundLecturer.AddCommittee(getCommitteesOfCollege().get(committeeName));
                            //setCommitteesOfCollege(getCommitteesOfCollege());
                        } else {
                            throw new CustomException("The lecturer already exists in this committee or is head of it.");
                        }
                    }
                    else {
                        throw new CustomException("The lecturer degree doesn't match the committee degree level.");
                    }
                }
                else {
                    throw new CustomException("The committee does not exist in this college.");
                }
        } else {
            throw new CustomException("The lecturer does not exist in this college.");
        }
    }

    public void RemoveLecturerFromCommittee(String committeeName, String lecturerName) throws CustomException {
            Lecturer lecturer=null;
            if (getCommitteesOfCollege().get(committeeName) != null) {
                lecturer = getLecturersOfCollege().get(lecturerName);
                if (lecturer != null) {
                    if (getCommitteesOfCollege().get(committeeName).IsLecturerInCommittee(lecturer)) {
                        //lecturer.RemoveCommittee(getCommitteesOfCollege().get(i));
                        getCommitteesOfCollege().get(committeeName).RemoveLecturer(lecturer);
                    } else {
                        throw new CustomException("The lecturer does not exist in this committee or he is head of it.");
                    }
                } else {
                    throw new CustomException("The lecturer does not exist in this college.");
                }
            }
        if (lecturer==null) {
            throw new CustomException("The committee does not exist in this college.");
        }
    }
    public void AddLecturerToDepartment(String DepartmentName, String lecturerName) throws CustomException {
        Lecturer foundLecturer = getLecturersOfCollege().get(lecturerName);
        if (foundLecturer != null) {
                if (getDepartmentsOfCollege().containsKey(DepartmentName)) {
                    if (getDepartmentsOfCollege().get(DepartmentName).AddLecturer(foundLecturer)) {
                        //setCommitteesOfCollege(getCommitteesOfCollege());
                        foundLecturer.setLecturerDepartment(getDepartmentsOfCollege().get(DepartmentName));
                    } else {
                        throw new CustomException("The lecturer already exists in this department.");
                    }
                }
                else {
                    throw new CustomException("The department does not exist in this college.");
                }
        } else {
            throw new CustomException("The lecturer does not exist in this college.");
        }
    }

    public void AddDepartment(Department department) throws CustomException {
        if (department != null && !getDepartmentsOfCollege().containsKey(department.getDepartmentName())) {
            if (department.getNumberOfStudents() >= 0) {
                Map<String,Department> departments=getDepartmentsOfCollege();
                departments.put(department.getDepartmentName(),department);
                setDepartmentsOfCollege(departments);
            } else {
                throw new CustomException("The number of students isn't valid.");
            }
        } else if (department!=null&&getDepartmentsOfCollege().containsKey(department.getDepartmentName())) {
            throw new CustomException("The name of department already exists.");
        }
    }
    public double GetAverageWageOfLecturersInCollege() {
        double sum = 0;
        for (String key : getLecturersOfCollege().keySet()) {
            if (getLecturersOfCollege().get(key)!=null) {
                sum+=getLecturersOfCollege().get(key).getLecturerWage();
            }
        }
        if (!getLecturersOfCollege().isEmpty()) {
            return (sum / getLecturersOfCollege().size());
        }
        return sum;
    }
    public double GetAverageWageOfLecturersInSpecificDepartment(String DepartmentName) throws CustomException {
        if(getDepartmentsOfCollege().containsKey(DepartmentName)) {
            return getDepartmentsOfCollege().get(DepartmentName).GetAveregeWageOfLecturers();
        }
        throw new CustomException("The department does not exist in this college.");
    }

    public void PrintAllLecturers() {
        Scanner sc=new Scanner(System.in);
        System.out.println("how do you want to sort it (1-Name,2-DegreeLevel,3-Wage): ");
        String sortOption = sc.nextLine();
        System.out.println("////////////////////////////////////////////////////");
        System.out.println("The details of the Lecturers in the college:");
        System.out.println();
        if (getLecturersOfCollege().isEmpty()) {
            System.out.println("No lecturers in this college.");
        } else {

            Comparator<Lecturer> cmp;

            switch (sortOption) {
                case "1":

                    cmp = new CompareLecturersByName();
                    break;

                case "2":
                    cmp = new CompareLecturersByDegreeLevel();
                    break;

                case "3":
                    cmp = new CompareLecturersByWage();
                    break;

                default:
                    cmp = new CompareLecturersByName();
            }

            Set<Lecturer> sortedSet = new TreeSet<>(cmp);

            sortedSet.addAll(
                    getLecturersOfCollege().values()
            );

            Iterator<Lecturer> iterator =
                    sortedSet.iterator();

            while (iterator.hasNext()) {
                System.out.println(iterator.next());
                System.out.println();
            }
        }
        System.out.println("////////////////////////////////////////////////////");
    }

    public void PrintAllCommittees() {
        Scanner sc=new Scanner(System.in);
        System.out.println("how do you want to sort it (1-Name,2-DegreeLevel,3-Number of lecturers): ");
        String sortOption = sc.nextLine();
        Comparator<Committee> cmp;
        switch (sortOption) {
            case "1":
                cmp=new CompareCommitteeByCommitteeName();
                break;
            case "2":
                cmp=new CompareCommitteeByCommitteeDegreeLevel();
                break;
            case "3":
                cmp=new CompareCommitteeByLecturersNumber();
                break;
            default:
                cmp=new CompareCommitteeByCommitteeName();
        }
        Set<Committee> sortedSet = new TreeSet<>(cmp);
        sortedSet.addAll(getCommitteesOfCollege().values());
        System.out.println("////////////////////////////////////////////////////");
        System.out.println("The details of the Committees in the college:");
        System.out.println();
        if (getCommitteesOfCollege().isEmpty()) {
            System.out.println("No committees in this college.");
        } else {
            Iterator<Committee> iterator = sortedSet.iterator();
            while (iterator.hasNext()) {
                Committee committee = iterator.next();
                if (committee!= null) {
                    System.out.println(committee);
                    System.out.println();
                }
            }
        }
        System.out.println("////////////////////////////////////////////////////");
    }

    public void ReplaceHeadOfCommittee(String committeeName, String lecturerName) throws CustomException {
        Lecturer lecturer = getLecturersOfCollege().get(lecturerName);
        Committee committee = getCommitteesOfCollege().get(committeeName);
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
    public int CompareBetweenHigherLectures(String lecturerName1, String lecturerName2) throws CustomException {
        Lecturer l1 = getLecturersOfCollege().get(lecturerName1);
        Lecturer l2 = getLecturersOfCollege().get(lecturerName2);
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
        Department d1 = getDepartmentsOfCollege().get(departmentName1);
        Department d2 = getDepartmentsOfCollege().get(departmentName2);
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
        Committee committee= getCommitteesOfCollege().get(committeeName);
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
class CompareLecturersByName implements Comparator<Lecturer>{
    public int compare(Lecturer l1, Lecturer l2) {
        return l1.getLecturerName().compareTo(l2.getLecturerName());
    }
}
class CompareLecturersByDegreeLevel implements Comparator<Lecturer>{
    public int compare(Lecturer l1, Lecturer l2) {
        int cmp=l1.getLecturerDegree().getRank()-(l2.getLecturerDegree().getRank());
        if (cmp!=0){
            return cmp;
        }
        return 1;
    }
}
class CompareLecturersByWage implements Comparator<Lecturer>{
    public int compare(Lecturer l1, Lecturer l2) {
        boolean cmp =l1.getLecturerWage()>=l2.getLecturerWage();
        if (cmp){
            return 1;
        }
        return -1;
    }
}
class CompareCommitteeByLecturersNumber implements Comparator<Committee>{
    public int compare(Committee c1, Committee c2) {
        int cmp=c1.getLecturers().size()-c2.getLecturers().size();
        if (cmp!=0){
            return cmp;
        }
        return 1;
    }
}
class CompareCommitteeByCommitteeName implements Comparator<Committee>{
    public int compare(Committee c1, Committee c2) {
        return c1.getCommitteeName().compareTo(c2.getCommitteeName());
    }
}
class CompareCommitteeByCommitteeDegreeLevel implements Comparator<Committee>{
    public int compare(Committee c1, Committee c2) {
        int cmp=c1.getCommitteeDegreeLevel().getRank()-(c2.getCommitteeDegreeLevel().getRank());
        if (cmp!=0){
            return cmp;
        }
        return 1;
    }
}
