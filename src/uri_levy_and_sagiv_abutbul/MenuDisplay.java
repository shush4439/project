package uri_levy_and_sagiv_abutbul;

import java.util.Collection;

public class MenuDisplay {
    public void printMainMenu() {
        String mainMenu = 
                "0-exit \n" +
                "1-Add lecturer \n"+
                "2-Add committee \n"+
                "3-Assigning a Member to a committee \n"+
                "4-Update head of committee\n"+
                "5-Remove a Member from a committee\n"+
                "6-Add study department \n"+
                "7-Showing the average salaries of all lecturers at the college \n"+
                "8-Displaying the average salaries of all lecturers belonging to a specific department\n"+
                "9-View the full details of all lecturers\n"+
                "10-View full details of all committees\n"+
                "11-Assigning a Member to a department\n"+
                "12-Comparison between Dr./Professors based on the number of their articles\n"+
                "13-Comparison between Departments\n"+
                "14-Committee data duplication\n" +
                "15-Undo last action\n" +
                "Choose an option from the following menu: ";
        System.out.println(mainMenu);
    }

    public void printPromptExitMenu() {
        System.out.print("If you want to exit to the menu- enter 0. else enter any letter: ");
    }

    public void printPromptChooseAgain() {
        System.out.println("Please choose again: ");
    }

    public void printPromptRequestName(String target) {
        System.out.print("Enter the name of the " + target + ": ");
    }

    public void printPromptLecturerID() {
        System.out.print("Enter the id of the lecturer: ");
    }

    public void printPromptDegreeLevel(String target) {
        System.out.print("Enter " + target + " degree level (1. first diploma, 2. second diploma, 3. doctor, 4. professor): ");
    }

    public void printPromptLecturerWage() {
        System.out.print("Enter the lecturer's wage : ");
    }

    public void printPromptLecturerDegreeName() {
        System.out.print("Enter the lecturer's degree name: ");
    }

    public void printPromptAddTargetToTargetAcception(String added, String target) {
        System.out.println("The lecturer " + added + " added to " + target + "!");
    }

    public void printPromptHeadOfCommittee(String lecturer, String committee) {
        System.out.println(lecturer + " is now the head of committee " + committee +"!");
    }

    public void printPromptRemoveLecturerFromCommittee(String lecturer, String committee) {
        System.out.println("The lecturer " + lecturer + " removed from " + committee + " committee!");
    }

    public void printPromptAverageSalaryOfTarget(String target, double averageSalary) {
        System.out.print("The Average salaries of the " + target + " is: " + averageSalary);
    }

    public void printPromptCustomException(String message) {
        System.out.println("Error: " + message);
    }

    public void printPromptAddTargetToTargetAcception(String addedType, String addedName, String target) {
        System.out.println("The " + addedType + " "+ addedName + " added to " + target + "!");
    }

    public void printPromptComparisonBetweenTwo(int whosLarger, String type, String criterion) {
        if (whosLarger == 1) {
            System.out.println("The first " + type + " has more " + criterion + " then the second " + type + ".");
        }
        else if (whosLarger == -1 || whosLarger == 2) { 
            System.out.println("The second " + type + " has more " + criterion + " then the first " + type + ".");
        }
        else {
            System.out.println("Both " + type + "s have an equal number of " + criterion + ".");
        }
    }

    public void printAllLecturers(Collection<Lecturer> lecturers) {
        if (lecturers == null || lecturers.isEmpty()) {
            System.out.println("No lecturers in the college.");
            return;
        }
        for (Lecturer l : lecturers) {
            System.out.println(l);
            System.out.println("--------------------");
        }
    }

    public void printAllCommittees(Collection<Committee> committees) {
        if (committees == null || committees.isEmpty()) {
            System.out.println("No committees in the college.");
            return;
        }
        for (Committee c : committees) {
            System.out.println(c);
            System.out.println("--------------------");
        }
    }

    public void printUndoSuccess() {
        System.out.println("Undo action completed successfully!");
    }
}
