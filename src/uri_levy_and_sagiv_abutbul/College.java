package uri_levy_and_sagiv_abutbul;

import java.io.*;
import java.util.*;

import uri_levy_and_sagiv_abutbul.Comparators.LecturerComparators.*;
import uri_levy_and_sagiv_abutbul.Comparators.DepartmentComparator;
import uri_levy_and_sagiv_abutbul.Comparators.CommitteeComparators.*;
import uri_levy_and_sagiv_abutbul.Comparators.DepartmentComparators.*;
@SuppressWarnings("all")
public class College implements Serializable {
    private String collegeName;
    private Map<String,CollegeStaff> lecturersOfCollege;
    private Map<String,Committee> committeesOfCollege;
    private Map<String,Department> departmentsOfCollege;

    public College(String collegeName) {
        this.collegeName = collegeName;
        lecturersOfCollege = new HashMap<String,CollegeStaff>();
        committeesOfCollege = new HashMap<String,Committee>();
        departmentsOfCollege = new HashMap<String,Department>();
    }

    public String getCollegeName() {
        return collegeName;
    }

    public Map<String,CollegeStaff> getLecturersOfCollege() {
        return Collections.unmodifiableMap(lecturersOfCollege);
    }

    public Map<String,Committee> getCommitteesOfCollege() {
        return Collections.unmodifiableMap(committeesOfCollege);
    }

    public Map<String,Department> getDepartmentsOfCollege() {
        return Collections.unmodifiableMap(departmentsOfCollege);
    }

    public void AddLecturer(Lecturer lecturer) throws CustomException {
        if (lecturer == null) {
            return;
        }
        boolean isLecturerInCollege = lecturersOfCollege.containsKey(lecturer.getLecturerName());
        if (!isLecturerInCollege) {
            lecturersOfCollege.put(lecturer.getLecturerName(), lecturer);
        } else {
            throw new CustomException("Lecturer already exists in this college.");
        }
    }

    public void AddCommittee(Committee committee) throws CustomException {
        if (committee == null) {
            return; 
        }
        if (committee.getHeadOfCommittee() == null) {
            throw new CustomException("The head of committee does not exist in this college.");
        }
        boolean isCommitteeInCollege = committeesOfCollege.containsKey(committee.getCommitteeName());

        if (isCommitteeInCollege) {
            throw new CustomException("Committee already exists in this college.");
        }

        if (!CanBeAHeadOfTheCommittee(committee.getHeadOfCommittee(), committee)) {
            throw new CustomException("The head of committee does not meet the criteria.");
        }
        committeesOfCollege.put(committee.getCommitteeName(), committee);
        committee.getHeadOfCommittee().AddCommittee(committee);
    }

    public boolean CanBeAHeadOfTheCommittee(Lecturer lecturer, Committee committee) {
        if (lecturer == null || committee == null) {
            return false;
        }
        if (lecturer.getLecturerDegree().HeadOfCommitteeRankCheck()) {
            return !committee.IsLecturerInCommittee(lecturer);
        }
        return false;
    }

    public void AddLecturerToCommittee(String committeeName, String lecturerName) throws CustomException {
        CollegeStaff foundStaff = lecturersOfCollege.get(lecturerName);
        Committee foundCommittee = committeesOfCollege.get(committeeName);
        if (foundStaff == null) throw new CustomException("The lecturer does not exist in this college.");
        if (foundCommittee == null) throw new CustomException("The committee does not exist in this college.");
        if (!(foundStaff instanceof Lecturer)) {
            throw new CustomException("The staff member is not a lecturer and cannot be in a committee.");
        }
        Lecturer foundLecturer = (Lecturer)foundStaff;
        if (!foundLecturer.getLecturerDegree().name().equals(foundCommittee.getCommitteeDegreeLevel().name()))
            throw new CustomException("The lecturer degree doesn't match the committee degree level.");
        if (!foundCommittee.AddLecturer(foundLecturer))
            throw new CustomException("The lecturer already exists in this committee or is head of it.");

        foundLecturer.AddCommittee(foundCommittee);
    }

    public void RemoveLecturerFromCommittee(String committeeName, String lecturerName) throws CustomException {
        Committee foundCommittee = committeesOfCollege.get(committeeName);
        if (foundCommittee == null) {
            throw new CustomException("The committee does not exist in this college.");
        }

        CollegeStaff foundStaff = lecturersOfCollege.get(lecturerName);
        if (foundStaff == null) {
            throw new CustomException("The lecturer does not exist in this college.");
        }

        if (!(foundStaff instanceof Lecturer)) {
            throw new CustomException("The staff member is not a lecturer.");
        }

        Lecturer foundLecturer = (Lecturer) foundStaff;

        if (!foundCommittee.IsLecturerInCommittee(foundLecturer)) {
            throw new CustomException("The lecturer does not exist in this committee or he is head of it.");
        }

        foundCommittee.RemoveLecturer(foundLecturer);
    }

    public void AddLecturerToDepartment(String departmentName, String lecturerName) throws CustomException {
        CollegeStaff foundStaff = lecturersOfCollege.get(lecturerName);
        if (foundStaff == null) {
            throw new CustomException("The lecturer does not exist in this college.");
        }

        if (!(foundStaff instanceof Lecturer)) {
            throw new CustomException("The staff member is not a lecturer.");
        }

        Lecturer foundLecturer = (Lecturer) foundStaff;

        Department foundDepartment = departmentsOfCollege.get(departmentName);
        if (foundDepartment == null) {
            throw new CustomException("The department does not exist in this college.");
        }

        if (!foundDepartment.AddLecturer(foundLecturer)) {
            throw new CustomException("The lecturer already exists in this department.");
        }

        foundLecturer.setLecturerDepartment(foundDepartment);
    }

