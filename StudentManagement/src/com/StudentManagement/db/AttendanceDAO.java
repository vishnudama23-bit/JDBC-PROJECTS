package com.StudentManagement.db;



import java.sql.*;
import java.util.Scanner;

public class AttendanceDAO {

    Connection con;
    Scanner sc = new Scanner(System.in);

    public AttendanceDAO() {

        try {

            con = DBConnection.getConnection();

            Statement st = con.createStatement();

            st.execute("USE student_management");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Attendance Menu
    public void menu() {

        int choice;

        do {

            System.out.println("\n===== Attendance Management =====");
            System.out.println("1. Mark Attendance");
            System.out.println("2. View Attendance");
            System.out.println("3. Update Attendance");
            System.out.println("4. Delete Attendance");
            System.out.println("5. Back");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    addAttendance();
                    break;

                case 2:
                    viewAttendance();
                    break;

                case 3:
                    updateAttendance();
                    break;

                case 4:
                    deleteAttendance();
                    break;

                case 5:
                    break;

                default:
                    System.out.println("Invalid Choice");

            }

        } while(choice != 5);

    }

    // Add Attendance
    public void addAttendance() {

        try {

            System.out.print("Enter Student ID : ");
            int sid = sc.nextInt();

            System.out.print("Enter Course ID : ");
            int cid = sc.nextInt();

            System.out.print("Enter Date (YYYY-MM-DD) : ");
            String date = sc.next();

            System.out.print("Enter Status (Present/Absent) : ");
            String status = sc.next();

            String sql = "INSERT INTO attendance(student_id,course_id,attendance_date,status) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, sid);
            ps.setInt(2, cid);
            ps.setDate(3, Date.valueOf(date));
            ps.setString(4, status);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Attendance Added Successfully.");
            else
                System.out.println("Failed.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // View Attendance (JOIN)
    public void viewAttendance() {

        try {

            String sql =
                "SELECT a.attendance_id, s.student_name, c.course_name, "
              + "a.attendance_date, a.status "
              + "FROM attendance a "
              + "INNER JOIN students s ON a.student_id=s.student_id "
              + "INNER JOIN courses c ON a.course_id=c.course_id";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("--------------------------------------------------------------------------");
            System.out.println("ID\tStudent\t\tCourse\t\tDate\t\tStatus");
            System.out.println("--------------------------------------------------------------------------");

            while(rs.next()) {

                System.out.println(
                        rs.getInt(1)+"\t"
                        +rs.getString(2)+"\t\t"
                        +rs.getString(3)+"\t\t"
                        +rs.getDate(4)+"\t"
                        +rs.getString(5));

            }

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // Update Attendance
    public void updateAttendance() {

        try {

            System.out.print("Enter Attendance ID : ");
            int id = sc.nextInt();

            System.out.print("Enter New Status (Present/Absent) : ");
            String status = sc.next();

            String sql = "UPDATE attendance SET status=? WHERE attendance_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Attendance Updated Successfully.");
            else
                System.out.println("Attendance Not Found.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // Delete Attendance
    public void deleteAttendance() {

        try {

            System.out.print("Enter Attendance ID : ");
            int id = sc.nextInt();

            String sql = "DELETE FROM attendance WHERE attendance_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Attendance Deleted Successfully.");
            else
                System.out.println("Attendance Not Found.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

}