import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class Course {
    public void addCourse() {

        Scanner sc = new Scanner(System.in);

        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Course Name: ");
            String name = sc.nextLine();

            System.out.print("Description: ");
            String desc = sc.nextLine();

            String sql = "INSERT INTO courses(course_name,course_description) VALUES(?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, desc);

            ps.executeUpdate();

            System.out.println("Course added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewCourses() {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT * FROM courses";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " "
                                + rs.getString("course_name") + " "
                                + rs.getString("course_description"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
