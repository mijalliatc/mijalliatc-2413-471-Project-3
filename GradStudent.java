package project_3;

//Concrete class for Graduate Student, Passing Mark = 80
public class GradStudent extends Student {

    private static final int PASSING_MARK = 80;

    //Constructor for variable courses
    public GradStudent(String studentName, String kkuId, int numCourses) {
        super(studentName, kkuId, numCourses);
    }

    //I/O Constructor
    public GradStudent(String studentName, String kkuId, int[] marks) {
        super(studentName, kkuId, marks);
    }
    
    @Override
    public int getPassingMark() {
        return PASSING_MARK;
    }

    //Passing Mark is >= 80
    @Override
    public boolean isPassing(int mark) {
        return mark >= PASSING_MARK;
    }
}