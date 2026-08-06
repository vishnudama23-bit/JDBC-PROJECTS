package com.OnlineExam.db;

import java.sql.*;
import java.util.Scanner;

public class ExamDAO {

    Connection con;
    Scanner sc = new Scanner(System.in);

    public ExamDAO() {

        try {

            con = DBConnection.getConnection();

            Statement st = con.createStatement();

            st.execute("USE online_exam");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // Exam Menu

    public void menu() {

        int choice;

        do {

            System.out.println("\n===== Exam Creation =====");
            System.out.println("1. Add Exam");
            System.out.println("2. View Exams");
            System.out.println("3. Update Exam");
            System.out.println("4. Delete Exam");
            System.out.println("5. Back");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch(choice) {

            case 1:
                addExam();
                break;

            case 2:
                viewExams();
                break;

            case 3:
                updateExam();
                break;

            case 4:
                deleteExam();
                break;

            case 5:
                break;

            default:
                System.out.println("Invalid Choice");

            }

        } while(choice != 5);

    }

    // Add Exam

    public void addExam() {

        try {

            sc.nextLine();

            System.out.print("Enter Exam Name : ");
            String examName = sc.nextLine();

            System.out.print("Enter Subject : ");
            String subject = sc.nextLine();

            String sql =
            "INSERT INTO exams(exam_name,subject) VALUES(?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, examName);
            ps.setString(2, subject);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Exam Added Successfully.");
            else
                System.out.println("Failed.");

        } catch(Exception e) {

            e.printStackTrace();

        }

    }

    // View Exams

    public void viewExams() {

        try {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM exams");

            System.out.println("--------------------------------------------");
            System.out.println("ID\tEXAM NAME\tSUBJECT");
            System.out.println("--------------------------------------------");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("exam_id") + "\t"
                        + rs.getString("exam_name") + "\t"
                        + rs.getString("subject"));

            }

        } catch(Exception e) {

            e.printStackTrace();

        }

    }

    // Update Exam

    public void updateExam() {

        try {

            System.out.print("Enter Exam ID : ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter New Subject : ");
            String subject = sc.nextLine();

            String sql =
            "UPDATE exams SET subject=? WHERE exam_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, subject);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Exam Updated Successfully.");
            else
                System.out.println("Exam Not Found.");

        } catch(Exception e) {

            e.printStackTrace();

        }

    }

    // Delete Exam

    public void deleteExam() {

        try {

            System.out.print("Enter Exam ID : ");
            int id = sc.nextInt();

            String sql =
            "DELETE FROM exams WHERE exam_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Exam Deleted Successfully.");
            else
                System.out.println("Exam Not Found.");

        } catch(Exception e) {

            e.printStackTrace();

        }

    }

}