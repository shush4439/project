package uri_levy_and_sagiv_abutbul;

import java.io.*;
import java.util.*;

import uri_levy_and_sagiv_abutbul.Comparators.LecturerComparators.*;
import uri_levy_and_sagiv_abutbul.Comparators.CommitteeComparators.*;
import uri_levy_and_sagiv_abutbul.Comparators.DepartmentComparators.*;
import uri_levy_and_sagiv_abutbul.Interfaces.CollegeStaff;
import uri_levy_and_sagiv_abutbul.Interfaces.CommitteeMember;
import uri_levy_and_sagiv_abutbul.Interfaces.DepartmentMember;

@SuppressWarnings("all")
public class College implements Serializable {
    private String collegeName;
    private Map<String, CollegeStaff> lecturersOfCollege;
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
        if (committee.HeadOfCommitteeRankCheck(lecturer)) {
            return !committee.IsMemeberInCommittee(lecturer);
        }
        return false;
    }

    public void AddMemberToCommittee(String committeeName, String lecturerName) throws CustomException {
        CommitteeMember foundMember= (CommitteeMember) lecturersOfCollege.get(lecturerName);
        Committee foundCommittee = committeesOfCollege.get(committeeName);
        if (foundMember == null) throw new CustomException("The Member does not exist in this college.");
        if (foundCommittee == null) throw new CustomException("The committee does not exist in this college.");
        Lecturer foundLecturer = (Lecturer)foundMember;
        if (!foundLecturer.getLecturerDegree().name().equals(foundCommittee.getCommitteeDegreeLevel().name()))
            throw new CustomException("The member degree doesn't match the committee degree level.");
        if (!foundCommittee.AddMember(foundLecturer))
            throw new CustomException("The member already exists in this committee or is head of it.");

        foundLecturer.AddCommittee(foundCommittee);
    }

    public void RemoveMemberFromCommittee(String committeeName, String lecturerName) throws CustomException {
        Committee foundCommittee = committeesOfCollege.get(committeeName);
        if (foundCommittee == null) {
            throw new CustomException("The committee does not exist in this college.");
        }

        CommitteeMember foundMember =(CommitteeMember) lecturersOfCollege.get(lecturerName);
        if (foundMember == null) {
            throw new CustomException("The member does not exist in this college.");
        }

        if (!(foundMember instanceof Lecturer)) {
            throw new CustomException("The member is not a lecturer.");
        }

        Lecturer foundLecturer = (Lecturer) foundMember;

        if (!foundCommittee.IsMemeberInCommittee(foundLecturer)) {
            throw new CustomException("The member does not exist in this committee or he is head of it.");
        }

        foundCommittee.RemoveMember(foundLecturer);
    }

    public void AddLecturerToDepartment(String departmentName, String lecturerName) throws CustomException {
        DepartmentMember foundMember = (DepartmentMember) lecturersOfCollege.get(lecturerName);
        if (foundMember == null) {
            throw new CustomException("The member does not exist in this college.");
        }
        Lecturer foundLecturer = (Lecturer) foundMember;

        Department foundDepartment = departmentsOfCollege.get(departmentName);
        if (foundDepartment == null) {
            throw new CustomException("The department does not exist in this college.");
        }

        if (!foundDepartment.AddLecturer(foundLecturer)) {
            throw new CustomException("The member already exists in this department.");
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

    public double GetAverageWageOfMembersInSpecificDepartment(String departmentName) throws CustomException {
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
                cmp = new CommitteeComparatorByMembersNumber();
                break;
            default:
                cmp = new CommitteeComparatorByName();
        }

        List<Committee> sortedList = new ArrayList<>(committeesOfCollege.values());
        sortedList.sort(cmp);
        return sortedList;
    }

    public void ReplaceHeadOfCommittee(String committeeName, String lecturerName) throws CustomException {
        CommitteeMember foundMember = (CommitteeMember) lecturersOfCollege.get(lecturerName);
        Committee committee = committeesOfCollege.get(committeeName);
        
        if (foundMember == null || committee == null) {
            throw new CustomException("The committee/member is not in the college.");
        }

        if (!(foundMember instanceof Lecturer)) {
            throw new CustomException("The staff member is not a lecturer.");
        }

        Lecturer newHead = (Lecturer) foundMember;
        Lecturer oldHead = committee.getHeadOfCommittee();

        if (newHead.equals(oldHead)) {
            throw new CustomException("The member is already head of this committee.");
        }

        committee.RemoveMember(newHead);

        if (!CanBeAHeadOfTheCommittee(newHead, committee)) {
            committee.AddMember(newHead);
            throw new CustomException("The member does not meet the criteria.");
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
        DepartmentComparatorByEssays compare = new DepartmentComparatorByEssays();
        return compare.compare(d1, d2);
    }

    public int CompareNumMembersOfDepartments(Department d1,Department d2){
        DepartmentComparatorByMembers compare = new DepartmentComparatorByMembers();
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

        for (CommitteeMember member : cloneCommittee.getMembers().values()) {
            if (member != null) {
                member.AddCommittee(cloneCommittee);
            }
        }
    }

    public CollegeMemento createMemento() throws CustomException{
        return new CollegeMemento(this);
    }

    public void restoreFromMemento(CollegeMemento memento) throws CustomException {
        if (memento == null) return;
        College savedCollege = memento.getSavedState();
        if (savedCollege != null) {
            this.collegeName = savedCollege.getCollegeName();
            this.lecturersOfCollege = savedCollege.getLecturersOfCollege();
            this.committeesOfCollege = savedCollege.getCommitteesOfCollege();
            this.departmentsOfCollege = savedCollege.getDepartmentsOfCollege();
        }
    }

}
