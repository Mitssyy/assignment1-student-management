public class Student {
    private String Name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String Name, String id, String major){
        this.Name = Name;
        this.id = id;
        this.major = major;
        this.gpa = 0.0;
        this.credits = 0;
    }
    public String getName() {return Name;}
    public void setName(String Name) {this.Name = Name; }
    public String getId() {return id; }
    public void setId(String id) {this.id = id; }
    public String getMajor() {return major;}
    public void setMajor(String major) {this.major = major;}
    public double getGpa() {return gpa;}
    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa<=4.0) this.gpa = gpa;
    }
    public int getCredits() {return credits;}
    public void setCredits(int credits) {if (credits>=0) this.credits = credits;}
    public void addCredits (int c)  { if (c>0) {this.credits+=c;}}
    public void updateGPA(double newGPA) {this.gpa = newGPA;}
    public boolean isHonors() {return this.gpa >= 3.5; }
    @Override
    public String toString() {
        return "Name: " + Name + "  " + "id: " + id + "  " + "major: " + major + "  " + "gpa: " + gpa + "  " + "credits: " + credits;
        }
}