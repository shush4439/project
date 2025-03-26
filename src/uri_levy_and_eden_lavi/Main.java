package uri_levy_and_eden_lavi;

import java.util.Scanner;
//אורי לוי ועדן לביא
public class Main {
    final static int ARRMAGNIFIER= 2;
    static int PlaceForlecturer=0;
    static int PlaceForcommittee=0;
    static int PlaceForstudyDepartment=0;
    public static  void PrintArray(String[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length-1; i++) {
            if (arr[i]!=null &&i!=0) {
                System.out.print(", "+arr[i]);
            }
            else if (i==0){
                System.out.print(arr[i]);
            }
        }
        if (arr[arr.length-1]!=null) {
            System.out.print(arr[arr.length - 1]);
        }
        System.out.println("]");
    }
    public  static  boolean IsInArray(String[] arr, String name){
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]!=null && arr[i].equals(name)) {
                return true;
            }
        }
        return false;
    }
    public  static  String[] AddToArr(String[] arr, String name,int PlaceToInsert){
        if (PlaceToInsert<arr.length&&arr[PlaceToInsert]==null) {
            arr[PlaceToInsert++]=name;
            return arr;
        }
        String[] updateArr = new String[arr.length*ARRMAGNIFIER];
        for (int i = 0; i < arr.length; i++) {
            updateArr[i] = arr[i];
        }
        updateArr[PlaceToInsert++]=name;
        arr=updateArr;
        return arr;
    }
    public static void main(String[] args) {
        // אורי לוי ועדן לביא
        String[] lecturers=new String[10];
        String[] committees=new String[10];
        String[] studyDepartments=new String[10];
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
        System.out.print("choose an option from the following menu :");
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
                lecturers = AddToArr(lecturers, lecturerName,PlaceForlecturer++);
                System.out.println("lecturer " + lecturerName + " added to the list!");
            } else if (option == 2) {
                System.out.print("Enter the name of the committee: ");
                String committeeName = scanner.nextLine();
                while (IsInArray(committees, committeeName)) {
                    System.out.println("The committee " + committeeName + " is already in the list");
                    System.out.print("Enter the name of the committee: ");
                    committeeName = scanner.nextLine();
                }
                committees = AddToArr(committees, committeeName,PlaceForcommittee++);
                System.out.println("committee " + committeeName + " added to the list!");
            } else if (option == 3) {
                System.out.print("Enter the name of the study department: ");
                String studyDepartmentName = scanner.nextLine();
                while (IsInArray(studyDepartments, studyDepartmentName)) {
                    System.out.println("The study department " + studyDepartmentName + " is already in the list");
                    System.out.print("Enter the name of the study department: ");
                    studyDepartmentName = scanner.nextLine();
                }
                studyDepartments = AddToArr(studyDepartments, studyDepartmentName,PlaceForstudyDepartment++);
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
                //will add later
            } else if (option == 6) {
                //will add later
            } else if (option == 7) {
                System.out.print("the details of all lecturers : ");
                PrintArray(lecturers);
            } else if (option == 8) {
                System.out.print("the details of all committees : ");
                PrintArray(committees);
            } else {
                System.out.println("Invalid Option");
            }
            System.out.println(menu);
            System.out.print("choose an option from the following menu :");
            option = scanner.nextInt();
            scanner.nextLine();
        }
        System.out.println("Good bye!!");
        scanner.close();
    }
}