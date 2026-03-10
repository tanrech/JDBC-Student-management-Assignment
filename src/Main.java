import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException {
        Connection conn = DBConnection.getConnection();

        if (conn != null) {
            System.out.println("Database connected successfully");
        }
        Scanner sc = new Scanner(System.in);
        Student student = new Student();
        Course course = new Course();
        Marks marks = new Marks();
        while (true) {

            System.out.println("\n==== STUDENT MANAGEMENT SYSTEM ====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Delete Student");
            System.out.println("4. Add Course");
            System.out.println("5. View Courses");
            System.out.println("6. Add Mark");
            System.out.println("7. View Student Marks");
            System.out.println("8. Exit");

            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    student.addStudent();
                    break;

                case 2:
                    student.viewStudents();
                    break;

                case 3:
                    System.out.print("Student ID: ");
                    int id = sc.nextInt();
                    student.deleteStudent(id);
                    break;

                case 4:
                    course.addCourse();
                    break;

                case 5:
                    course.viewCourses();
                    break;

                case 6:
                    marks.addMark();
                    break;

                case 7:
                    System.out.print("Student ID: ");
                    int sid = sc.nextInt();
                    marks.viewStudentMarks(sid);
                    break;

                case 8:
                    System.out.println("Goodbye");
                    System.exit(0);
            }
        }

    }
}
