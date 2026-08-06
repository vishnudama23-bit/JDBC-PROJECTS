package com.OnlineExam.db;

import java.sql.*;
import java.util.Scanner;

public class QuestionDAO {

    Connection con;
    Scanner sc = new Scanner(System.in);

    public QuestionDAO() {

        try {

            con = DBConnection.getConnection();

            Statement st = con.createStatement();

            st.execute("USE online_exam");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // Question Menu

    public void menu() {

        int choice;

        do {

            System.out.println("\n===== Question Management =====");
            System.out.println("1. Add Question");
            System.out.println("2. View Questions");
            System.out.println("3. Update Question");
            System.out.println("4. Delete Question");
            System.out.println("5. Back");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch(choice) {

            case 1:
                addQuestion();
                break;

            case 2:
                viewQuestions();
                break;

            case 3:
                updateQuestion();
                break;

            case 4:
                deleteQuestion();
                break;

            case 5:
                break;

            default:
                System.out.println("Invalid Choice");

            }

        } while(choice != 5);

    }

    // Add Question

    public void addQuestion() {

        try {

            System.out.print("Enter Exam ID : ");
            int examId = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Question : ");
            String question = sc.nextLine();

            System.out.print("Enter Correct Answer : ");
            String answer = sc.nextLine();

            String sql =
            "INSERT INTO questions(exam_id,question,correct_answer) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, examId);
            ps.setString(2, question);
            ps.setString(3, answer);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Question Added Successfully.");
            else
                System.out.println("Failed.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // View Questions

    public void viewQuestions() {

        try {

            String sql =
            "SELECT q.question_id,e.exam_name,q.question,q.correct_answer "
          + "FROM questions q "
          + "INNER JOIN exams e "
          + "ON q.exam_id=e.exam_id";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("--------------------------------------------------------------------------");
            System.out.println("ID\tExam\t\tQuestion\t\tCorrect Answer");
            System.out.println("--------------------------------------------------------------------------");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("question_id") + "\t"
                        + rs.getString("exam_name") + "\t\t"
                        + rs.getString("question") + "\t\t"
                        + rs.getString("correct_answer"));

            }

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // Update Question

    public void updateQuestion() {

        try {

            System.out.print("Enter Question ID : ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter New Correct Answer : ");
            String answer = sc.nextLine();

            String sql =
            "UPDATE questions SET correct_answer=? WHERE question_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, answer);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Question Updated Successfully.");
            else
                System.out.println("Question Not Found.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // Delete Question

    public void deleteQuestion() {

        try {

            System.out.print("Enter Question ID : ");
            int id = sc.nextInt();

            String sql =
            "DELETE FROM questions WHERE question_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Question Deleted Successfully.");
            else
                System.out.println("Question Not Found.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

}