package december2020exam;


class TestFBI {
    public static void main(String[] args) {
        Reports report = new Reports(101, "Crime Report", "Cyber Division", 5, true);
        Contracts contract = new Contracts(102, "Collaboration Agreement", "Digital Evidence", "TechCorp");

        report.print();
        contract.printBasic();
        contract.printFull();
    }
}