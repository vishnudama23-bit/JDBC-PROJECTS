package com.StudentManagement.db;



import java.sql.*;
import java.util.Scanner;

public class MarksDAO {

    Connection con;
    Scanner sc = new Scanner(System.in);

    public MarksDAO() {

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

            System.out.println("\n===== Marks Management =====");
            System.out.println("1. Add Marks");
            System.out.println("2. View Marks");
            System.out.println("3. Update Marks");
            System.out.println("4. Delete Marks");
            System.out.println("5. Back");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    addMarks();
                    break;

                case 2:
                    viewMarks();
                    break;

                case 3:
                    updateMarks();
                    break;

                case 4:
                    deleteMarks();
                    break;

                case 5:
                    break;

                default:
                    System.out.println("Invalid Choice");

            }

        } while(choice != 5);
    }

    // Add Marks
    public void addMarks() {

        try {

            System.out.print("Enter Student ID : ");
            int sid = sc.nextInt();

            System.out.print("Enter Course ID : ");
            int cid = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Subject : ");
            String subject = sc.nextLine();

            System.out.print("Enter Marks : ");
            int marks = sc.nextInt();

            String sql = "INSERT INTO marks(student_id,course_id,subject,marks) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, sid);
            ps.setInt(2, cid);
            ps.setString(3, subject);
            ps.setInt(4, marks);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Marks Added Successfully.");
            else
                System.out.println("Failed.");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    // View Marks
    public void viewMarks() {

        try {

            String sql =
                    "SELECT m.mark_id, s.student_name, c.course_name, "
                  + "m.subject, m.marks "
                  + "FROM marks m "
                  + "INNER JOIN students s ON m.student_id=s.student_id "
                  + "INNER JOIN courses c ON m.course_id=c.course_id";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("---------------------------------------------------------------");
            System.out.println("ID\tStudent\t\tCourse\t\tSubject\tMarks");
            System.out.println("---------------------------------------------------------------");

            while(rs.next()) {

                System.out.println(
                        rs.getInt(1) + "\t"
                        + rs.getString(2) + "\t\t"
                        + rs.getString(3) + "\t\t"
                        + rs.getString(4) + "\t"
                        + rs.getInt(5));

            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    // Update Marks
    public void updateMarks() {

        try {

            System.out.print("Enter Mark ID : ");
            int id = sc.nextInt();

            System.out.print("Enter New Marks : ");
            int marks = sc.nextInt();

            String sql = "UPDATE marks SET marks=? WHERE mark_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, marks);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Marks Updated Successfully.");
            else
                System.out.println("Record Not Found.");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Marks
    public void deleteMarks() {

        try {

            System.out.print("Enter Mark ID : ");
            int id = sc.nextInt();

            String sql = "DELETE FROM marks WHERE mark_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Marks Deleted Successfully.");
            else
                System.out.println("Record Not Found.");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    // Result Generation
    public void generateResult() {

        try {

            String sql =
                "SELECT s.student_name, c.course_name, m.subject, m.marks "
              + "FROM marks m "
              + "INNER JOIN students s ON m.student_id=s.student_id "
              + "INNER JOIN courses c ON m.course_id=c.course_id";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("----------------------------------------------------------------------------");
            System.out.println("Student\t\tCourse\t\tSubject\tMarks\tResult\tGrade");
            System.out.println("----------------------------------------------------------------------------");

            while(rs.next()) {

                int mark = rs.getInt("marks");

                String result = (mark >= 50) ? "PASS" : "FAIL";

                String grade;

                if(mark >= 90)
                    grade = "A+";
                else if(mark >= 80)
                    grade = "A";
                else if(mark >= 70)
                    grade = "B";
                else if(mark >= 60)
                    grade = "C";
                else if(mark >= 50)
                    grade = "D";
                else
                    grade = "F";

                System.out.println(
                        rs.getString("student_name") + "\t\t"
                        + rs.getString("course_name") + "\t\t"
                        + rs.getString("subject") + "\t"
                        + mark + "\t"
                        + result + "\t"
                        + grade);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
