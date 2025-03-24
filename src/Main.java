//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
//אורי לוי ועדן לביא
public class Main {
    public static  void PrintArray(String[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length-1; i++) {
            System.out.print(arr[i] + ", ");
        }
        System.out.println(arr[arr.length-1]+"]");
    }
    public  static  boolean IsInArray(String[] arr, String name){
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(name)) {
                return true;
            }
        }
        return false;
    }
    public  static  String[] AddToArr(String[] arr, String name){
        String[] updateArr = new String[arr.length+1];
        for (int i = 0; i < arr.length; i++) {
            updateArr[i] = arr[i];
        }
        updateArr[arr.length]=name;
        return updateArr;
    }
    public static void main(String[] args) {
        String[] lecturers=new String[0];
        String[] committees=new String[0];
        String[] studyDepartments=new String[0];
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter college name : ");
        String collegeName = scanner.nextLine();
        String menu="0-exit \n" +
                "1-Add lecturer \n"+
                "2-Add committee \n"+
                "3-Add study department \n"+
                "4-Assigning a lecturer to a committee\n"+
                "5-Showing average lecturer salaries \n"+
                "6-Showing average lecturer salaries that belongs to a specific committee \n"+
                "7-View details of all lecturers \n"+
                "8-View details of all committees";
        System.out.println(menu);
        System.out.print("choose an option :");
        int option = scanner.nextInt();
        scanner.nextLine();
        while (option != 0) {
            if (option == 1) {
                System.out.print("Enter the name of the lecturer: ");
                String lecturerName = scanner.nextLine();
                while (IsInArray(lecturers, lecturerName)) {
                    System.out.println("The lecturer " + lecturerName + " is already in the list");
                    System.out.print("Enter the name of the lecturer: ");
                    lecturerName = scanner.nextLine();
                }
                lecturers = AddToArr(lecturers, lecturerName);
                System.out.println("lecturer " + lecturerName + " added to the list!");
            } else if (option == 2) {
                System.out.print("Enter the name of the committee: ");
                String committeeName = scanner.nextLine();
                while (IsInArray(committees, committeeName)) {
                    System.out.println("The committee " + committeeName + " is already in the list");
                    System.out.print("Enter the name of the committee: ");
                    committeeName = scanner.nextLine();
                }
                committees = AddToArr(committees, committeeName);
                System.out.println("committee " + committeeName + " added to the list!");
            } else if (option == 3) {
                System.out.print("Enter the name of the study department: ");
                String studyDepartmentName = scanner.nextLine();
                while (IsInArray(studyDepartments, studyDepartmentName)) {
                    System.out.println("The study department " + studyDepartmentName + " is already in the list");
                    System.out.print("Enter the name of the study department: ");
                    studyDepartmentName = scanner.nextLine();
                }
                studyDepartments = AddToArr(studyDepartments, studyDepartmentName);
                System.out.println("study department " + studyDepartmentName + " added to the list!");

            } else if (option == 4) {
                System.out.print("Enter the name of the lecturer: ");
                String lecturerName = scanner.nextLine();
                System.out.print("Enter the name of the committee: ");
                String committeeName = scanner.nextLine();
                if (!IsInArray(lecturers, lecturerName)) {
                    System.out.println("The lecturer " + lecturerName + " is not in the list");
                }
                if (!IsInArray(committees, committeeName)) {
                    System.out.println("The committee " + committeeName + " is not in the list");
                }
            } else if (option == 5) {

            } else if (option == 6) {

            } else if (option == 7) {
                PrintArray(lecturers);
            } else if (option == 8) {
                PrintArray(committees);
            } else {
                System.out.println("Invalid Option");
            }
            System.out.println(menu);
            System.out.print("choose an option :");
            option = scanner.nextInt();
            scanner.nextLine();
        }
        System.out.println("Good bye!!");
        scanner.close();
    }
}