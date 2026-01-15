package Lecture9Inheritance;


// Main class to demonstrate all OO principles in action
public class UniversityApp {
    public static void main(String[] args) {
        // Create instances using polymorphism (Employee references)
        Employee[] staff = new Employee[4];
        staff[0] = new Employee("Generic Employee", 100);
        staff[1] = new Professor("Dr. Smith", 101, "Physics");
        staff[2] = new TeachingAssistant("Alice", 102, 10);
        staff[3] = new StudentAdvisor("Mr. Lee", 103, 30);

        // Loop through and demonstrate polymorphic behavior
        for (Employee e : staff) {
            e.showDetails();
            e.performDuties();
            System.out.println();
        }
    }
}
