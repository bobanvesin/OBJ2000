package exam;

public class Test {
    public static void main(String[] args) {
        Professors professor = new Professors(1, "John", "Doe", 45, "CS101", true);
        Advisors advisor = new Advisors(2, "Jane", "Smith", "Engineering");

        professor.print(); // Prints all details for Professor
        advisor.printFullName(); // Prints only name for Advisor
        advisor.printFullInfo(); // Prints all details for Advisor
    }
}
