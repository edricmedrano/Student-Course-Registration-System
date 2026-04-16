import java.util.ArrayList;

public class Course {
    String courseName;
    int maxSeats;
    ArrayList<String> registeredStudents;

    public Course(String courseName, int maxSeats) {
        this.courseName = courseName;
        this.maxSeats = maxSeats;
        registeredStudents = new ArrayList<String>();
    }

    public String getCourseName() {
        return courseName;
    }

    public void registerStudent(String studentName) {
        if (registeredStudents.size() < maxSeats) {
            registeredStudents.add(studentName);
            System.out.println(studentName + " was added to " + courseName);
        } else {
            System.out.println("No more seats left in " + courseName);
        }
    }

    public void dropStudent(String studentName) {
        if (registeredStudents.contains(studentName)) {
            registeredStudents.remove(studentName);
            System.out.println(studentName + " was dropped from " + courseName);
        } else {
            System.out.println(studentName + " is not in this course");
        }
    }

    public void displayCourseDetails() {
        System.out.println("Course: " + courseName);
        System.out.println("Max seats: " + maxSeats);
        System.out.println("Students registered: " + registeredStudents);
    }
}
