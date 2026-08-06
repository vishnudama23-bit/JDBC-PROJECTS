package com.StudentManagement.db;

import java.sql.*;
import java.util.Scanner;

public class CourseDAO {

    Connection con;
    Scanner sc = new Scanner(System.in);

    public CourseDAO() {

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

            System.out.println("\n===== Course Management =====");
            System.out.println("1. Add Course");
            System.out.println("2. View Courses");
            System.out.println("3. Update Course Fee");
            System.out.println("4. Delete Course");
            System.out.println("5. Back");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    addCourse();
                    break;

                case 2:
                    viewCourses();
                    break;

                case 3:
                    updateCourse();
                    break;

                case 4:
                    deleteCourse();
                    break;

                case 5:
                    break;

                default:
                    System.out.println("Invalid Choice");

            }

        }while(choice!=5);

    }

    // Add Course
    public void addCourse() {

        try {

            sc.nextLine();

            System.out.print("Enter Course Name : ");
            String name = sc.nextLine();

            System.out.print("Enter Duration : ");
            String duration = sc.nextLine();

            System.out.print("Enter Fee : ");
            double fee = sc.nextDouble();

            String sql = "INSERT INTO courses(course_name,duration,fee) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, duration);
            ps.setDouble(3, fee);

            int rows = ps.executeUpdate();

            if(rows>0)
                System.out.println("Course Added Successfully.");
            else
                System.out.println("Failed.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // View Courses
    public void viewCourses() {

        try {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM courses");

            System.out.println("---------------------------------------------");
            System.out.println("ID\tCOURSE\tDURATION\tFEE");
            System.out.println("---------------------------------------------");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("course_id") + "\t"
                        + rs.getString("course_name") + "\t"
                        + rs.getString("duration") + "\t"
                        + rs.getDouble("fee"));

            }

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // Update Course
    public void updateCourse() {

        try {

            System.out.print("Enter Course ID : ");
            int id = sc.nextInt();

            System.out.print("Enter New Fee : ");
            double fee = sc.nextDouble();

            String sql = "UPDATE courses SET fee=? WHERE course_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, fee);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if(rows>0)
                System.out.println("Course Updated Successfully.");
            else
                System.out.println("Course Not Found.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // Delete Course
    public void deleteCourse() {

        try {

            System.out.print("Enter Course ID : ");
            int id = sc.nextInt();

            String sql = "DELETE FROM courses WHERE course_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows>0)
                System.out.println("Course Deleted Successfully.");
            else
                System.out.println("Course Not Found.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

}