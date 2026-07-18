package uri_levy_and_sagiv_abutbul;
import uri_levy_and_sagiv_abutbul.Interfaces.CollegeStaff;
import uri_levy_and_sagiv_abutbul.Interfaces.DataManager;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

@SuppressWarnings("all")
public class CollegeFacade {
    private Scanner sc = new Scanner(System.in);
    private MenuDisplay menuDisplay = new MenuDisplay();
    private College college;
    private String collegeName;
    private DataManager dataManager;

    private final java.util.Stack<CollegeMemento> mementoHistory = new java.util.Stack<>();

    private void saveStateForUndo() {
        try {
            mementoHistory.push(college.createMemento());
        } catch (CustomException e) {
            menuDisplay.printPromptCustomException(e.getMessage());
        }
    }

    private void handleUndo() {
        if (!mementoHistory.isEmpty()) {
            CollegeMemento previousState = mementoHistory.pop();
            try {
                college.restoreFromMemento(previousState);
                menuDisplay.printUndoSuccess();
            } catch (CustomException e) {
                menuDisplay.printPromptCustomException(e.getMessage());
            }
        } else {
            menuDisplay.printPromptCustomException("No actions to undo.");
        }
    }

    public void Start() {
        this.dataManager = CollegeDataManager.getInstance();
        menuDisplay.printPromptRequestName("college");
        collegeName = sc.nextLine(); // handle file later
        college = dataManager.loadCollege(collegeName);
        menuDisplay.printMainMenu();
        String option = sc.next();
        sc.nextLine();

        while (!option.equals("0")) { // 0-exit
            
            if (option.equals("1")) {
                handleCreateLecturer(); // 1-Add lecturer
                
            } else if (option.equals("2")) {
                handleCreateCommittee(); // 2-Add committee
                
            } else if (option.equals("3")) {
                handleAssignLecturerToCommittee(); // 3-Assigning a lecturer to a committee
                
            } else if (option.equals("4")) {
                handleReplaceHeadOfCommittee(); // 4-Update head of committee
                
            } else if (option.equals("5")) {
                handleRemoveLecturerFromCommittee(); // 5-Remove a Lecturer from a committee
                
            } else if (option.equals("6")) {
                handleCreateDepartment(); // 6-Add study department
                
            } else if (option.equals("7")) {
                menuDisplay.printPromptAverageSalaryOfTarget("college" , 
                college.GetAverageWageOfLecturersInCollege()); // 7-Showing the average salaries of all lecturers at the college
                
            } else if (option.equals("8")) {
                handlePrintDepartmentAverageSalary(); // 8-Displaying the average salaries of all lecturers belonging to a specific department
                
            } else if (option.equals("9")) {
                System.out.println("Enter Sort Option( by -> 1-name,2-degree level,3-wage) :");
                String sortOption = sc.next();
                menuDisplay.printAllLecturers(college.getSortedLecturers(sortOption)); // 9-View the full details of all lecturers
                
            } else if (option.equals("10")) {
                System.out.println("Enter Sort Option( by -> 1-name,2-degree level,3-Members number) :");
                String sortOption = sc.next();
                menuDisplay.printAllCommittees(college.getSortedCommittees(sortOption)); // 10-View full details of all committees
                
            } else if (option.equals("11")) {
                handleAssignLecturerToDepartment(); // 11-Assigning a lecturer to a department
                
            } else if (option.equals("12")) {
                handleCompareLecturersByEssays(); // 12-Comparison between Dr./Professors based on the number of their articles
                
            } else if (option.equals("13")) {
                handleCompareDepartments(); // 13-Comparison between Departments
                
            } else if (option.equals("14")) {
                handleCloneCommittee(); // 14-Committee data duplication
            
            } else if (option.equals("15")) {
                handleUndo(); // 15 - handle Undo action
                
            } else {
                menuDisplay.printPromptChooseAgain();
            }

            System.out.println();
            menuDisplay.printMainMenu();
            option = sc.next();
            sc.nextLine();
        }

        dataManager.saveCollege(college);
        System.out.println("Good bye!!");
        sc.close();
    }

