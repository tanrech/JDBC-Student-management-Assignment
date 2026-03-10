import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Marks {
    public void addMark() {

        Scanner sc = new Scanner(System.in);

        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Student ID: ");
            int studentId = sc.nextInt();

            System.out.print("Course ID: ");
            int courseId = sc.nextInt();

            System.out.print("Marks: ");
            float marks = sc.nextFloat();

            String sql ="INSERT INTO Student (courseId,marks)VALUES(?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            ps.setFloat(3, marks);

            ps.executeUpdate();

            System.out.println("Mark added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewStudentMarks(int studentId) {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT * FROM marks WHERE student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        "Course: " + rs.getInt("course_id")
                                + " Marks: " + rs.getFloat("marks"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
