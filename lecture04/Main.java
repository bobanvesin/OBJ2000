package lecture04;


public class Main {
    public static void main(String[] args) {
        // Creating a Course instance for a major
        Course csCourse = new Course("Computer Science", "CS101", 4);

        // Creating Student instances with the Course instance for major
        Student student1 = new Student("Alice", 20, csCourse);
        Student student2 = new Student("Bob", 22); // Still allows for no major being declared

        // Printing student info
        student1.printStudentInfo();
        student2.printStudentInfo();

        // Additional Course instance to demonstrate course creation
        Course mathCourse = new Course("Introduction to Mathematics", "MATH101", 3);

        // Printing course info for demonstration
        csCourse.printCourseInfo();
        mathCourse.printCourseInfo();
        
        Contract c = new Contract(123, "sale of the house");
    }
}
