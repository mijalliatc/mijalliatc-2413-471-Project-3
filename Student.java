package project_3;

import java.util.Arrays;
import java.util.Collections;

//Abstract class for all student objects
public abstract class Student {

    private String studentName;
    private String kkuId;
    private int[] marks; //Dynamic array

    //Passing MArk Constant (60 or 80)
    public abstract int getPassingMark();

    public Student(String studentName, String kkuId, int numCourses) {
        this.studentName = studentName;
        this.kkuId = kkuId;
        this.marks = new int[numCourses];
    }

    public Student(String studentName, String kkuId, int[] marks) {
        this.studentName = studentName;
        this.kkuId = kkuId;
        this.marks = marks;
    }

    public abstract boolean isPassing(int mark);

    public double calculateAverage() {
        if (marks == null || marks.length == 0) return 0.0;
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return (double) sum / marks.length;
    }

    public int findMaxMark() {
        if (marks == null || marks.length == 0) return 0;
        return Arrays.stream(marks).max().orElse(0);
    }

    public int findMinMark() {
        if (marks == null || marks.length == 0) return 0;
        return Arrays.stream(marks).min().orElse(0);
    }
    
    public String toFileString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.getClass().getSimpleName()).append(",");
        sb.append(kkuId).append(",").append(studentName).append(",");
        
        for (int i = 0; i < marks.length; i++) {
            sb.append(marks[i]);
            if (i < marks.length - 1) {
                sb.append(",");
            }
        }
        return sb.toString();
    }
    

    public String getStudentName() { return studentName; }
    public String getKkuId() { return kkuId; }
    public int[] getMarks() { return marks; }
    public int getNumCourses() { return marks.length; }


    public void setMarks(int[] newMarks) {
        if (newMarks.length == this.marks.length) {
            this.marks = newMarks;
        } else {
            System.err.println("Error: The number of provided marks does not match the registered course count (" + this.marks.length + ").");
        }
    }
}