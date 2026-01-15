package examJune2024;

/**
 * Task 6. (35 points)
 *
 * The task is to create a Java program that supports the classification of employees
 * in an entertaining company. It must demonstrate use of:
 * - Inheritance (Actors and Directors extending CompanyEmployee)
 * - Encapsulation (private fields, getters/setters)
 * - Polymorphism (overriding methods, multiple print methods in Directors)
 *
 * ------------------------------------------------------------
 * Task Breakdown:
 *
 * Task 6.1: Create a Class Named CompanyEmployee (4 points)
 *   - Contains data fields: employee ID, first name, last name, and age.
 *   - Getter and setter methods for these fields.
 *
 * Task 6.2: Constructors for CompanyEmployee (3 points)
 *   - One constructor with arguments (ID, firstName, lastName).
 *   - Another constructor with arguments (ID, firstName, lastName, age).
 *
 * Task 6.3: Print Method for CompanyEmployee (3 points)
 *   - A method 'print' that outputs information about the employee
 *     (at least first name, last name, and age).
 *
 * Task 6.4: Create Two Subclasses: Actors and Directors (4 points)
 *   - Classes named Actors and Directors that extend CompanyEmployee.
 *
 * Task 6.5: Additional Fields in the Actors Subclass (1 point)
 *   - A field for the main genre the actor typically performs in.
 *   - A field for whether the actor is currently available for new roles.
 *
 * Task 6.6: Constructor for Actors (3 points)
 *   - An additional constructor that sets the two new fields
 *     plus the inherited fields via the superclass constructor.
 *
 * Task 6.7: Methods in Actors (3 points)
 *   - getGenre() returns the actor’s genre.
 *   - isAvailable() returns the actor’s availability for new roles.
 *
 * Task 6.8: Override Print Method in Actors (3 points)
 *   - Override the superclass print method to include the actor’s genre
 *     and availability in the printed output.
 *
 * Task 6.9: Additional Field in the Directors Subclass (2 points)
 *   - A String field to store the name of the last movie directed.
 *
 * Task 6.10: Polymorphic Print Methods in Directors (4 points)
 *   - One method (overrides print) prints only first name and last name.
 *   - Another method (e.g., printFullInfo) prints all available info,
 *     including the last movie directed.
 *
 * Task 6.11: Test Class with Main Method (5 points)
 *   - Create instances of one Actor and one Director and print details
 *     from both, demonstrating the OOP concepts.
 *
 */

// --------------------------------------------------
// 1) CompanyEmployee Class
// --------------------------------------------------
class CompanyEmployee {
    private int employeeId;
    private String firstName;
    private String lastName;
    private int age;

    // Task 6.2: Constructors
    public CompanyEmployee(int employeeId, String firstName, String lastName) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        // age is not set here and remains default (0)
    }

    public CompanyEmployee(int employeeId, String firstName, String lastName, int age) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    // Task 6.1: Getters and Setters for employee ID, first name, last name, age
    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Task 6.3: Print method
    public void print() {
        System.out.printf("Employee: %s %s, Age: %d%n", firstName, lastName, age);
    }
}
