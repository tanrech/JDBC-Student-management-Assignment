
import java.sql.*;
import java.util.Scanner;

    public class Student {

        public void addStudent() {
            Scanner sc = new Scanner(System.in);

            try (Connection con = DBConnection.getConnection()) {

                System.out.print("First Name: ");
                String fname = sc.nextLine();

                System.out.print("Last Name: ");
                String lname = sc.nextLine();

                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("Date of Birth (yyyy-mm-dd): ");
                String dob = sc.nextLine();

                String sql = "INSERT INTO students(first_name,last_name,email,date_of_birth) VALUES(?,?,?,?)";

                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, fname);
                ps.setString(2, lname);
                ps.setString(3, email);
                ps.setDate(4, Date.valueOf(dob));

                ps.executeUpdate();

                System.out.println("Student added successfully");

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public void viewStudents() {

            try (Connection con = DBConnection.getConnection()) {

                String sql = "SELECT * FROM students";

                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql);

                while (rs.next()) {
                    System.out.println(
                            rs.getInt("id") + " "
                                    + rs.getString("first_name") + " "
                                    + rs.getString("last_name") + " "
                                    + rs.getString("email") + " "
                                    + rs.getDate("date_of_birth"));
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public void deleteStudent(int id) {

            try (Connection con = DBConnection.getConnection()) {

                String sql = "DELETE FROM students WHERE id=?";

                PreparedStatement ps = con.prepareStatement(sql);
                ps.setInt(1, id);

                ps.executeUpdate();

                System.out.println("Student deleted");

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

