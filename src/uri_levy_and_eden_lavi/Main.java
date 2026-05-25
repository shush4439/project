package uri_levy_and_eden_lavi;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Scanner;
//אורי לוי ושגיב אבוטבול
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter college name : ");
        String collegeName = scanner.nextLine();
        College college = College.GetCollege(collegeName);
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
        System.out.println();
        System.out.print("Choose an option from the following menu: ");
        String option = scanner.next();
        scanner.nextLine();
        while (!option.equals("0")) {
            if (option.equals("1")) {
                Lecturer lecturer=null;
                String degreeLevelName="";
                String lecturerName="";
                boolean success=false;
                while (true) {
                    try {
                        System.out.print("Enter the name of the lecturer: ");
                        lecturerName = scanner.nextLine();
                        System.out.print("Enter the id of the lecturer: ");
                        int lecturerId = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter the lecturer's degree level (1. first diploma, 2. second diploma, 3. doctor, 4. professor): ");
                        while (true) {
                            try{
                                degreeLevelName = DegreeLevel.IsValidInput(scanner.nextLine());
                                break;

                            }
                            catch(CustomException e) {
                                System.out.println(e.getMessage());
                                System.out.print("Enter the lecturer's degree level (1. first diploma, 2. second diploma, 3. doctor, 4. professor): ");
                            }
                        }
                        DegreeLevel degreeLevel = DegreeLevel.valueOf(degreeLevelName);
                        System.out.print("Enter the lecturer's degree name : ");
                        String degreeName = scanner.nextLine();
                        System.out.print("Enter the lecturer's wage : ");
                        double wage = scanner.nextDouble();
                        scanner.nextLine();
                        college.CreateLecturer(lecturerName,lecturerId,degreeLevel,degreeName,wage);
                        success=true;
                        break;
                    }
                    catch (CustomException e) {
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("If you want to exit to the menu- enter 0. else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                        System.out.println("Please choose again : ");
                        System.out.println();
                    }
                }
                if (success){
                    System.out.println("Lecturer " + lecturerName + " added to the college!");
                }
            } else if (option.equals("2")) {
                String degreeLevelName="";
                String headName = "";
                Committee committee=null;
                String committeeName="";
                boolean success=false;
                while (true) {
                    try {
                        System.out.print("Enter the name of the committee: ");
                        committeeName = scanner.nextLine();
                        System.out.print("Enter the name of the head of the committee: ");
                        headName = scanner.nextLine();
                        System.out.print("Enter the committee's degree level (1. first diploma, 2. second diploma, 3. doctor, 4. professor): ");
                        while (true) {
                            try{
                                degreeLevelName = DegreeLevel.IsValidInput(scanner.nextLine());
                                break;

                            }
                            catch(CustomException e) {
                                System.out.println(e.getMessage());
                                System.out.print("Enter the lecturer's degree level (1. first diploma, 2. second diploma, 3. doctor, 4. professor): ");
                            }
                        }
                        DegreeLevel degreeLevel = DegreeLevel.valueOf(degreeLevelName);
                        committee = new Committee(committeeName, college.getLecturersOfCollege().get(headName),degreeLevel);
                        System.out.println();
                        college.AddCommittee(committee);
                        success=true;
                        break;
                    }
                    catch (CustomException e){
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("If you want to exit to the menu- enter 0. else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                        System.out.println("Please choose again : ");
                        System.out.println();
                    }
                }
                if (success) {
                    System.out.println("Committee " + committeeName + " added to the college!");
                }
            } else if (option.equals("3")) {
                String lecturerName = "";
                String committeeName="";
                boolean success = false;
                while (true) {
                    try {
                        System.out.print("Enter the name of the lecturer: ");
                        lecturerName = scanner.nextLine();
                        System.out.print("Enter the name of the committee: ");
                        committeeName = scanner.nextLine();
                        college.AddLecturerToCommittee(committeeName, lecturerName);
                        success = true;
                        break;
                    }
                    catch (CustomException e){
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("If you want to exit to the menu- enter 0. else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                        System.out.println("Please choose again : ");
                        System.out.println();
                    }
                }
                if (success) {
                    System.out.println("The lecturer " + lecturerName + " added to "+committeeName+" committee!");
                }

            } else if (option.equals("4")) {
                String lecturerName = "";
                String committeeName="";
                boolean success = false;
                while (true) {
                    try {
                        System.out.print("Enter the name of the committee: ");
                        committeeName = scanner.nextLine();
                        System.out.print("Enter the name of the Lecturer: ");
                        lecturerName = scanner.nextLine();
                        System.out.println();
                        college.ReplaceHeadOfCommittee(committeeName, lecturerName);
                        success = true;
                        break;
                    }
                    catch (CustomException e){
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("If you want to exit to the menu- enter 0. else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                        System.out.println("Please choose again : ");
                        System.out.println();
                    }
                }
                if (success) {
                    System.out.println(lecturerName+" is now the head of committee "+committeeName+"!");
                }
            } else if (option.equals("5")) {
                String lecturerName = "";
                String committeeName="";
                boolean success = false;
                while (true) {
                    try {
                        System.out.print("Enter the name of the lecturer: ");
                        lecturerName = scanner.nextLine();
                        System.out.print("Enter the name of the committee: ");
                        committeeName = scanner.nextLine();
                        college.RemoveLecturerFromCommittee(committeeName, lecturerName);
                        success = true;
                        break;
                    }
                    catch ( CustomException e){
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("If you want to exit to the menu- enter 0. else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                        System.out.println("Please choose again : ");
                        System.out.println();
                    }
                }
                if (success) {
                    System.out.println("The lecturer " + lecturerName + " removed from "+committeeName+" committee!");
                }
            } else if (option.equals("6")) {
                String departmentName = "";
                int numberOfLecturers = 0;
                Department department=null;
                boolean success = false;
                while (true) {
                    try {
                        System.out.print("Enter the name of the department: ");
                        departmentName = scanner.nextLine();
                        System.out.print("Enter the number of students: ");
                        numberOfLecturers = scanner.nextInt();
                        scanner.nextLine();
                        department = new Department(departmentName, numberOfLecturers);
                        college.AddDepartment(department);
                        success = true;
                        break;
                    }
                    catch (CustomException e){
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("If you want to exit to the menu- enter 0. else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                        System.out.println("Please choose again : ");
                        System.out.println();
                    }
                }
                if (success) {
                    System.out.println("Department " + departmentName + " added to the college!");
                }
            } else if (option.equals("7")) {
                System.out.print("The Average salaries of the college is: ");
                System.out.println(college.GetAverageWageOfLecturersInCollege());
            } else if (option.equals("8")) {
                String departmentName = "";
                double averageSalary = 0;
                boolean success = false;
                while (true) {
                    try {
                        System.out.print("Enter the name of the department: ");
                        departmentName = scanner.nextLine();
                        averageSalary = college.GetAverageWageOfLecturersInSpecificDepartment(departmentName);
                        success = true;
                        break;
                    }
                    catch ( CustomException e){
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("If you want to exit to the menu- enter 0. else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                        System.out.println("Please choose again : ");
                        System.out.println();
                    }
                }
                if (success) {
                    System.out.println("Department " + departmentName + " average salary is: " + averageSalary);
                }
            }
            else if (option.equals("9")) {
                college.PrintAllLecturers();
            }
            else if (option.equals("10")) {
                college.PrintAllCommittees();
            } else if (option.equals("11")) {
                String departmentName = "";
                String lecturerName = "";
                boolean success = false;
                while (true) {
                    try {
                        System.out.print("Enter the name of the lecturer: ");
                        lecturerName = scanner.nextLine();
                        System.out.print("Enter the name of the Department: ");
                        departmentName = scanner.nextLine();
                        college.AddLecturerToDepartment(departmentName, lecturerName);
                        success = true;
                        break;
                    }
                    catch ( CustomException e){
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("If you want to exit to the menu- enter 0. else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                        System.out.println("Please choose again : ");
                        System.out.println();
                    }
                }
                if (success) {
                    System.out.println("The lecturer " + lecturerName + " added to the "+departmentName+" department!");
                }
            } else if (option.equals("12")) {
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
                                System.out.println("The first lecturer has more essays then the second lecturer.");
                                break;
                            case 0:
                                System.out.println("Equal number of essays.");
                                break;
                            case (-1):
                                System.out.println("The second lecturer has more essays then the first lecturer.");
                                break;
                        }
                        break;
                    }
                    catch (CustomException e){
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("If you want to exit to the menu- enter 0. else enter any letter: ");
                        String outCheck=scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                    }
                }
            }
            else if (option.equals("13")) {
                while (true) {
                    try {
                        System.out.print("Enter the name of the first department: ");
                        String firstDepartment = scanner.nextLine();
                        System.out.println();
                        System.out.print("Enter the name of the second department: ");
                        String secondDepartment = scanner.nextLine();
                        String CompareAnswer = college.CompareBetweenDepartments(firstDepartment, secondDepartment);
                        System.out.println(CompareAnswer);
                        break;
                    } catch (CustomException e) {
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("If you want to exit to the menu- enter 0. else enter any letter: ");
                        String outCheck = scanner.nextLine();
                        if (outCheck.equals("0")) {
                            break;
                        }
                    }
                }
            }
            else if (option.equals("14")) {
                while (true) {
                    try {
                        System.out.print("Enter the name of the committee to clone: ");
                        String committeeName = scanner.nextLine();
                        System.out.println();
                        college.CloneCommittee(committeeName);
                        System.out.println("committee " + committeeName + " cloned.");
                        break;
                    } catch (CustomException e) {
                        System.out.println();
                        System.out.println(e.getMessage());
                        System.out.print("If you want to exit to the menu- enter 0. else enter any letter: ");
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
            System.out.println();
            System.out.print("Choose an option from the following menu: ");
            option = scanner.next();
            scanner.nextLine();
        }
        try {
            File folder = new File("src/uri_levy_and_eden_lavi/College_Files");
            folder.mkdir();
            File file = new File(folder, collegeName);
            FileOutputStream fos = new FileOutputStream(file);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(college);
        }
        catch (Exception e){
            System.out.println("Error not found");
        }
        System.out.println("Good bye!!");
        scanner.close();
    }
}