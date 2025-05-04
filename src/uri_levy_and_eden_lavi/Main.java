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
                "11-Assigning a lecturer to a department\n";
        System.out.println(menu);
        System.out.print("Choose an option from the following menu: ");
        int option = scanner.nextInt();
        scanner.nextLine();
        while (option != 0) {
            if (option == 1) {
                Lecturer lecturer=null;
                String lecturerName="";
                int loop = 0;
                while (!college.AddLecturer(lecturer)) {
                    loop++;
                    if (loop>1){
                        System.out.println();
                        System.out.println("A lecturer with this name already exists in this college, please choose another one: ");
                        System.out.println();
                    }
                    System.out.print("Enter the name of the lecturer: ");
                    lecturerName = scanner.nextLine();
                    System.out.print("Enter the id of the lecturer: ");
                    int lectuereId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter the degree level of the lecturer (professor,doctor,first_diploma,second_diploma): ");
                    String degreeLevelName = DegreeLevel.IsValidInput(scanner.nextLine());
                    while (degreeLevelName==null) {
                        System.out.println("Your input isn't a valid degree level, please choose another one: ");
                        System.out.print("Enter the degree level of the lecturer (professor,doctor,first_diploma,second_diploma): ");
                        degreeLevelName = DegreeLevel.IsValidInput(scanner.nextLine());
                    }
                    DegreeLevel degreeLevel = DegreeLevel.valueOf(degreeLevelName);
                    System.out.print("Enter the Degree name of the lecturer: ");
                    String degreeName = scanner.nextLine();
                    System.out.print("Enter the wage of the lecturer: ");
                    double wage = scanner.nextDouble();
                    scanner.nextLine();
                    lecturer = new Lecturer(lecturerName, lectuereId, degreeLevel, degreeName, wage);
                }
                System.out.println("Lecturer " + lecturerName + " added to the college!");
            } else if (option == 2) {
                String headName = "";
                Committee committee=null;
                String committeeName="";
                int loop = 0;
                while (!college.AddCommittee(committee)) {
                    loop++;
                    if (loop>1){
                        System.out.println("There has been an error while adding a committee to the college:");
                        System.out.println("1. The lecturer does not meet the criteria or doesn't exist in this college.");
                        System.out.println("2. The name of committee already exists.");
                        System.out.println("Please choose another one: ");
                        System.out.println();
                    }
                    System.out.print("Enter the name of the committee: ");
                    committeeName = scanner.nextLine();
                    System.out.print("Enter the name of the head of the committee: ");
                    headName= scanner.nextLine();
                    committee=new Committee(committeeName,college.GetLecturerByLecturerName(headName));
                    System.out.println();
                }
                System.out.println("Committee " + committeeName + " added to the college!");
            } else if (option == 3) {
                String lecturerName = "";
                String committeeName="";
                int loop = 0;
                while (!college.AddLecturerToCommittee(committeeName, lecturerName)) {
                    loop++;
                    if (loop>1){
                        System.out.println();
                        System.out.println("There has been an error while adding a committee to the college:");
                        System.out.println("1. The lecturer does not exist in this college.");
                        System.out.println("2. The lecturer already exists in this committee.");
                        System.out.println("3. The lecturer is the head of the committee.");
                        System.out.println("4. The committee doesn't exist in this college.");
                        System.out.println("Please choose another one: ");
                        System.out.println();
                    }
                    System.out.print("Enter the name of the lecturer: ");
                    lecturerName = scanner.nextLine();
                    System.out.print("Enter the name of the committee: ");
                    committeeName = scanner.nextLine();
                }
                System.out.println("The lecturer " + lecturerName + " added to "+committeeName+" committee!");

            } else if (option == 4) {
                String lecturerName = "";
                String committeeName="";
                int loop = 0;
                while (!college.ReplaceHeadOfCommittee(committeeName, lecturerName)) {
                    loop++;
                    if (loop>1){
                        System.out.println();
                        System.out.println("There has been an error while adding a committee to the college:");
                        System.out.println("1. The lecturer does not exist in this college.");
                        System.out.println("2. The lecturer does not meet the criteria.");
                        System.out.println("3. The committee doesn't exist in this college.");
                        System.out.println("Please choose another one: ");
                        System.out.println();
                    }
                    System.out.print("Enter the name of the committee: ");
                    committeeName = scanner.nextLine();
                    System.out.print("Enter the name of the Lecturer: ");
                    lecturerName = scanner.nextLine();
                    System.out.println();
                }
                System.out.println(lecturerName+" is now the head of committee "+committeeName+"!");
            } else if (option == 5) {
                String lecturerName = "";
                String committeeName="";
                int loop = 0;
                while (!college.RemoveLecturerFromCommittee(committeeName, lecturerName)) {
                    loop++;
                    if (loop>1){
                        System.out.println();
                        System.out.println("There has been an error while adding a committee to the college:");
                        System.out.println("1. The lecturer does not exist in this college/committee.");
                        System.out.println("2. The committee doesn't exist in this college.");
                        System.out.println("Please choose another one: ");
                        System.out.println();
                    }
                    System.out.print("Enter the name of the lecturer: ");
                    lecturerName = scanner.nextLine();
                    System.out.print("Enter the name of the committee: ");
                    committeeName = scanner.nextLine();
                }
                System.out.println("The lecturer " + lecturerName + " removed  from "+committeeName+" committee!");
            } else if (option == 6) {
                String departmentName = "";
                int numberOfLecturers = 0;
                Department department=null;
                int loop = 0;
                while (!college.AddDepartment(department)) {
                    loop++;
                    if (loop>1){
                        System.out.println();
                        System.out.println("There has been an error while adding a committee to the college:");
                        System.out.println("1. The number of lecturers is invalid.");
                        System.out.println("2. The name of department already exists.");
                        System.out.println("Please choose another one: ");
                        System.out.println();
                    }
                    System.out.print("Enter the name of the department: ");
                    departmentName = scanner.nextLine();
                    System.out.print("Enter the number of lecturers: ");
                    numberOfLecturers = scanner.nextInt();
                    scanner.nextLine();
                    if(numberOfLecturers>=0){
                        department = new Department(departmentName,numberOfLecturers);
                    }
                }
                System.out.println("Department " + departmentName + " added to the college!");
            } else if (option == 7) {
                System.out.print("The Average salaries of the college is: ");
                System.out.println(college.GetAverageWageOfLecturersInCollege());
            } else if (option == 8) {
                String departmentName = "";
                double averageSalary = -1;
                int loop = 0;
                while (averageSalary <0) {
                    loop++;
                    if (loop>1){
                        System.out.println();
                        System.out.println("This department doesn't exist in this college, please choose another one: ");
                        System.out.println();
                    }
                    System.out.print("Enter the name of the department: ");
                    departmentName = scanner.nextLine();
                    averageSalary=college.GetAverageWageOfLecturersInSpecificDepartment(departmentName);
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
                int loop = 0;
                while (!college.AddLecturerToDepartment(departmentName, lecturerName)) {
                    loop++;
                    if (loop>1){
                        System.out.println();
                        System.out.println("There has been an error while adding a committee to the college:");
                        System.out.println("1. The lecturer does not exist in this college.");
                        System.out.println("2. The lecturer already exists in this department.");
                        System.out.println("3. The department doesn't exist in this college.");
                        System.out.println("Please choose another one: ");
                        System.out.println();
                    }
                    System.out.print("Enter the name of the lecturer: ");
                    lecturerName = scanner.nextLine();
                    System.out.print("Enter the name of the Department: ");
                    departmentName = scanner.nextLine();
                }
                System.out.println("The lecturer " + lecturerName + " added to the "+departmentName+" department!");

            } else {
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