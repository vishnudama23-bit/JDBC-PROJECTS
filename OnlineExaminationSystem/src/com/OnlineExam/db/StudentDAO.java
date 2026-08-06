package com.OnlineExam.db;

import java.sql.*;
import java.util.Scanner;

public class StudentDAO {

    Connection con;
    Scanner sc = new Scanner(System.in);

    public StudentDAO() {

        try {

            con = DBConnection.getConnection();

            Statement st = con.createStatement();

            st.execute("USE online_exam");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Student Menu

    public void menu() {

        int choice;

        do {

            System.out.println("\n===== Student Login =====");
            System.out.println("1. Register Student");
            System.out.println("2. Student Login");
            System.out.println("3. View Students");
            System.out.println("4. Update Password");
            System.out.println("5. Delete Student");
            System.out.println("6. Back");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch(choice) {

            case 1:
                registerStudent();
                break;

            case 2:
                if(loginStudent()) {
                    System.out.println("Login Successful");
                } else {
                    System.out.println("Invalid Username or Password");
                }
                break;

            case 3:
                viewStudents();
                break;

            case 4:
                updateStudent();
                break;

            case 5:
                deleteStudent();
                break;

            case 6:
                break;

            default:
                System.out.println("Invalid Choice");

            }

        } while(choice != 6);

    }

    // Register Student

    public void registerStudent() {

        try {

            sc.nextLine();

            System.out.print("Enter Student Name : ");
            String name = sc.nextLine();

            System.out.print("Enter Username : ");
            String username = sc.nextLine();

            System.out.print("Enter Password : ");
            String password = sc.nextLine();

            String sql =
            "INSERT INTO students(student_name,username,password) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, username);
            ps.setString(3, password);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Student Registered Successfully.");
            else
                System.out.println("Registration Failed.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // Login Student

    public boolean loginStudent() {

        try {

            sc.nextLine();

            System.out.print("Enter Username : ");
            String username = sc.nextLine();

            System.out.print("Enter Password : ");
            String password = sc.nextLine();

            String sql =
            "SELECT * FROM students WHERE username=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                return true;

            }

        } catch(Exception e) {

            e.printStackTrace();

        }

        return false;

    }

    // View Students

    public void viewStudents() {

        try {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM students");

            System.out.println("----------------------------------------------");
            System.out.println("ID\tNAME\tUSERNAME");
            System.out.println("----------------------------------------------");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("student_id") + "\t"
                        + rs.getString("student_name") + "\t"
                        + rs.getString("username"));

            }

        } catch(Exception e) {

            e.printStackTrace();

        }

    }

    // Update Password

    public void updateStudent() {

        try {

            System.out.print("Enter Student ID : ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter New Password : ");
            String password = sc.nextLine();

            String sql =
            "UPDATE students SET password=? WHERE student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, password);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Password Updated Successfully.");
            else
                System.out.println("Student Not Found.");

        } catch(Exception e) {

            e.printStackTrace();

        }

    }

    // Delete Student

    public void deleteStudent() {

        try {

            System.out.print("Enter Student ID : ");
            int id = sc.nextInt();

            String sql =
            "DELETE FROM students WHERE student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Student Deleted Successfully.");
            else
                System.out.println("Student Not Found.");

        } catch(Exception e) {

            e.printStackTrace();

        }

    }

}