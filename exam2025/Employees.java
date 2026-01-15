package exam;

class Employees {
    private int employeeNumber;
    private String firstName;
    private String lastName;
    private int age;
    
    public Employees(int number, String firstName, String lastName) {
        this.employeeNumber = number;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public Employees(int number, String firstName, String lastName, int age) {
        this(number, firstName, lastName); // Calls the three-argument constructor
        this.age = age;
    }

    public void print() {
        System.out.println("Employee: " + firstName + " " + lastName + ", Age: " + age);
    }


    // Getters and Setters
    public int getEmployeeNumber() {
        return employeeNumber;
    }

    public void setEmployeeNumber(int employeeNumber) {
        this.employeeNumber = employeeNumber;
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
}

