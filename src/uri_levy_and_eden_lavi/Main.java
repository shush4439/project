package uri_levy_and_eden_lavi;

import java.util.Scanner;
//אורי לוי ועדן לביא
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter college name : ");
        String collegeName = scanner.nextLine();
        College college = new College(collegeName);
        System.out.println();
        String menu="0-exit \n" +
                "1-Add lecturer \n"+
                "2-Add committee \n"+
                "3-Assigning a lecturer to a committee \n"+
                "4-Update head of committee\n"+
                "5-Remove a Lecturer from a committee\n"+
                "6-Add study department \n"+
                "7-Showing the average salaries of all lecturers at the college \n"+
                "8-Displaying the average salaries of all lecturers belonging to a specific department\n"+
                "9-View the full details of all lecturers\n"+
                "10-View full details of all committees\n"+
                "11-Assigning a lecturer to a department\n"+
                "12-Comparison between Dr./Professors based on the number of their articles\n"+
                "13-Comparison between Departments\n"+
                "14-Committee data duplication";

        System.out.println(menu);
        System.out.print("Choose an option from the following menu: ");
        int option = scanner.nextInt();
        scanner.nextLine();
        while (option != 0) {
            if (option == 1) {
                Lecturer lecturer=null;
                String degreeLevelName="";
                String lecturerName="";
                while (true) {
                    try {
                        System.out.print("Enter the name of the lecturer: ");
                        lecturerName = scanner.nextLine();
                        System.out.print("Enter the id of the lecturer: ");
                        int lectuereId = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter the degree level of the lecturer (professor,doctor,first_diploma,second_diploma): ");
                        while (true) {
                            try{
                                degreeLevelName = DegreeLevel.IsValidInput(scanner.nextLine());
                                break;

                            }
                            catch(CustomException e) {
                                System.out.println(e.getMessage());
                                System.out.print("Enter the degree level of the lecturer (professor,doctor,first_diploma,second_diploma): ");
                            }
                        }
                        DegreeLevel degreeLevel = DegreeLevel.valueOf(degreeLevelName);
                        System.out.print("Enter the Degree name of the lecturer: ");
                        String degreeName = scanner.nextLine();
                        System.out.print("Enter the wage of the lecturer: ");
                        double wage = scanner.nextDouble();
                        scanner.nextLine();
                        college.CreateLecturer(lecturerName,lectuereId,degreeLevel,degreeName,wage);
                        break;
                    }
                    catch (CustomException e) {
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("if you and to exit to the menu enter 0 else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                        System.out.println("please try again: ");
                    }
                }
                System.out.println("Lecturer " + lecturerName + " added to the college!");
            } else if (option == 2) {
                String headName = "";
                Committee committee=null;
                String committeeName="";
                while (true) {
                    try {
                        System.out.print("Enter the name of the committee: ");
                        committeeName = scanner.nextLine();
                        System.out.print("Enter the name of the head of the committee: ");
                        headName = scanner.nextLine();
                        committee = new Committee(committeeName, college.GetLecturerByLecturerName(headName));
                        System.out.println();
                        college.AddCommittee(committee);
                        break;
                    }
                    catch (CustomException e){
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("if you and to exit to the menu enter 0 else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                    }
                }
                System.out.println("Committee " + committeeName + " added to the college!");
            } else if (option == 3) {
                String lecturerName = "";
                String committeeName="";
                while (true) {
                    try {
                        System.out.print("Enter the name of the lecturer: ");
                        lecturerName = scanner.nextLine();
                        System.out.print("Enter the name of the committee: ");
                        committeeName = scanner.nextLine();
                        college.AddLecturerToCommittee(committeeName, lecturerName);
                        break;
                    }
                    catch (CustomException e){
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("if you and to exit to the menu enter 0 else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                        System.out.println("Please choose again : ");
                    }
                }
                System.out.println("The lecturer " + lecturerName + " added to "+committeeName+" committee!");

            } else if (option == 4) {
                String lecturerName = "";
                String committeeName="";
                while (true) {
                    try {
                        System.out.print("Enter the name of the committee: ");
                        committeeName = scanner.nextLine();
                        System.out.print("Enter the name of the Lecturer: ");
                        lecturerName = scanner.nextLine();
                        System.out.println();
                        college.ReplaceHeadOfCommittee(committeeName, lecturerName);
                        break;
                    }
                    catch (CustomException e){
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("if you and to exit to the menu enter 0 else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                        System.out.println("Please choose again : ");
                    }
                }
                System.out.println(lecturerName+" is now the head of committee "+committeeName+"!");
            } else if (option == 5) {
                String lecturerName = "";
                String committeeName="";
                while (true) {
                    try {
                        System.out.print("Enter the name of the lecturer: ");
                        lecturerName = scanner.nextLine();
                        System.out.print("Enter the name of the committee: ");
                        committeeName = scanner.nextLine();
                        college.RemoveLecturerFromCommittee(committeeName, lecturerName);
                        break;
                    }
                    catch ( CustomException e){
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("if you and to exit to the menu enter 0 else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                        System.out.println("Please choose again : ");
                    }
                }
                System.out.println("The lecturer " + lecturerName + " removed  from "+committeeName+" committee!");
            } else if (option == 6) {
                String departmentName = "";
                int numberOfLecturers = 0;
                Department department=null;
                while (true) {
                    try {
                        System.out.print("Enter the name of the department: ");
                        departmentName = scanner.nextLine();
                        System.out.print("Enter the number of lecturers: ");
                        numberOfLecturers = scanner.nextInt();
                        scanner.nextLine();
                        department = new Department(departmentName, numberOfLecturers);
                        college.AddDepartment(department);
                        break;
                    }
                    catch (CustomException e){
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("if you and to exit to the menu enter 0 else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                        System.out.println("Please choose again : ");
                    }
                }
                System.out.println("Department " + departmentName + " added to the college!");
            } else if (option == 7) {
                System.out.print("The Average salaries of the college is: ");
                System.out.println(college.GetAverageWageOfLecturersInCollege());
            } else if (option == 8) {
                String departmentName = "";
                double averageSalary = 0;
                while (true) {
                    try {
                        System.out.print("Enter the name of the department: ");
                        departmentName = scanner.nextLine();
                        averageSalary = college.GetAverageWageOfLecturersInSpecificDepartment(departmentName);
                        break;
                    }
                    catch ( CustomException e){
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("if you and to exit to the menu enter 0 else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                        System.out.println("Please choose again : ");
                    }
                }
                System.out.println("Department " + departmentName + " average salary is: " + averageSalary);
            }
            else if (option == 9) {
                college.PrintAllLecturers();
            }
            else if (option == 10) {
                college.PrintAllCommittees();
            } else if (option == 11) {
                String departmentName = "";
                String lecturerName = "";
                while (true) {
                    try {
                        System.out.print("Enter the name of the lecturer: ");
                        lecturerName = scanner.nextLine();
                        System.out.print("Enter the name of the Department: ");
                        departmentName = scanner.nextLine();
                        college.AddLecturerToDepartment(departmentName, lecturerName);
                        break;
                    }
                    catch ( CustomException e){
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("if you and to exit to the menu enter 0 else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                        System.out.println("Please choose again : ");
                        System.out.println();
                    }
                }
                System.out.println("The lecturer " + lecturerName + " added to the "+departmentName+" department!");

            } else if (option == 12) {
                while (true){
                    try{
                        System.out.print("Enter the name of the first lecturer: ");
                        String firstLecturerName = scanner.nextLine();
                        System.out.println();
                        System.out.print("Enter the name of the second lecturer: ");
                        String secondLecturerName = scanner.nextLine();
                        int CompareAnswer=college.CompareBetweenHigherLectures(firstLecturerName, secondLecturerName);
                        switch (CompareAnswer){
                            case 1:
                                System.out.println("the First Lecturer have essays more then the second Lecturer");
                                break;
                            case 0:
                                System.out.println("the Lecturers are equal");
                                break;
                            case (-1):
                                System.out.println("the second Lecturer has essays then the first Lecturer");
                                break;
                        }
                        break;
                    }
                    catch (CustomException e){
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("if you and to exit to the menu enter 0 else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                    }
                }
            }
            else if (option == 13) {
                while (true) {
                    try {
                        System.out.print("Enter the name of the first Department: ");
                        String firstDepartment = scanner.nextLine();
                        System.out.println();
                        System.out.print("Enter the name of the second Department: ");
                        String secondDepartment = scanner.nextLine();
                        int CompareAnswer = college.CompareBetweenDepartments(firstDepartment, secondDepartment);
                        switch (CompareAnswer){
                            case 1:
                                System.out.println("the First Department have essays/Lecturers more then the second Department");
                                break;
                            case 0:
                                System.out.println("the Departments are equal");
                                break;
                            case (-1):
                                System.out.println("the second Department has essays/Lecturers more then the first Department");
                                break;
                        }
                        break;
                    } catch (CustomException e) {
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("if you and to exit to the menu enter 0 else enter any letter: ");
                        String outCheck = scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                    }
                }
            }
            else if (option == 14) {
                while (true) {
                    try {
                        System.out.print("Enter the name of the committee to clone: ");
                        String committeName = scanner.nextLine();
                        System.out.println();
                        college.CloneCommittee(committeName);
                        break;
                    } catch (CustomException e) {
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("if you and to exit to the menu enter 0 else enter any letter: ");
                        String outCheck = scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                    }
                }
            }
            else {
                System.out.println("Invalid Option.");
            }
            System.out.println();
            System.out.println(menu);
            System.out.print("Choose an option from the following menu: ");
            option = scanner.nextInt();
            scanner.nextLine();
        }
        System.out.println("Good bye!!");
        scanner.close();
    }
}