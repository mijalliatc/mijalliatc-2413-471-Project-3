package project_3;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

//Collection of student objects with I/O

public class RegistrationSystem {
    
    private static final String DATA_FILE = "student_data.txt";
    
    private List<Student> students;

    public RegistrationSystem() {
        this.students = new ArrayList<>();
        //Read when software starts
        loadData(); 
    }

    //New logic for file I/O
    
    public void saveData() {
        System.out.println("[INFO]: Saving " + students.size() + " records to " + DATA_FILE);
        try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_FILE))) {
            for (Student student : students) {
                writer.println(student.toFileString()); 
            }
            System.out.println("[SUCCESS]: Data saved successfully.");
        } catch (IOException e) {
            System.err.println("[ERROR]: Could not save data to file: " + e.getMessage());
        }
    }

    //Read from external file
    private void loadData() {
        System.out.println("[INFO]: Attempting to load data from " + DATA_FILE);
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            System.out.println("[INFO]: Data file not found. Starting with empty system.");
            return;
        }

        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                Student student = createStudentFromFileLine(line);
                if (student != null) {
                    this.students.add(student);
                }
            }
            System.out.println("[SUCCESS]: Loaded " + students.size() + " student records.");
        } catch (FileNotFoundException e) {
            System.err.println("[ERROR]: File not found during loading: " + e.getMessage());
        } catch (Exception e) {
             System.err.println("[ERROR]: An error occurred during file processing: " + e.getMessage());
        }
    }
    
    //Helper method
    private Student createStudentFromFileLine(String line) {
        String[] parts = line.split(",");
        if (parts.length < 3) return null; //At least 3 parameters

        String type = parts[0];
        String id = parts[1];
        String name = parts[2];
        
        //Get marks
        int[] marks = new int[parts.length - 3];
        for (int i = 0; i < marks.length; i++) {
            try {
                marks[i] = Integer.parseInt(parts[i + 3].trim());
            } catch (NumberFormatException e) {
                System.err.println("[WARNING]: Invalid mark data found for student " + id + ". Skipping student.");
                return null;
            }
        }
        
        //I/O Constructor
        if (type.equals("UndergradStudent")) {
            return new UndergradStudent(name, id, marks);
        } else if (type.equals("GradStudent")) {
            return new GradStudent(name, id, marks);
        }
        
        System.err.println("[WARNING]: Unknown student type: " + type + ". Skipping record.");
        return null;
    }


    //This was modified for variable courses

    public void addStudent(Student student) {
        if (getStudentById(student.getKkuId()) != null) {
            System.out.println("[ERROR]: Student with ID " + student.getKkuId() + " already exists.");
            return;
        }
        this.students.add(student);
        System.out.println("[SUCCESS]: " + student.getClass().getSimpleName() + " " + student.getStudentName() + " added successfully.");
        saveData(); //Save after adding
    }

    public Student getStudentById(String kkuId) {
        for (Student student : students) {
            if (student.getKkuId().equals(kkuId)) {
                return student;
            }
        }
        return null;
    }

    public void displayStudentDetails(Student student) {
        int[] marks = student.getMarks();
        double avg = student.calculateAverage();
        int min = student.findMinMark();
        int max = student.findMaxMark();

        System.out.println("Student Details Report");
        System.out.println("Name: " + student.getStudentName());
        System.out.println("KKU ID: " + student.getKkuId());
        System.out.println("Type: " + student.getClass().getSimpleName());
        System.out.println("No. of Courses: " + student.getNumCourses());
        System.out.println("Passing Grade: " + student.getPassingMark() + "%");
        System.out.println("");
        
        System.out.printf("Crs   Mark  P/F   Avg: %.2f%n", avg);
        System.out.println("");
        
        for (int i = 0; i < marks.length; i++) {
            String status = student.isPassing(marks[i]) ? "Pass" : "Fail";
            String note = "";
            if (marks[i] == max) note = "--    Max";
            else if (marks[i] == min) note = "--    Min";
            else note = "--";
            
            System.out.printf("%-4d %-5d %-5s %s%n", (i + 1), marks[i], status, note);
        }
        System.out.println("");
    }
}