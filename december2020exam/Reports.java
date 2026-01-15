package december2020exam;


class Reports extends Docs {
    private int department;
    private boolean isConfidential;

    public Reports(int archiveNumber, String title, String subtitle, int department, boolean isConfidential) {
        super(archiveNumber, title, subtitle);
        this.department = department;
        this.isConfidential = isConfidential;
    }

    public int getDepartment() { return department; }
    public boolean isConfidential() { return isConfidential; }

    @Override
    public void print() {
        System.out.println("Report: " + getTitle() + (getSubtitle() != null ? " - " + getSubtitle() : "") +
                ", Department: " + department + ", Confidential: " + isConfidential + ", Year: " + getYear());
    }
}