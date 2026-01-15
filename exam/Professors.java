package exam;

public class Professors extends Employees {
    private String courseCode;
    private boolean isActive;

    // Constructor
    public Professors(int number, String firstName, String lastName, int age, String courseCode, boolean isActive) {
        super(number, firstName, lastName, age); // Superclass constructor
        this.courseCode = courseCode;
        this.isActive = isActive;
    }

    // Additional getters
    public String getCourse() {
        return courseCode;
    }

    public boolean isActive() {
        return isActive;
    }

    @Override
    public void print() {
        super.print();
        System.out.println("Course Code: " + courseCode + ", Active: " + isActive);
    }
}




