public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;
    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }
    public void addStudent(Student s, int index) {
        if (index >= 0 && index < students.length) {
            students[index] = s;
        } else {
            System.out.println("error");
        }
    }
    public double courseAverageGPA() {
        double avggpa = 0.0;
        int l = students.length;
        for (int i=0; i< students.length; i++) {
            if (students[i] == null) {
                l--;
                continue;
            }
            avggpa += students[i].getGpa();
        }
    avggpa/=l;
    return avggpa;
    }
    public Student highestCreditStudent() {
    Student best = null;
    int maxcredit = 0;
        for (int i=0; i < students.length; i++) {
            if (students[i] == null) continue;
            if (maxcredit < students[i].getCredits()) {
                maxcredit = students[i].getCredits();
                best = students[i];
            }
        }
    return best;
    }
    @Override
    public String toString() {
        String result = "Course: " + courseName + "\n" + "instructor: " + instructor + "\n" + "Students: " + "\n";
        for (int i=0; i < students.length; i++) {
            result += students[i] +"\n";
        }
    return result;
    }
}
