package exam;


public class Advisors extends Employees {
    private String department;

    // Constructor
    public Advisors(int number, String firstName, String lastName, String department) {
        super(number, firstName, lastName); // Superclass constructor
        this.department = department;
    }

    public void printFullName() {
        System.out.println("Advisor: " + getFirstName() + " " + getLastName());
    }

    public void printFullInfo() {
        super.print();
        System.out.println("Department: " + department);
    }
}