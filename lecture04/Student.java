package lecture04;

public class Student {
    // Fields
    private String name;
    private int age;
    private Course major; // Major is now of type Course

    // Constructor 1
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
        this.major = null; // No major assigned
    }

    // Constructor 2
    public Student(String name, int age, Course major) {
        this.name = name;
        this.age = age;
        this.major = major;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Course getMajor() {
        return major;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setMajor(Course major) {
        this.major = major;
    }

    // Method to print student information
    public void printStudentInfo() {
        String majorInfo = (major != null) ? major.getCourseName() : "Undeclared";
        System.out.println("Student Name: " + name + ", Age: " + age + ", Major: " + majorInfo);
    }
}
