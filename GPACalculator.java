import java.util.ArrayList;
import java.util.Scanner;

public class GPACalculator{
    private Scanner input = new Scanner(System.in);
    private ArrayList<Integer> creditHours = new ArrayList<>();
    private ArrayList<String> classNames = new ArrayList<>();
    private ArrayList<String> letterGrades = new ArrayList<>();

    public static void main(String[] args){
        GPACalculator gpaCalculator = new GPACalculator();
        gpaCalculator.run();
    }

    private void run(){
        boolean running = true;
        while(running){
            System.out.println();
            System.out.println("Welcome to Sophia's GPA Calculator!");
            System.out.println("Please select an option 1-6 from the menu:");
            System.out.println("1. Add a class");
            System.out.println("2. Remove a class");
            System.out.println("3. View classes");
            System.out.println("4. Calculate GPA");
            System.out.println("5. Reset program");
            System.out.println("6. Exit");
            int choice;
            
            try {
                choice = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number of 1-6 from the menu");
                continue;
            }
            switch(choice){
                case 1-> addClass();
                case 2-> removeClass();
                case 3-> displayClasses();
                case 4-> displayResults();
                case 5-> resetProgram();
                case 6-> running = false;
                default-> System.out.println("Invalid option, Please try again");
            }
    }

    System.out.println("Thank you for using Sophia's GPA Calculator!");
    input.close();
}

private void addClass(){
    System.out.print("Enter class name: ");
        String name = input.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("Class name cannot be empty");
            return;
        }

        System.out.print("Enter credit hours: ");
        int credits;

        try {
            credits = Integer.parseInt(input.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a whole number.");
            return;
        }

        if (credits <= 0) {
            System.out.println("Credit hours must be positive");
            return;
        }

        System.out.print("Enter letter grade: ");
        String grade = input.nextLine().trim().toUpperCase();

        if (convertGrade(grade) == -1) {
            System.out.println("Invalid letter grade");
            return;
        }

        classNames.add(name);
        creditHours.add(credits);
        letterGrades.add(grade);

        System.out.println(name + " has been successfully added");
    }

private void removeClass(){
    if (classNames.isEmpty()) {
        System.out.println("No classes to remove");
        return;
    }

    displayClasses();
    System.out.print("Enter the number of the class to remove: ");
    int index;

    try{
        index = Integer.parseInt(input.nextLine()) - 1;
    } catch (NumberFormatException e) {
        System.out.println("Please enter a valid number.");
        return;
    }

    if (index >= 0 && index < classNames.size()) {
        String removedClass = classNames.get(index);
        classNames.remove(index);
        creditHours.remove(index);
        letterGrades.remove(index);
        System.out.println(removedClass + " has been removed");
    } else {
        System.out.println("Invalid class number");
        return;
    }
}

private void displayClasses(){
    if (classNames.isEmpty()) {
        System.out.println("No classes to display");
        return;
    }

    System.out.println("Your classes:");
    for (int i = 0; i < classNames.size(); i++) {
        System.out.println(
                (i + 1) + ". " + classNames.get(i)
                + " | Credits: " + creditHours.get(i)
                + " | Grade: " + letterGrades.get(i)
            );
    }
}
private double calculateGPA(){
    double totalPoints = 0;
    int totalCredits = 0;

    for (int i = 0; i < classNames.size(); i++) {
        double gradePoints = convertGrade(letterGrades.get(i));
        int credits = creditHours.get(i);
        totalPoints += gradePoints * credits;
        totalCredits += credits;
    }
if (totalCredits == 0) {
        return 0;
    }

    return totalPoints / totalCredits;
}

private int calculateTotalCredits(){
    int totalCredits = 0;
    for (int credits : creditHours) {
        totalCredits += credits;
    }
    return totalCredits;
}

private void displayResults(){
    if (classNames.isEmpty()) {
        System.out.println("Add classes before calculating GPA");
        return;
    }

    System.out.println("GPA Results");
    System.out.println("Total classes: " + classNames.size());
        System.out.println("Total credits: " + calculateTotalCredits());
        System.out.printf("Semester GPA: %.2f%n", calculateGPA());
}

    private void resetProgram(){
        classNames.clear();
        creditHours.clear();
        letterGrades.clear();
        System.out.println("Program has reset");
    }

    private double convertGrade(String grade){
        return switch(grade){
            case "A" -> 4.0;
            case "A-" -> 3.7;
            case "B+" -> 3.3;
            case "B" -> 3.0;
            case "B-" -> 2.7;
            case "C+" -> 2.3;
            case "C" -> 2.0;
            case "C-" -> 1.7;
            case "D+" -> 1.3;
            case "D" -> 1.0;
            case "D-" -> 0.7;
            case "F" -> 0.0;
            default -> -1; 
        };
    }
}