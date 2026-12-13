public class Main {
public static void main(String[] args) {
    Student n1 = new Student("Dilya", "01", "BDA");
    n1.addCredits(67);
    n1.updateGPA(3.1);
    Student n2 = new Student("Vagiv", "02", "BDA");
    n2.addCredits(76);
    n2.updateGPA(3.5);
    Student n3 = new Student("Ernar", "03", "CS");
    n3.addCredits(89);
    n3.updateGPA(3.2);
    Student n4 = new Student("Alen", "04", "CS");
    n4.addCredits(47);
    n4.updateGPA(3.8);
    Student n5 = new Student("Artem", "05", "SE");
    n5.addCredits(57);
    n5.updateGPA(2.1);
    Student[] arr = {n1, n2, n3, n4, n5};
    for (int i = 0; i < arr.length; i++) {
        System.out.println(arr[i]);
    }
    System.out.print("\n\n");

    Course course = new Course("Java", "Ms. Jhonsina", arr.length);
    for (int i=0; i< arr.length; i++) {
        course.addStudent(arr[i], i);
    }
    System.out.println(course);
    System.out.println("course Average GPA: " + course.courseAverageGPA());
    System.out.println("highest Credit Student: "+ course.highestCreditStudent());
}
}