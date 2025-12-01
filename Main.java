package project_3;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Arrays;

public class Main {
    //Load from file
    private static RegistrationSystem system = new RegistrationSystem();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        
        System.out.println("\n--- Welcome to the Student Registration System (Project 3 / Lab 12) ---");
        System.out.println("--- Data loaded from file upon startup. ---");

        boolean running = true;
        while (running) {
            displayMenu();
            if (scanner.hasNextInt()) {
                int choice = scanner.nextInt();
                scanner.nextLine();

                try {
                    switch (choice) {
                        case 1: handleAddStudent(); break;
                        case 2: handleSetMarks(); break;
                        case 3: handleDisplayInfo(); break;
                        case 4: handleDisplayDetails(); break;
                        case 5: 
                            System.out.println("Saving data and exiting. Goodbye!"); 
                            system.saveData(); //Save
                            running = false; 
                            break;
                        default: System.out.println("Invalid choice. Please enter a number (1-5).");
                    }
                } catch (InputMismatchException e) {
                    System.err.println("Invalid input type. Please ensure you enter a number for the choice.");
                    scanner.nextLine(); 
                } catch (Exception e) {
                    System.err.println("An unexpected error occurred: " + e.getMessage());
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); //Non-Integer Input
            }
        }
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("");
        System.out.println("Menu:");
        System.out.println("1. Add New Student (Variable Courses)");
        System.out.println("2. Enter/Modify Marks for an Existing Student");
        System.out.println("3. Display Marks Info (Avg, Min, Max, P/F breakdown)");
        System.out.println("4. Display Full Student Details");
        System.out.println("5. Exit (Saves Data to file)");
        System.out.print("Enter your choice: ");
    }

    private static void handleAddStudent() {
        System.out.println("1. Add New Student ");
        System.out.print("Enter Student Name: ");
        String name = formatName(scanner.nextLine());

        System.out.print("Enter KKU ID Number:");
        String id = scanner.nextLine();
        
        int numCourses = 0;
        while (numCourses < 1) {
             System.out.print("Enter the **variable** number of courses (1 or more): ");
             try {
                 numCourses = scanner.nextInt();
                 if (numCourses < 1) System.out.println("Course count must be 1 or more.");
             } catch (InputMismatchException e) {
                 System.out.println("Invalid input. Please enter a number.");
                 scanner.nextLine(); //Invalid input
             }
        }
        scanner.nextLine(); 

        System.out.print("Is this a (1) Undergraduate or (2) Graduate student? Enter 1 or 2: ");
        int typeChoice = 0;
        try {
            typeChoice = scanner.nextInt();
            scanner.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("[ERROR]: Invalid input for type choice. Returning to menu.");
            scanner.nextLine();
            return;
        }

        Student newStudent = null;
        if (typeChoice == 1) {
            newStudent = new UndergradStudent(name, id, numCourses);
        } else if (typeChoice == 2) {
            newStudent = new GradStudent(name, id, numCourses);
        } else {
            System.out.println("[ERROR]: Invalid student type choice. Student not added.");
            return;
        }

        //Initial save to file
        system.addStudent(newStudent);
        System.out.println("Note: Marks are initialized to 0. Use Option 2 to enter them.");
    }
    
    private static void handleSetMarks() {
        System.out.println("2. Enter/Modify Marks");
        System.out.print("Enter KKU ID of student: ");
        String id = scanner.nextLine();

        Student student = system.getStudentById(id);
        if (student == null) {
            System.out.println("[ERROR]: Student with ID " + id + " not found.");
            return;
        }

        int numCourses = student.getNumCourses();
        System.out.println("Student found: " + student.getStudentName() + " (Courses: " + numCourses + ")");
        System.out.println("Enter " + numCourses + " marks (0-100) separated by spaces:");

        try {
            String marksLine = scanner.nextLine();
            String[] markStrings = marksLine.trim().split("\\s+");

            if (markStrings.length != numCourses) {
                System.out.println("[ERROR]: Expected " + numCourses + " marks but received " + markStrings.length + ".");
                return;
            }

            int[] newMarks = new int[numCourses];
            for (int i = 0; i < numCourses; i++) {
                int mark = Integer.parseInt(markStrings[i]);
                if (mark < 0 || mark > 100) {
                    System.out.println("[ERROR]: Mark " + mark + " is out of the valid range (0-100).");
                    return;
                }
                newMarks[i] = mark;
            }

            student.setMarks(newMarks);
            System.out.println("[SUCCESS]: Marks successfully updated for " + student.getStudentName() + ".");
            system.saveData(); //Save after modification
            
        } catch (NumberFormatException e) {
            System.out.println("[ERROR]: Invalid input. Marks must be entered as whole numbers.");
        } catch (Exception e) {
            System.out.println("[ERROR]: An unexpected error occurred while processing marks: " + e.getMessage());
        }
    }

    private static void handleDisplayInfo() {
        System.out.println("\n--- 3. Display Marks Info ---");
        System.out.print("Enter KKU ID of student: ");
        String id = scanner.nextLine();

        Student student = system.getStudentById(id);
        if (student == null) {
            System.out.println("[ERROR]: Student with ID " + id + " not found.");
            return;
        }

        System.out.println("\n--- Marks Information for " + student.getStudentName() + " (ID: " + student.getKkuId() + ") ---");
        System.out.println("Average Mark: " + String.format("%.2f", student.calculateAverage()));
        System.out.println("Maximum Mark: " + student.findMaxMark());
        System.out.println("Minimum Mark: " + student.findMinMark());
        
        System.out.println("\nMark breakdown (Pass >= " + student.getPassingMark() + "%):");
        for (int mark : student.getMarks()) {
            String status = student.isPassing(mark) ? "Pass" : "Fail";
            System.out.println("Mark: " + mark + " -> " + status);
        }
    }

    private static void handleDisplayDetails() {
        System.out.println("\n--- 4. Display Full Student Details ---");
        System.out.print("Enter KKU ID of student: ");
        String id = scanner.nextLine();

        Student student = system.getStudentById(id);
        if (student == null) {
            System.out.println("[ERROR]: Student with ID " + id + " not found.");
            return;
        }

        system.displayStudentDetails(student);
    }
    
    //Consistent format
    private static String formatName(String name) {
        if (name == null || name.isEmpty()) return "";
        //Trim + Capitalize
        String trimmed = name.trim();
        if (trimmed.length() > 0) {
            return trimmed.substring(0, 1).toUpperCase() + trimmed.substring(1).toLowerCase();
        }
        return trimmed;
    }
}