    private void handleCreateLecturer() {
        Lecturer lecturer = null;
        String degreeLevelName = "";
        String lecturerName = "";
        boolean success = false;
        int lecturerId = 0;
        DegreeLevel degreeLevel = null;
        String degreeName;
        double wage = 0;

        while (true) {
            try {
                menuDisplay.printPromptRequestName("lecturer");
                lecturerName = sc.nextLine();
                menuDisplay.printPromptLecturerID();
                lecturerId = sc.nextInt();
                sc.nextLine();
                
                menuDisplay.printPromptDegreeLevel("lecturer");
                while (true) {
                    try {
                        degreeLevelName = DegreeLevel.IsValidInput(sc.nextLine());
                        break;
                    }
                    catch(CustomException e) {
                        menuDisplay.printPromptCustomException(e.getMessage());
                        menuDisplay.printPromptDegreeLevel("lecturer");
                    }
                }
                degreeLevel = DegreeLevel.valueOf(degreeLevelName);
                menuDisplay.printPromptLecturerDegreeName();
                degreeName = sc.nextLine();
                menuDisplay.printPromptLecturerWage();
                wage = sc.nextDouble();
                sc.nextLine();

                if (degreeLevel == DegreeLevel.DOCTOR || degreeLevel == DegreeLevel.PROFESSOR) {
                    System.out.print("Enter number of essays : ");
                    int numberOfEssays = sc.nextInt();
                    sc.nextLine();
                    
                    Set<String> essays = new HashSet<>();
                    for (int i = 0; i < numberOfEssays; i++) {
                        System.out.print("Enter name of essay : ");
                        String essay = sc.nextLine();
                        essays.add(essay);
                    }

                    if (degreeLevel == DegreeLevel.PROFESSOR) {
                        System.out.print("Enter the name of the college that gave the degree : ");
                        String universityName = sc.nextLine();

                        lecturer = new Professor(lecturerName, lecturerId, degreeLevel, degreeName, wage, essays, universityName);
                    } else {
                        lecturer = new Doctor(lecturerName, lecturerId, degreeLevel, degreeName, wage, essays);
                    }
                } else {
                    lecturer = new Lecturer(lecturerName, lecturerId, degreeLevel, degreeName, wage);
                }

                saveStateForUndo(); // MEMENTO
                college.AddLecturer(lecturer);
                success = true;
                break;
            }
            catch (CustomException e) {
                if (!mementoHistory.isEmpty()) mementoHistory.pop(); // MEMENTO

                menuDisplay.printPromptCustomException(e.getMessage());
                menuDisplay.printPromptExitMenu();
                String outCheck = sc.nextLine();
                if (outCheck.equals("0")) {
                    break;
                }
                System.out.println("Please choose again : ");
                System.out.println();
            }
        }
        if (success){
            menuDisplay.printPromptAddTargetToTargetAcception(lecturerName, collegeName);
        }
    }

    private void handleCreateCommittee() {
        String degreeLevelName = "";
        String headName = "";
        Committee committee = null;
        String committeeName = "";
        boolean success = false;

        while (true) {
            try {
                menuDisplay.printPromptRequestName("committee");
                committeeName = sc.nextLine();
                
                menuDisplay.printPromptRequestName("head of the committee");
                headName = sc.nextLine();
                
                CollegeStaff staff = college.getLecturersOfCollege().get(headName);
                if (staff == null || !(staff instanceof Lecturer)) {
                    throw new CustomException("The lecturer does not exist or is not a valid lecturer.");
                }
                Lecturer headLecturer = (Lecturer) staff;
                
                menuDisplay.printPromptDegreeLevel("committee");
                while (true) {
                    try {
                        degreeLevelName = DegreeLevel.IsValidInput(sc.nextLine());
                        break;
                    }
                    catch(CustomException e) {
                        menuDisplay.printPromptCustomException(e.getMessage());
                        menuDisplay.printPromptDegreeLevel("committee");
                    }
                }
                
                DegreeLevel degreeLevel = DegreeLevel.valueOf(degreeLevelName);
                
                committee = new Committee(committeeName, headLecturer, degreeLevel);
                
                saveStateForUndo(); // MEMENTO

                college.AddCommittee(committee);
                success = true;
                break;
            }
            catch (CustomException e) {
                if (!mementoHistory.isEmpty()) mementoHistory.pop(); // MEMENTO

                menuDisplay.printPromptCustomException(e.getMessage());
                menuDisplay.printPromptExitMenu();
                String outCheck = sc.nextLine();
                if (outCheck.equals("0")) {
                    break;
                }
                menuDisplay.printPromptChooseAgain();
                System.out.println();
            }
        }
        if (success) {
            System.out.println("Committee " + committeeName + " added to the college!");
        }
    }

    private void handleAssignLecturerToCommittee() {
        String lecturerName = "";
        String committeeName = "";
        boolean success = false;

        while (true) {
            try {
                menuDisplay.printPromptRequestName("lecturer");
                lecturerName = sc.nextLine();
                
                menuDisplay.printPromptRequestName("committee");
                committeeName = sc.nextLine();
                
                saveStateForUndo(); // MEMENTO

                college.AddMemberToCommittee(committeeName, lecturerName);
                success = true;
                break;
            }
            catch (CustomException e) {
                if (!mementoHistory.isEmpty()) mementoHistory.pop(); // MEMENTO

                menuDisplay.printPromptCustomException(e.getMessage());
                menuDisplay.printPromptExitMenu();
                String outCheck = sc.nextLine();
                if (outCheck.equals("0")) {
                    break;
                }
                menuDisplay.printPromptChooseAgain();
                System.out.println();
            }
        }
        if (success) {
            menuDisplay.printPromptAddTargetToTargetAcception(lecturerName, committeeName);
        }
    }

