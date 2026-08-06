package com.OnlineExam.db;

import java.sql.Connection;
import java.sql.Statement;

public class DatabaseSetup {

    public static void setupDatabase() {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            st.executeUpdate("CREATE DATABASE IF NOT EXISTS online_exam");

            st.execute("USE online_exam");

            // Students

            st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS students("
                    + "student_id INT PRIMARY KEY AUTO_INCREMENT,"
                    + "student_name VARCHAR(50),"
                    + "username VARCHAR(30),"
                    + "password VARCHAR(30))");

            // Exams

            st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS exams("
                    + "exam_id INT PRIMARY KEY AUTO_INCREMENT,"
                    + "exam_name VARCHAR(50),"
                    + "subject VARCHAR(50))");

            // Questions

            st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS questions("
                    + "question_id INT PRIMARY KEY AUTO_INCREMENT,"
                    + "exam_id INT,"
                    + "question VARCHAR(255),"
                    + "correct_answer VARCHAR(50),"
                    + "FOREIGN KEY(exam_id) REFERENCES exams(exam_id))");

            // Results

            st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS results("
                    + "result_id INT PRIMARY KEY AUTO_INCREMENT,"
                    + "student_id INT,"
                    + "exam_id INT,"
                    + "marks INT,"
                    + "result VARCHAR(10),"
                    + "FOREIGN KEY(student_id) REFERENCES students(student_id),"
                    + "FOREIGN KEY(exam_id) REFERENCES exams(exam_id))");

            System.out.println("Database Created Successfully");

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}