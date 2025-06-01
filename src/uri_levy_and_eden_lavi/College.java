package uri_levy_and_eden_lavi;

import java.util.Scanner;

public class College {
    private String collegeName;
    private Lecturer[] lecturersOfCollege;
    private Committee[] committeesOfCollege;
    private Department[] departmentsOfCollege;
    final static int ARRMAGNIFIER= 2;
    static int PlaceForlecturer=0;
    static int PlaceForcommittee=0;
    static int PlaceForstudyDepartment=0;

    public College(String collegeName) {
        this.collegeName = collegeName;
        lecturersOfCollege=new Lecturer[10];
        committeesOfCollege=new Committee[10];
        departmentsOfCollege=new Department[10];
    }
    public String getCollegeName() {
        return collegeName;
    }
    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }
    public Lecturer[] getLecturersOfCollege() {
        return lecturersOfCollege;
    }
    public void setLecturersOfCollege(Lecturer[] lecturersOfCollege) {
        this.lecturersOfCollege = lecturersOfCollege;
    }
    public Committee[] getCommitteesOfCollege() {
        return committeesOfCollege;
    }
    public void setCommitteesOfCollege(Committee[] committeesOfCollege) {
        this.committeesOfCollege = committeesOfCollege;
    }
    public Department[] getDepartmentsOfCollege() {
        return departmentsOfCollege;
    }
    public void setDepartmentsOfCollege(Department[] departmentsOfCollege) {
        this.departmentsOfCollege = departmentsOfCollege;
    }
    public void CreateLecturer(String lecturerName,int lectuereId,DegreeLevel degreeLevel,String degreeName,double wage) throws CustomException {
        Scanner scanner = new Scanner(System.in);
        Lecturer lecturer=null;
        if (degreeLevel.name().equals("DOCTOR") ||degreeLevel.name().equals("PROFESSOR") ) {
            System.out.print("Enter number of essays : ");
            int numberOfEssays = scanner.nextInt();
            scanner.nextLine();
            String[] essays = new String[numberOfEssays];
            for (int i = 0; i < numberOfEssays; i++) {
                System.out.print("Enter name of essay : ");
                String essay = scanner.nextLine();
                essays[i] = essay;
            }
            if (degreeLevel.name().equals("PROFESSOR")) {
                System.out.print("Enter the name of the college that gave the degree : ");
                String collegeName = scanner.nextLine();
                lecturer=new Professor(lecturerName,lectuereId,degreeLevel,degreeName,wage,essays,collegeName);
            }
            else {
                lecturer=new Doctor(lecturerName,lectuereId,degreeLevel,degreeName,wage,essays);
            }
        }
        else {
            lecturer=new Lecturer(lecturerName,lectuereId,degreeLevel,degreeName,wage);
        }
        try {
            AddLecturer(lecturer);
        }
        catch (Exception e) {
            throw new CustomException(e.getMessage());
        }
    }
    public void AddLecturer(Lecturer lecturer) throws CustomException {
        if (lecturer!=null &&!IsLectureInCollege(lecturer)) {
            setLecturersOfCollege(AddLecturerToArr(getLecturersOfCollege(),lecturer,PlaceForlecturer++));
        }
        else if(IsLectureInCollege(lecturer)) {
            throw new CustomException("Lecturer already exists in this college.");
        }
    }
    public void AddCommittee(Committee committee) throws CustomException {
        if (committee!=null && committee.getHeadOfCommittee()!=null) {
            if (!IsCommitteeInCollege(committee) && CanBeAHeadOfTheCommittee(committee.getHeadOfCommittee(), committee)) {
                setCommitteesOfCollege(AddCommitteeToArr(getCommitteesOfCollege(),committee,PlaceForcommittee++));
                committee.getHeadOfCommittee().AddCommittee(committee);
            }
            else if (IsCommitteeInCollege(committee)){
                throw new CustomException("Committee already exists in this college.");
            }
            else {
                throw new CustomException("The head of committee does not meet the criteria.");
            }
        }
        else if (committee.getHeadOfCommittee()==null){
            throw new CustomException("The head of committee does not exist in this college.");
        }
    }
    public static Lecturer[] AddLecturerToArr(Lecturer[] arr, Lecturer item, int PlaceToInsert) {
        if (PlaceToInsert < arr.length && arr[PlaceToInsert] == null) {
            arr[PlaceToInsert] = item;
            return arr;
        }
        Lecturer[] updateArr = new Lecturer[arr.length * ARRMAGNIFIER];
        for (int i = 0; i < arr.length; i++) {
            updateArr[i] = arr[i];
        }
        updateArr[PlaceToInsert] = item;
        arr = updateArr;
        return arr;
    }
    public static Committee[] AddCommitteeToArr(Committee[] arr, Committee item, int PlaceToInsert) {
        if (PlaceToInsert < arr.length && arr[PlaceToInsert] == null) {
            arr[PlaceToInsert] = item;
            return arr;
        }
        Committee[] updateArr = new Committee[arr.length * ARRMAGNIFIER];
        for (int i = 0; i < arr.length; i++) {
            updateArr[i] = arr[i];
        }
        updateArr[PlaceToInsert] = item;
        arr = updateArr;
        return arr;
    }
    public static Department[] AddDepartmentToArr(Department[] arr, Department item, int PlaceToInsert) {
        if (PlaceToInsert < arr.length && arr[PlaceToInsert] == null) {
            arr[PlaceToInsert] = item;
            return arr;
        }
        Department[] updateArr = new Department[arr.length * ARRMAGNIFIER];
        for (int i = 0; i < arr.length; i++) {
            updateArr[i] = arr[i];
        }
        updateArr[PlaceToInsert] = item;
        arr = updateArr;
        return arr;
    }

    public boolean IsLectureInCollege(Lecturer lecturer) {
        if (lecturer==null){
            return false;
        }
        for (int i = 0; i < getLecturersOfCollege().length; i++) {
            if (getLecturersOfCollege()[i]!=null && getLecturersOfCollege()[i].getLecturerName().equals(lecturer.getLecturerName())) {
                return true;
            }
        }
        return false;
    }
    public boolean IsCommitteeInCollege(Committee committee) {
        for (int i = 0; i < getCommitteesOfCollege().length; i++) {
            if (getCommitteesOfCollege()[i]!=null && getCommitteesOfCollege()[i].getCommitteeName().equals(committee.getCommitteeName())) {
                return true;
            }
        }
        return false;
    }
    public boolean CanBeAHeadOfTheCommittee(Lecturer lecturer, Committee committee) {
        if (lecturer.getLecturerDegree().HeadOfCommitteeRankCheck()){
            for (int i=0;i<committee.getLecturers().length;i++){
                if (committee.getLecturers()[i]!=null && committee.getLecturers()[i].getLecturerName().equals(lecturer.getLecturerName())){
                    return false;
                }
            }
            return true;
        }
        return false;
    }
    public void AddLecturerToCommittee(String committeeName,String lecturerName) throws CustomException {
        Lecturer foundLecturer=GetLecturerFromLecturerName(lecturerName);
        boolean found=false;
        if (foundLecturer!=null) {
            for (int i = 0; i < getCommitteesOfCollege().length; i++) {
                if (getCommitteesOfCollege()[i]!=null && getCommitteesOfCollege()[i].getCommitteeName().equals(committeeName)) {
                    found=true;
                    if (getCommitteesOfCollege()[i].AddLecturer(foundLecturer)) {
                        foundLecturer.AddCommittee(getCommitteesOfCollege()[i]);
                        //setCommitteesOfCollege(getCommitteesOfCollege());
                    }
                    else {
                        throw new CustomException("The lecturer already exists in this committee or he is head of it.");
                    }
                }
            }
            if (!found) {
                throw new CustomException("The committee does not exist in this college.");
            }
        }
        else {
            throw new CustomException("The lecturer does not exist in this college.");
        }
    }
    public void RemoveLecturerFromCommittee(String committeeName,String lecturerName) throws CustomException {
        boolean found=false;
        for (int i = 0; i < getCommitteesOfCollege().length; i++) {
            if (getCommitteesOfCollege()[i]!=null && getCommitteesOfCollege()[i].getCommitteeName().equals(committeeName)) {
                Lecturer lecturer = GetLecturerFromLecturerName(lecturerName);
                found=true;
                if (lecturer!=null) {
                    if (getCommitteesOfCollege()[i].IsLecturerInCommittee(lecturer) && !getCommitteesOfCollege()[i].getHeadOfCommittee().equals(lecturer)) {
                        //lecturer.RemoveCommittee(getCommitteesOfCollege()[i]);
                        getCommitteesOfCollege()[i].RemoveLecturer(GetLecturerFromLecturerName(lecturerName));
                    }
                    else {
                        throw new CustomException("The lecturer does not exist in this committee or he is head of it.");
                    }
                }
                else {
                    throw new CustomException("The lecturer does not exist in this college.");
                }
            }
        }
        if (!found) {
            throw new CustomException("The committee does not exist in this college.");
        }
    }
    public  Lecturer GetLecturerFromLecturerName(String lecturerName) {
        for (int i=0;i<getLecturersOfCollege().length;i++){
            if (getLecturersOfCollege()[i]!=null &&getLecturersOfCollege()[i].getLecturerName().equals(lecturerName)) {
                return getLecturersOfCollege()[i];
            }
        }
        return null;
    }
    public void AddLecturerToDepartment(String DepartmentName,String lecturerName) throws CustomException {
        Lecturer foundLecturer=GetLecturerFromLecturerName(lecturerName);
        boolean found=false;
        if (foundLecturer!=null) {
            for (int i = 0; i < getDepartmentsOfCollege().length; i++) {
                if (getDepartmentsOfCollege()[i]!=null && getDepartmentsOfCollege()[i].getDepartmentName().equals(DepartmentName)) {
                    found=true;
                    if (getDepartmentsOfCollege()[i].AddLecturer(foundLecturer)) {
                        //setCommitteesOfCollege(getCommitteesOfCollege());
                        foundLecturer.setLecturerDepartment(getDepartmentsOfCollege()[i]);
                    }
                    else {
                        throw new CustomException("The lecturer already exists in this department.");
                    }
                }
            }
            if (!found) {
                throw new CustomException("The department does not exist in this college.");
            }
        }
        else {
            throw new CustomException("The lecturer does not exist in this college.");
        }
    }
    public void AddDepartment(Department department) throws CustomException {
        if (department!=null&&!IsDepartmentInCollege(department)) {
            if(department.getNumberOfStudents()>=0) {
                setDepartmentsOfCollege(AddDepartmentToArr(getDepartmentsOfCollege(), department, PlaceForstudyDepartment++));
            }
            else {
                throw new CustomException("The number of students isn't valid.");
            }
        }
        else if (IsDepartmentInCollege(department)){
            throw new CustomException("The name of department already exists.");
        }
    }
    public boolean IsDepartmentInCollege(Department department) {
        for (int i=0;getDepartmentsOfCollege().length>i;i++){
            if (getDepartmentsOfCollege()[i]!=null && getDepartmentsOfCollege()[i].getDepartmentName().equals(department.getDepartmentName())) {

                return true;
            }
        }
        return false;
    }
    public double GetAverageWageOfLecturersInCollege() {
        double sum=0;
        for (int i=0;i<getLecturersOfCollege().length;i++){
            if (getLecturersOfCollege()[i]!=null) {
                sum += getLecturersOfCollege()[i].getLecturerWage();
            }
        }
        if (PlaceForlecturer!=0){
            return(sum/PlaceForlecturer);
        }
        return 0;
    }
    public double GetAverageWageOfLecturersInSpecificDepartment(String DepartmentName) throws CustomException {
        for (int i=0;i< getDepartmentsOfCollege().length;i++){
            if (getDepartmentsOfCollege()[i]!=null && getDepartmentsOfCollege()[i].getDepartmentName().equals(DepartmentName)) {
                return getDepartmentsOfCollege()[i].GetAveregeWageOfLecturers();
            }
        }
        throw new CustomException("The department does not exist in this college.");
    }

    public void PrintAllLecturers() {
        System.out.println("////////////////////////////////////////////////////");
        System.out.println("The details of the Lecturers in the college:");
        System.out.println();
        if (PlaceForlecturer == 0){
            System.out.println("No lecturers in this college.");
        }
        else {
            for (int i=0;i<getLecturersOfCollege().length;i++){
                if (getLecturersOfCollege()[i]!=null) {
                    System.out.println(getLecturersOfCollege()[i]);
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
        if (PlaceForcommittee == 0){
            System.out.println("No committees in this college.");
        }
        else{
            for (int i=0;i< getCommitteesOfCollege().length;i++){
                if (getCommitteesOfCollege()[i]!=null) {
                    System.out.println(getCommitteesOfCollege()[i]);
                    System.out.println();
                }
            }
        }
        System.out.println("////////////////////////////////////////////////////");
    }
    public void ReplaceHeadOfCommittee(String committeeName,String lecturerName) throws CustomException {
        Lecturer lecturer=GetLecturerByLecturerName(lecturerName);
        Committee committee = GetCommitteeFromName(committeeName);
        try {
            if (!lecturer.equals(committee.getHeadOfCommittee())) {
                committee.RemoveLecturer(lecturer);
                if (CanBeAHeadOfTheCommittee(lecturer, committee)) {
                    lecturer.AddCommittee(committee);
                    committee.getHeadOfCommittee().RemoveCommittee(committee);
                    committee.setHeadOfCommittee(lecturer);
                }
                else {
                    throw new CustomException("The lecturer does not meet the criteria.");
                }
            }
            else {
                throw new CustomException("The lecturer is already head of this committee.");
            }
        }
        catch (NullPointerException e){
            throw new CustomException("The committee/Lecturer is not in the college.");
        }
    }
    public Lecturer GetLecturerByLecturerName(String name){
        Lecturer lecturer=null;
        for (int i=0;i<getLecturersOfCollege().length;i++){
            if(getLecturersOfCollege()[i]!=null && getLecturersOfCollege()[i].getLecturerName().equals(name)){
                lecturer=getLecturersOfCollege()[i];
            }
        }
        return lecturer;
    }
    public  Department GetDepartmentByName(String name){
        Department department=null;
        for (int i=0;i<getDepartmentsOfCollege().length;i++){
            if(getDepartmentsOfCollege()[i]!=null && getDepartmentsOfCollege()[i].getDepartmentName().equals(name)){
                department=getDepartmentsOfCollege()[i];
            }
        }
        return department;
    }
    public Committee GetCommitteeFromName(String committeeName) {
        for (int i=0;i<getCommitteesOfCollege().length;i++){
            if (getCommitteesOfCollege()[i]!= null&& getCommitteesOfCollege()[i].getCommitteeName().equals(committeeName)){
                return getCommitteesOfCollege()[i];
            }
        }
        return null;
    }
    public int CompareBetweenHigherLectures(String lecturerName1, String lecturerName2) throws CustomException {
        Lecturer l1=GetLecturerFromLecturerName(lecturerName1);
        Lecturer l2=GetLecturerFromLecturerName(lecturerName2);
        try {
            if (l1.getLecturerDegree().getRank()>=3 && l2.getLecturerDegree().getRank()>=3) {
                int l1Essays=((Doctor)l1).CountNumberOfEssays();
                int l2Essays=((Doctor)l2).CountNumberOfEssays();
                return Integer.compare(l1Essays,l2Essays);
            }
            else {
                throw new CustomException("One or more of the lecturers are not doctor/professor.");
            }
        }
        catch (NullPointerException e){
            throw new CustomException("One of the lecturers doesn't exist in this college.");
        }
    }
    public String CompareBetweenDepartments(String departmentName1, String departmentName2) throws CustomException {
         Department d1=GetDepartmentByName(departmentName1);
         Department d2=GetDepartmentByName(departmentName2);
         try{
             String str = "";
             int compareEssays=Integer.compare(d1.CountEssaysInDepartment(), d2.CountEssaysInDepartment());
             str += CompareEssaysOfDepartments(compareEssays);
             int compareNumLecturers = Integer.compare(d1.CountNumberLecturer(), d2.CountNumberLecturer());
             str += CompareNumLecturersOfDepartments(compareNumLecturers);
             return str;
         }
         catch (NullPointerException e){
             throw new CustomException("One or more of the departments doesn't exist in this college.");
         }
    }
    public String CompareEssaysOfDepartments(int compareEssays){
        String str = "";
        switch (compareEssays){
            case 1:
                str = "The first department has more essays then the second department and " ;
                break;
            case 0:
                str = "Equal number of essays and ";
                break;
            case (-1):
                str = "The second department has more essays then the first department and ";
                break;
        }
        return str;
    }
    public String CompareNumLecturersOfDepartments(int compareNumLecturers){
        String str = "";
        switch (compareNumLecturers){
            case 1:
                str= "the first department has more lecturers then the second department." ;
            break;
            case 0:
                str= "equal number of lecturers.";
            break;
            case (-1):
                str=  "the second department has more lecturers then the first department.";
            break;
        }
        return str;
    }
    public void CloneCommittee(String committeeName) throws CustomException {
        Committee committee=GetCommitteeFromName(committeeName);
        if (committee!=null){
            Committee cloneCommittee = new Committee(committee);
            try{
                AddCommittee(cloneCommittee);
                for (int i=0;i<cloneCommittee.getLecturers().length;i++){
                    if (cloneCommittee.getLecturers()[i]!=null) {
                        cloneCommittee.getLecturers()[i].AddCommittee(cloneCommittee);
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