    private void handleReplaceHeadOfCommittee() {
        String lecturerName = "";
        String committeeName = "";
        boolean success = false;

        while (true) {
            try {
                menuDisplay.printPromptRequestName("committee");
                committeeName = sc.nextLine();
                
                menuDisplay.printPromptRequestName("Lecturer");
                lecturerName = sc.nextLine();
                
                saveStateForUndo(); // MEMENTO

                college.ReplaceHeadOfCommittee(committeeName, lecturerName);
                success = true;
                break;
            }
            catch (CustomException e) {
                if (!mementoHistory.isEmpty()) mementoHistory.pop(); // MEMENTO

                menuDisplay.printPromptCustomException(e.getMessage());
                menuDisplay.printPromptExitMenu();
                String outCheck = sc.nextLine();
                if (outCheck.equals("0")) {
                    break;
                }
                menuDisplay.printPromptChooseAgain();
                System.out.println();
            }
        }
        if (success) {
            menuDisplay.printPromptHeadOfCommittee(lecturerName, committeeName);
        }
    }

    private void handleRemoveLecturerFromCommittee() {
        String lecturerName = "";
        String committeeName = "";
        boolean success = false;

        while (true) {
            try {
                menuDisplay.printPromptRequestName("lecturer");
                lecturerName = sc.nextLine();
                
                menuDisplay.printPromptRequestName("committee");
                committeeName = sc.nextLine();
                
                saveStateForUndo(); // MEMENTO

                college.RemoveMemberFromCommittee(committeeName, lecturerName);
                success = true;
                break;
            }
            catch (CustomException e) {
                if (!mementoHistory.isEmpty()) mementoHistory.pop(); // MEMENTO

                menuDisplay.printPromptCustomException(e.getMessage());
                menuDisplay.printPromptExitMenu();
                String outCheck = sc.nextLine();
                if (outCheck.equals("0")) {
                    break;
                }
                menuDisplay.printPromptChooseAgain();
                System.out.println();
            }
        }
        if (success) {
            menuDisplay.printPromptRemoveLecturerFromCommittee(lecturerName, committeeName);
        }
    }

    private void handleCreateDepartment() {
        String departmentName = "";
        int numberOfLecturers = 0;
        Department department = null;
        boolean success = false;

        while (true) {
            try {
                menuDisplay.printPromptRequestName("department");
                departmentName = sc.nextLine();
                
                menuDisplay.printPromptRequestName("number of students");
                numberOfLecturers = sc.nextInt();
                sc.nextLine();
                
                department = new Department(departmentName, numberOfLecturers);

                saveStateForUndo(); // MEMENTO

                college.AddDepartment(department);
                success = true;
                break;
            }
            catch (CustomException e) {
                if (!mementoHistory.isEmpty()) mementoHistory.pop(); // MEMENTO

                menuDisplay.printPromptCustomException(e.getMessage());
                menuDisplay.printPromptExitMenu();
                String outCheck = sc.nextLine();
                if (outCheck.equals("0")) {
                    break;
                }
                menuDisplay.printPromptChooseAgain();
                System.out.println();
            }
        }
        if (success) {
            menuDisplay.printPromptAddTargetToTargetAcception("Department", departmentName, "college");
        }
    }

    private void handlePrintDepartmentAverageSalary() {
        String departmentName = "";
        double averageSalary = 0;
        boolean success = false;

        while (true) {
            try {
                menuDisplay.printPromptRequestName("department");
                departmentName = sc.nextLine();
                
                averageSalary = college.GetAverageWageOfMembersInSpecificDepartment(departmentName);
                success = true;
                break;
            }
            catch (CustomException e) {
                menuDisplay.printPromptCustomException(e.getMessage());
                menuDisplay.printPromptExitMenu();
                String outCheck = sc.nextLine();
                if (outCheck.equals("0")) {
                    break;
                }
                menuDisplay.printPromptChooseAgain();
                System.out.println();
            }
        }
        if (success) {
            menuDisplay.printPromptAverageSalaryOfTarget("Department", averageSalary);
        }
    }

