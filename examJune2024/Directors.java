package examJune2024;

class Directors extends CompanyEmployee {
    // Task 6.9: Additional Field
    private String lastMovieDirected;

    // Constructor
    public Directors(int employeeId, String firstName, String lastName, int age,
                     String lastMovieDirected) {
        super(employeeId, firstName, lastName, age);
        this.lastMovieDirected = lastMovieDirected;
    }

    // Task 6.10: Polymorphic Print Methods
    //  - One method prints only first name and last name (override).
    //  - Another method prints all available info.

    @Override
    public void print() {
        // Prints only first name and last name
        System.out.printf("Director: %s %s%n", getFirstName(), getLastName());
    }

    // A second method to print full info, including the last movie directed
    public void printFullInfo() {
        System.out.printf("Director: %s %s, Age: %d, Last Movie Directed: %s%n",
                getFirstName(), getLastName(), getAge(), lastMovieDirected);
    }
}
