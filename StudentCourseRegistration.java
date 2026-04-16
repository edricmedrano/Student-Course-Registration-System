import java.util.ArrayList;
import java.util.Scanner;

public class StudentCourseRegistration {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        ArrayList<Course> courses = new ArrayList<Course>();

        courses.add(new Course("Math", 2));
        courses.add(new Course("English", 3));
        courses.add(new Course("Science", 2));

        int choice = 0;

        while (choice != 4) {
            System.out.println();
            System.out.println("Student Course Registration System");
            System.out.println("1. Register for a course");
            System.out.println("2. Drop a course");
            System.out.println("3. View course details");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                System.out.print("Enter student name: ");
                String studentName = input.nextLine();

                System.out.print("Enter course name: ");
                String courseName = input.nextLine();

                boolean found = false;

                for (int i = 0; i < courses.size(); i++) {
                    if (courses.get(i).getCourseName().equalsIgnoreCase(courseName)) {
                        courses.get(i).registerStudent(studentName);
                        found = true;
                    }
                }

                if (found == false) {
                    System.out.println("Course not found");
                }
            } else if (choice == 2) {
                System.out.print("Enter student name: ");
                String studentName = input.nextLine();

                System.out.print("Enter course name: ");
                String courseName = input.nextLine();

                boolean found = false;

                for (int i = 0; i < courses.size(); i++) {
                    if (courses.get(i).getCourseName().equalsIgnoreCase(courseName)) {
                        courses.get(i).dropStudent(studentName);
                        found = true;
                    }
                }

                if (found == false) {
                    System.out.println("Course not found");
                }
            } else if (choice == 3) {
                for (int i = 0; i < courses.size(); i++) {
                    courses.get(i).displayCourseDetails();
                    System.out.println();
                }
            } else if (choice == 4) {
                System.out.println("Program ended");
            } else {
                System.out.println("Invalid choice");
            }
        }

        input.close();
    }
}