    private void handleAssignLecturerToDepartment() {
        String departmentName = "";
        String lecturerName = "";
        boolean success = false;

        while (true) {
            try {
                menuDisplay.printPromptRequestName("lecturer");
                lecturerName = sc.nextLine();
                
                menuDisplay.printPromptRequestName("department");
                departmentName = sc.nextLine();
                
                saveStateForUndo(); // MEMENTO
                college.AddLecturerToDepartment(departmentName, lecturerName);
                success = true;
                break;
            }
            catch (CustomException e) {
                if (!mementoHistory.isEmpty()) mementoHistory.pop(); // MEMENTO

                menuDisplay.printPromptCustomException(e.getMessage());
                menuDisplay.printPromptExitMenu();
                String outCheck = sc.nextLine();
                if (outCheck.equals("0")) {
                    break;
                }
                menuDisplay.printPromptChooseAgain();
                System.out.println();
            }
        }
        if (success) {
            menuDisplay.printPromptAddTargetToTargetAcception(lecturerName, departmentName);
        }
    }

    private void handleCompareLecturersByEssays() {
        while (true) {
            try {
                menuDisplay.printPromptRequestName("first lecturer");
                String firstLecturerName = sc.nextLine();
                System.out.println();
                
                menuDisplay.printPromptRequestName("second lecturer");
                String secondLecturerName = sc.nextLine();
                
                int compareAnswer = college.CompareBetweenHigherLectures(firstLecturerName, secondLecturerName);
                
                switch (compareAnswer) {
                    case 1:
                        menuDisplay.printPromptComparisonBetweenTwo(1, "lecturer", "essays");
                        break;
                    case 0:
                        menuDisplay.printPromptComparisonBetweenTwo(0, "lecturer", "essays");
                        break;
                    case -1:
                        menuDisplay.printPromptComparisonBetweenTwo(2, "lecturer", "essays");
                        break;
                }
                break;
            }
            catch (CustomException e) {
                menuDisplay.printPromptCustomException(e.getMessage());
                menuDisplay.printPromptExitMenu();
                String outCheck = sc.nextLine();
                if (outCheck.equals("0")) {
                    break;
                }
                menuDisplay.printPromptChooseAgain();
                System.out.println();
            }
        }
    }

    private void handleCompareDepartments() {
        while (true) {
            try {
                menuDisplay.printPromptRequestName("first department");
                String firstDepartment = sc.nextLine();
                System.out.println();
                
                menuDisplay.printPromptRequestName("second department");
                String secondDepartment = sc.nextLine();
                
                Department d1 = college.getDepartmentsOfCollege().get(firstDepartment);
                Department d2 = college.getDepartmentsOfCollege().get(secondDepartment);
                
                if (d1 == null || d2 == null) {
                    throw new CustomException("One of the departments doesn't exist in this college.");
                }
                
                int essaysResult = college.CompareEssaysOfDepartments(d1, d2);
                int lecturersResult = college.CompareNumMembersOfDepartments(d1, d2);
                
                StringBuilder str = new StringBuilder();
                
                switch (essaysResult) {
                    case 1:
                        str.append("The first department has more essays then the second department and ");
                        break;
                    case 0:
                        str.append("Equal number of essays and ");
                        break;
                    case -1:
                        str.append("The second department has more essays then the first department and ");
                        break;
                }
                
                str.append("\n");
                
                switch (lecturersResult) {
                    case 1:
                        str.append("the first department has more Members then the second department.");
                        break;
                    case 0:
                        str.append("equal number of Members.");
                        break;
                    case -1:
                        str.append("the second department has more Members then the first department.");
                        break;
                }
                
                System.out.println(str.toString());
                break;
            } 
            catch (CustomException e) {
                menuDisplay.printPromptCustomException(e.getMessage());
                menuDisplay.printPromptExitMenu();
                String outCheck = sc.nextLine();
                if (outCheck.equals("0")) {
                    break;
                }
                menuDisplay.printPromptChooseAgain();
                System.out.println();
            }
        }
    }

    private void handleCloneCommittee() {
        boolean success = false;
        String originalName = "";
        String newName = "";

        while (true) {
            try {
                menuDisplay.printPromptRequestName("original committee to clone");
                originalName = sc.nextLine();

                menuDisplay.printPromptRequestName("new name for the cloned committee");
                newName = sc.nextLine();

                saveStateForUndo(); // MEMENTO

                college.AddClonedCommittee(originalName, newName);
                
                success = true;
                break;
            } 
            catch (CustomException e) {
                if (!mementoHistory.isEmpty()) mementoHistory.pop(); // MEMENTO

                menuDisplay.printPromptCustomException(e.getMessage());
                menuDisplay.printPromptExitMenu();
                String outCheck = sc.nextLine();
                if (outCheck.equals("0")) {
                    break;
                }
                System.out.println("Please try again: ");
                System.out.println();
            }
        }

        if (success) {
            menuDisplay.printPromptAddTargetToTargetAcception(newName, collegeName);
        }
    }
}
