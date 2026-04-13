
//Ali Ahmad- RA2511056010093 - Done
//Naimesh Padhi- RA2511056010157 - Done
//Shashaank R- RA2511056010137
//Debarghya Chakraborty- RA2511056010124 

//c1
class Student {
    String name;
    int age;
    String course;

    public Student(String name, int age, String course) {
        this.name = name;
        this.age = age;
        this.course = course;
    }
}

class Enrollment {

    Student student;

    public Enrollment(String name, int age, String course) {
        student = new Student(name, age, course); 
    }
}
//c2
class ProfileViewer {

    Student student;

    public ProfileViewer(Student student) {
        this.student = student;
    }

    public void display() {
        System.out.println("Name : " + student.name);
        System.out.println("Age : " + student.age);
        System.out.println("Course : " + student.course);
    }
}
//c3
class ScoreTracker {

    Student student;

    public ScoreTracker(Student student) {
        this.student = student;
    }

    int getTotal(int[] scores) {
        int total = 0;
        for (int s : scores) {
            total += s;
        }
        return total;
    }
}
//c4
class GradeChecker {

    Student student;

    public GradeChecker(Student student) {
        this.student = student;
    }

    boolean hasPassed(int[] scores, int passMark) {
        for (int s : scores) {
            if (s < passMark) {
                return false;
            }
        }
        return true;
    }
}
//c5
class WelcomeDesk {

    Student student;

    public WelcomeDesk(Student student) {
        this.student = student;
    }

    void greetByCourse(String[] validCourses) {
        for (String c : validCourses) {
            if (c.equals(student.course)) {
                System.out.println("Welcome to the course : " + student.course);
                return;
            }
        }
        System.out.println("Course not approved");
    }
}
//c6
class SummaryReport {

    Student student;
    int total;
    boolean passed;

    public SummaryReport(Student student, int total, boolean passed) {
        this.student = student;
        this.total = total;
        this.passed = passed;
    }

    void printReport() {
        System.out.println("\n--- Final Report ---");
        System.out.println("Name : " + student.name);
        System.out.println("Total Marks : " + total);
        System.out.println("Status : " + (passed ? "Passed" : "Failed"));
    }
}
//Main class to run the application
public class Main {

    public static void main(String[] args) {

        int[] scores = {85, 90, 72};
        String[] validCourses = {"Java", "Python 3"};
        Enrollment e = new Enrollment("Alice", 20, "Java");

        ProfileViewer pv = new ProfileViewer(e.student);
        pv.display();
        ScoreTracker st = new ScoreTracker(e.student);
        int total = st.getTotal(scores);

        GradeChecker gc = new GradeChecker(e.student);
        boolean passed = gc.hasPassed(scores, 50);

        WelcomeDesk wd = new WelcomeDesk(e.student);
        wd.greetByCourse(validCourses);
        SummaryReport sr = new SummaryReport(e.student, total, passed);
        sr.printReport();
    }
}