package december2020exam;


// Task 6: Document classification system
import java.time.Year;

class Docs {
    private int archiveNumber;
    private String title;
    private String subtitle;
    private int year;

    public Docs(int archiveNumber, String title) {
        this.archiveNumber = archiveNumber;
        this.title = title;
        this.year = Year.now().getValue();
    }

    public Docs(int archiveNumber, String title, String subtitle) {
        this(archiveNumber, title);
        this.subtitle = subtitle;
    }

    public void setArchiveNumber(int archiveNumber) { this.archiveNumber = archiveNumber; }
    public void setTitle(String title) { this.title = title; }
    public void setSubtitle(String subtitle) { this.subtitle = subtitle; }
    public void setYear(int year) { this.year = year; }

    public int getArchiveNumber() { return archiveNumber; }
    public String getTitle() { return title; }
    public String getSubtitle() { return subtitle; }
    public int getYear() { return year; }

    public void print() {
        System.out.println("Document: " + title + (subtitle != null ? " - " + subtitle : ""));
    }
}
