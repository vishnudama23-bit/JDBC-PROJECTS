package com.StudentManagement.db;

import java.sql.*;
import java.util.Scanner;

public class StudentDAO {

    Connection con;
    Scanner sc = new Scanner(System.in);

    public StudentDAO() {

        try {

            con = DBConnection.getConnection();
            Statement st = con.createStatement();
            st.execute("USE student_management");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Student Menu
    public void menu() {

        int choice;

        do {

            System.out.println("\n===== Student Registration =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Back");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    updateStudent();
                    break;

                case 4:
                    deleteStudent();
                    break;

                case 5:
                    break;

                default:
                    System.out.println("Invalid Choice");

            }

        } while (choice != 5);
    }

    // Add Student
    public void addStudent() {

        try {

            sc.nextLine();

            System.out.print("Enter Student Name : ");
            String name = sc.nextLine();

            System.out.print("Enter Age : ");
            int age = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Phone : ");
            String phone = sc.nextLine();

            String sql = "INSERT INTO students(student_name,age,phone) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, phone);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Student Added Successfully.");
            else
                System.out.println("Failed.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View Students
    public void viewStudents() {

        try {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM students");

            System.out.println("--------------------------------------------");
            System.out.println("ID\tNAME\tAGE\tPHONE");
            System.out.println("--------------------------------------------");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("student_id") + "\t"
                        + rs.getString("student_name") + "\t"
                        + rs.getInt("age") + "\t"
                        + rs.getString("phone"));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update Student
    public void updateStudent() {

        try {

            System.out.print("Enter Student ID : ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter New Phone : ");
            String phone = sc.nextLine();

            String sql = "UPDATE students SET phone=? WHERE student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, phone);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Student Updated Successfully.");
            else
                System.out.println("Student Not Found.");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // Delete Student
    public void deleteStudent() {

        try {

            System.out.print("Enter Student ID : ");
            int id = sc.nextInt();

            String sql = "DELETE FROM students WHERE student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Student Deleted Successfully.");
            else
                System.out.println("Student Not Found.");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}