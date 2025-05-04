package uri_levy_and_eden_lavi;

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
    public boolean AddLecturer(Lecturer lecturer) {
        if (lecturer!=null &&!IsLectureInCollege(lecturer)) {
            setLecturersOfCollege(AddLecturerToArr(getLecturersOfCollege(),lecturer,PlaceForlecturer++));
            return true;
        }
        return false;
    }
    public  boolean AddCommittee(Committee committee) {
        if (committee!=null && committee.getHeadOfCommittee()!=null) {
            if (!IsCommitteeInCollege(committee) && CanBeAHeadOfTheCommittee(committee.getHeadOfCommittee(), committee)) {
                setCommitteesOfCollege(AddCommitteeToArr(getCommitteesOfCollege(),committee,PlaceForcommittee++));
                committee.getHeadOfCommittee().AddCommittee(committee);
                return true;
            }
        }
        return false;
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
            if (getLecturersOfCollege()[i]!=null && lecturer!=null && getLecturersOfCollege()[i].getLecturerName().equals(lecturer.getLecturerName())) {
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
    public boolean AddLecturerToCommittee(String committeeName,String lecturerName) {
        Lecturer foundLecturer=GetLecturerFromLecturerName(lecturerName);
        if (foundLecturer!=null) {
            for (int i = 0; i < getCommitteesOfCollege().length; i++) {
                if (getCommitteesOfCollege()[i]!=null && getCommitteesOfCollege()[i].getCommitteeName().equals(committeeName)) {
                    if (getCommitteesOfCollege()[i].AddLecturer(foundLecturer)) {
                        foundLecturer.AddCommittee(getCommitteesOfCollege()[i]);
                        //setCommitteesOfCollege(getCommitteesOfCollege());
                        return true;
                    }
                }
            }
        }
        return false;
    }
    public boolean RemoveLecturerFromCommittee(String committeeName,String lecturerName) {
        for (int i = 0; i < getCommitteesOfCollege().length; i++) {
            if (getCommitteesOfCollege()[i]!=null && getCommitteesOfCollege()[i].getCommitteeName().equals(committeeName)) {
                Lecturer lecturer = GetLecturerFromLecturerName(lecturerName);
                if (lecturer!=null) {
                    //lecturer.RemoveCommittee(getCommitteesOfCollege()[i]);
                    return getCommitteesOfCollege()[i].RemoveLecturer(GetLecturerFromLecturerName(lecturerName));
                }
            }
        }
        return false;
    }
    public  Lecturer GetLecturerFromLecturerName(String lecturerName) {
        for (int i=0;i<getLecturersOfCollege().length;i++){
            if (getLecturersOfCollege()[i]!=null &&getLecturersOfCollege()[i].getLecturerName().equals(lecturerName)) {
                return getLecturersOfCollege()[i];
            }
        }
        return null;
    }
    public boolean AddLecturerToDepartment(String DepartmentName,String lecturerName) {
        Lecturer foundLecturer=GetLecturerFromLecturerName(lecturerName);
        if (foundLecturer!=null) {
            for (int i = 0; i < getDepartmentsOfCollege().length; i++) {
                if (getDepartmentsOfCollege()[i]!=null && getDepartmentsOfCollege()[i].getDepartmentName().equals(DepartmentName)) {
                    if (getDepartmentsOfCollege()[i].AddLecturer(foundLecturer)) {
                        //setCommitteesOfCollege(getCommitteesOfCollege());
                        foundLecturer.setLecturerDepartment(getDepartmentsOfCollege()[i]);
                        return true;
                    }
                }
            }
        }
        return false;
    }
    public boolean AddDepartment(Department department) {
        if (department!=null&&!IsDepartmentInCollege(department)) {
            setDepartmentsOfCollege(AddDepartmentToArr(getDepartmentsOfCollege(),department,PlaceForstudyDepartment++));
            return true;
        }
        return false;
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
    public double GetAverageWageOfLecturersInSpecificDepartment(String DepartmentName) {
        for (int i=0;i< getDepartmentsOfCollege().length;i++){
            if (getDepartmentsOfCollege()[i]!=null && getDepartmentsOfCollege()[i].getDepartmentName().equals(DepartmentName)) {
                return getDepartmentsOfCollege()[i].GetAveregeWageOfLecturers();
            }
        }
        return(-1);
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
    public boolean ReplaceHeadOfCommittee(String committeeName,String lecturerName) {
        Lecturer lecturer=GetLecturerByLecturerName(lecturerName);
        Committee committee = GetCommitteeFromName(committeeName);
        if (lecturer!=null && committee!=null) {
            committee.RemoveLecturer(lecturer);
            if (lecturer != null && CanBeAHeadOfTheCommittee(lecturer, committee)) {
                lecturer.AddCommittee(committee);
                committee.getHeadOfCommittee().RemoveCommittee(committee);
                committee.setHeadOfCommittee(lecturer);
                return true;
            }
        }
        return false;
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
    public Committee GetCommitteeFromName(String committeeName) {
        for (int i=0;i<getCommitteesOfCollege().length;i++){
            if (getCommitteesOfCollege()[i]!= null&& getCommitteesOfCollege()[i].getCommitteeName().equals(committeeName)){
                return getCommitteesOfCollege()[i];
            }
        }
        return null;
    }
}
