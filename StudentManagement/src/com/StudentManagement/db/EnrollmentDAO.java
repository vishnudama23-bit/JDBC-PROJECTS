package com.StudentManagement.db;
import java.sql.*;
import java.util.Scanner;

public class EnrollmentDAO {

    Connection con;
    Scanner sc = new Scanner(System.in);

    public EnrollmentDAO() {

        try {

            con = DBConnection.getConnection();

            Statement st = con.createStatement();

            st.execute("USE student_management");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Menu
    public void menu() {

        int choice;

        do {

            System.out.println("\n===== Course Enrollment =====");
            System.out.println("1. Enroll Student");
            System.out.println("2. View Enrollments");
            System.out.println("3. Delete Enrollment");
            System.out.println("4. Back");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    enrollStudent();
                    break;

                case 2:
                    viewEnrollments();
                    break;

                case 3:
                    deleteEnrollment();
                    break;

                case 4:
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while(choice != 4);
    }

    // Transaction Example
    public void enrollStudent() {

        try {

            System.out.print("Enter Student ID : ");
            int sid = sc.nextInt();

            System.out.print("Enter Course ID : ");
            int cid = sc.nextInt();

            System.out.print("Enter Enrollment Date (YYYY-MM-DD) : ");
            String date = sc.next();

            con.setAutoCommit(false);

            String sql = "INSERT INTO enrollments(student_id,course_id,enrollment_date) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, sid);
            ps.setInt(2, cid);
            ps.setDate(3, Date.valueOf(date));

            int rows = ps.executeUpdate();

            if(rows > 0) {

                con.commit();
                System.out.println("Student Enrolled Successfully.");

            } else {

                con.rollback();
                System.out.println("Enrollment Failed.");

            }

            con.setAutoCommit(true);

        } catch(Exception e) {

            try {
                con.rollback();
            } catch(Exception ex) {}

            e.printStackTrace();
        }

    }

    // INNER JOIN
    public void viewEnrollments() {

        try {

            String sql =
                    "SELECT e.enrollment_id, s.student_name, c.course_name, e.enrollment_date "
                  + "FROM enrollments e "
                  + "INNER JOIN students s ON e.student_id = s.student_id "
                  + "INNER JOIN courses c ON e.course_id = c.course_id";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("-------------------------------------------------------------");
            System.out.println("ID\tStudent\t\tCourse\t\tDate");
            System.out.println("-------------------------------------------------------------");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("enrollment_id") + "\t"
                        + rs.getString("student_name") + "\t\t"
                        + rs.getString("course_name") + "\t\t"
                        + rs.getDate("enrollment_date"));

            }

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // Delete Enrollment
    public void deleteEnrollment() {

        try {

            System.out.print("Enter Enrollment ID : ");
            int id = sc.nextInt();

            String sql = "DELETE FROM enrollments WHERE enrollment_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Enrollment Deleted Successfully.");
            else
                System.out.println("Enrollment Not Found.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

}