    public void AddDepartment(Department department) throws CustomException {
        if (department == null) return;

        if (departmentsOfCollege.containsKey(department.getDepartmentName())) {
            throw new CustomException("The name of department already exists.");
        }

        if (department.getNumberOfStudents() < 0) {
            throw new CustomException("The number of students isn't valid.");
        }

        departmentsOfCollege.put(department.getDepartmentName(), department);
    }
    
    public double GetAverageWageOfLecturersInCollege() {
        if (lecturersOfCollege.isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (CollegeStaff staff : lecturersOfCollege.values()) {
            if (staff != null) {
                sum += staff.getLecturerWage();
            }
        }
        return sum / lecturersOfCollege.size();
    }

    public double GetAverageWageOfLecturersInSpecificDepartment(String departmentName) throws CustomException {
        Department foundDepartment = departmentsOfCollege.get(departmentName);
        if (foundDepartment == null) {
            throw new CustomException("The department does not exist in this college.");
        }
        return foundDepartment.GetAveregeWageOfLecturers();
    }

    public List<Lecturer> getSortedLecturers(String sortOption) {
        Comparator<Lecturer> cmp;
        
        switch (sortOption) {
            case "1": 
                cmp = new LecturerComparatorByName(); 
                break;
            case "2": 
                cmp = new LecturerComparatorByDegreeLevel(); 
                break;
            case "3": 
                cmp = new LecturerComparatorByWage(); 
                break;
            default:  
                cmp = new LecturerComparatorByName();
        }

        List<Lecturer> sortedList = new ArrayList<>();
        for (CollegeStaff staff : lecturersOfCollege.values()) {
            if (staff instanceof Lecturer) {
                sortedList.add((Lecturer) staff);
            }
        }
        
        sortedList.sort(cmp);
        return sortedList;
    }

    public List<Committee> getSortedCommittees(String sortOption) {
        Comparator<Committee> cmp;
        
        switch (sortOption) {
            case "1":
                cmp = new CommitteeComparatorByName();
                break;
            case "2":
                cmp = new CommitteeComparatorByDegreeLevel();
                break;
            case "3":
                cmp = new CommitteeComparatorByLecturersNumber();
                break;
            default:
                cmp = new CommitteeComparatorByName();
        }

        List<Committee> sortedList = new ArrayList<>(committeesOfCollege.values());
        sortedList.sort(cmp);
        return sortedList;
    }

    public void ReplaceHeadOfCommittee(String committeeName, String lecturerName) throws CustomException {
        CollegeStaff foundStaff = lecturersOfCollege.get(lecturerName);
        Committee committee = committeesOfCollege.get(committeeName);
        
        if (foundStaff == null || committee == null) {
            throw new CustomException("The committee/Lecturer is not in the college.");
        }

        if (!(foundStaff instanceof Lecturer)) {
            throw new CustomException("The staff member is not a lecturer.");
        }

        Lecturer newHead = (Lecturer) foundStaff;
        Lecturer oldHead = committee.getHeadOfCommittee();

        if (newHead.equals(oldHead)) {
            throw new CustomException("The lecturer is already head of this committee.");
        }

        committee.RemoveLecturer(newHead);

        if (!CanBeAHeadOfTheCommittee(newHead, committee)) {
            committee.AddLecturer(newHead);
            throw new CustomException("The lecturer does not meet the criteria.");
        }
        
        newHead.AddCommittee(committee);
        committee.setHeadOfCommittee(newHead);
        
        if (oldHead != null) {
            oldHead.RemoveCommittee(committee);
        }
    }

    public int CompareBetweenHigherLectures(String lecturerName1, String lecturerName2) throws CustomException {
        CollegeStaff foundStaff1 = lecturersOfCollege.get(lecturerName1);
        CollegeStaff foundStaff2 = lecturersOfCollege.get(lecturerName2);
        
        if (foundStaff1 == null || foundStaff2 == null) {
            throw new CustomException("One of the lecturers doesn't exist in this college.");
        }
        
        if (!(foundStaff1 instanceof Lecturer) || !(foundStaff2 instanceof Lecturer)) {
            throw new CustomException("One or more of the staff members are not lecturers.");
        }
        
        Lecturer l1 = (Lecturer) foundStaff1;
        Lecturer l2 = (Lecturer) foundStaff2;
        
        if (l1.getLecturerDegree().getRank() < 3 || l2.getLecturerDegree().getRank() < 3) {
            throw new CustomException("One or more of the lecturers are not doctor/professor.");
        }
        
        LecturerComparatorByEssays compare = new LecturerComparatorByEssays();
        return compare.compare(l1, l2);
    }

    public int CompareEssaysOfDepartments(Department d1,Department d2) {
        DepartmentComparator.ByEssays compare = new DepartmentComparator.ByEssays();
        return compare.compare(d1, d2);
    }

    public int CompareNumLecturersOfDepartments(Department d1,Department d2){
        DepartmentComparator.ByLecturers compare = new DepartmentComparator.ByLecturers();
        return compare.compare(d1, d2);
    }

    public void AddClonedCommittee(String originalName, String newName) throws CustomException {
        Committee originalCommittee = committeesOfCollege.get(originalName);

        if (originalCommittee == null) {
            throw new CustomException("The original committee does not exist.");
        }
        if (committeesOfCollege.containsKey(newName)) {
            throw new CustomException("A committee with the new name already exists.");
        }

        Committee cloneCommittee = new Committee(originalCommittee);
        
        cloneCommittee.setCommitteeName(newName);

        committeesOfCollege.put(newName, cloneCommittee);

        for (Lecturer lecturer : cloneCommittee.getLecturers().values()) {
            if (lecturer != null) {
                lecturer.AddCommittee(cloneCommittee);
            }
        }
    }
}
