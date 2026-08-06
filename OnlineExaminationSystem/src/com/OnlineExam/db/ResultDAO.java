package com.OnlineExam.db;

import java.sql.*;
import java.util.Scanner;

public class ResultDAO {

    Connection con;
    Scanner sc = new Scanner(System.in);

    public ResultDAO() {

        try {

            con = DBConnection.getConnection();

            Statement st = con.createStatement();

            st.execute("USE online_exam");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // ================= START EXAM ===================

    public void startExam() {

        try {

            System.out.print("Enter Student ID : ");
            int studentId = sc.nextInt();

            System.out.print("Enter Exam ID : ");
            int examId = sc.nextInt();

            String sql =
                    "SELECT question,correct_answer FROM questions WHERE exam_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, examId);

            ResultSet rs = ps.executeQuery();

            int marks = 0;
            int total = 0;

            sc.nextLine();

            while(rs.next()) {

                total++;

                System.out.println("\nQuestion " + total);

                System.out.println(rs.getString("question"));

                System.out.print("Your Answer : ");

                String answer = sc.nextLine();

                String correct = rs.getString("correct_answer");

                if(answer.equalsIgnoreCase(correct)) {

                    marks++;

                }

            }

            String result;

            if(marks >= total/2)
                result="PASS";
            else
                result="FAIL";

            PreparedStatement ps2 =
                    con.prepareStatement(
                    "INSERT INTO results(student_id,exam_id,marks,result) VALUES(?,?,?,?)");

            ps2.setInt(1, studentId);
            ps2.setInt(2, examId);
            ps2.setInt(3, marks);
            ps2.setString(4, result);

            ps2.executeUpdate();

            System.out.println("\nExam Completed Successfully.");

            System.out.println("Total Questions : " + total);

            System.out.println("Marks : " + marks);

            System.out.println("Result : " + result);

        }

        catch(Exception e) {

            e.printStackTrace();

        }

    }

    //================ VIEW RESULTS ==================

    public void menu() {

        int choice;

        do {

            System.out.println("\n===== RESULT MENU =====");

            System.out.println("1.View Results");

            System.out.println("2.Average Marks");

            System.out.println("3.Highest Marks");

            System.out.println("4.Total Students");

            System.out.println("5.Back");

            System.out.print("Enter Choice : ");

            choice=sc.nextInt();

            switch(choice) {

            case 1:

                viewResults();

                break;

            case 2:

                averageMarks();

                break;

            case 3:

                highestMarks();

                break;

            case 4:

                totalStudents();

                break;

            case 5:

                break;

            }

        }while(choice!=5);

    }

    // JOIN

    public void viewResults() {

        try {

            String sql=

            "SELECT s.student_name,e.exam_name,r.marks,r.result "

            +"FROM results r "

            +"INNER JOIN students s "

            +"ON r.student_id=s.student_id "

            +"INNER JOIN exams e "

            +"ON r.exam_id=e.exam_id";

            Statement st=con.createStatement();

            ResultSet rs=st.executeQuery(sql);

            System.out.println("------------------------------------------------------------");

            System.out.println("Student\tExam\tMarks\tResult");

            System.out.println("------------------------------------------------------------");

            while(rs.next()) {

                System.out.println(

                        rs.getString(1)+"\t"

                        +rs.getString(2)+"\t"

                        +rs.getInt(3)+"\t"

                        +rs.getString(4));

            }

        }

        catch(Exception e) {

            e.printStackTrace();

        }

    }

    // AVG()

    public void averageMarks() {

        try {

            Statement st=con.createStatement();

            ResultSet rs=st.executeQuery(

                    "SELECT AVG(marks) FROM results");

            if(rs.next()) {

                System.out.println("Average Marks : "+rs.getDouble(1));

            }

        }

        catch(Exception e) {

            e.printStackTrace();

        }

    }

    // MAX()

    public void highestMarks() {

        try {

            Statement st=con.createStatement();

            ResultSet rs=st.executeQuery(

                    "SELECT MAX(marks) FROM results");

            if(rs.next()) {

                System.out.println("Highest Marks : "+rs.getInt(1));

            }

        }

        catch(Exception e) {

            e.printStackTrace();

        }

    }

    // COUNT()

    public void totalStudents() {

        try {

            Statement st=con.createStatement();

            ResultSet rs=st.executeQuery(

                    "SELECT COUNT(*) FROM students");

            if(rs.next()) {

                System.out.println("Total Students : "+rs.getInt(1));

            }

        }

        catch(Exception e) {

            e.printStackTrace();

        }

    }

}