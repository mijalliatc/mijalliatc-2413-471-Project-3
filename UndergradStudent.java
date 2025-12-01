package project_3;

//Concrete class for Graduate Student, Passing Mark = 60
public class UndergradStudent extends Student {

    private static final int PASSING_MARK = 60;

  //Constructor for variable courses
    public UndergradStudent(String studentName, String kkuId, int numCourses) {
        super(studentName, kkuId, numCourses);
    }

    //I/O constructor
    public UndergradStudent(String studentName, String kkuId, int[] marks) {
        super(studentName, kkuId, marks);
    }

    @Override
    public int getPassingMark() {
        return PASSING_MARK;
    }

    //Passing Mark is >= 60
    public boolean isPassing(int mark) {
        return mark >= PASSING_MARK;
    }
}