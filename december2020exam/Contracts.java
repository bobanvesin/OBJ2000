package december2020exam;


class Contracts extends Docs {
    private String partner;

    public Contracts(int archiveNumber, String title, String subtitle, String partner) {
        super(archiveNumber, title, subtitle);
        this.partner = partner;
    }

    public void printBasic() {
        System.out.println("Contract Basic: Title: " + getTitle() + ", Year: " + getYear());
    }

    public void printFull() {
        System.out.println("Contract Full: " + getTitle() + (getSubtitle() != null ? " - " + getSubtitle() : "") +
                ", Partner: " + partner + ", Year: " + getYear());
    }
}