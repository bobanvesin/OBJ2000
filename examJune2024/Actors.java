package examJune2024;

class Actors extends CompanyEmployee {
    // Task 6.5: Additional Fields
    private String genre;
    private boolean availableForNewRoles;

    // Task 6.6: Constructor
    // We provide a constructor that calls the 4-argument superclass constructor
    // and also sets the additional fields.
    public Actors(int employeeId, String firstName, String lastName, int age,
                  String genre, boolean availableForNewRoles) {
        super(employeeId, firstName, lastName, age);
        this.genre = genre;
        this.availableForNewRoles = availableForNewRoles;
    }

    // Task 6.7: Methods getGenre and isAvailable
    public String getGenre() {
        return genre;
    }

    public boolean isAvailable() {
        return availableForNewRoles;
    }

    // Task 6.8: Override Print Method
    @Override
    public void print() {
        // Use super.print() if you want to include the existing output
        // from the CompanyEmployee class
        super.print();
        System.out.println("Genre: " + genre);
        System.out.println("Available for new roles: " + availableForNewRoles);
    }
}