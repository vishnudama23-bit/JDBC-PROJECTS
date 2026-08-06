package com.StudentManagement.db;



import java.sql.Connection;
import java.sql.Statement;

public class DatabaseSetup {

    public static void setupDatabase() {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

           
            st.executeUpdate("CREATE DATABASE IF NOT EXISTS student_management");

            
            st.execute("USE student_management");

           
            st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS students("
                            + "student_id INT PRIMARY KEY AUTO_INCREMENT,"
                            + "student_name VARCHAR(50),"
                            + "age INT,"
                            + "phone VARCHAR(15)"
                            + ")");

            st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS courses("
                            + "course_id INT PRIMARY KEY AUTO_INCREMENT,"
                            + "course_name VARCHAR(50),"
                            + "duration VARCHAR(30),"
                            + "fee DOUBLE"
                            + ")");

           
            st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS enrollments("
                            + "enrollment_id INT PRIMARY KEY AUTO_INCREMENT,"
                            + "student_id INT,"
                            + "course_id INT,"
                            + "enrollment_date DATE,"
                            + "FOREIGN KEY(student_id) REFERENCES students(student_id),"
                            + "FOREIGN KEY(course_id) REFERENCES courses(course_id)"
                            + ")");

            
            st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS attendance("
                            + "attendance_id INT PRIMARY KEY AUTO_INCREMENT,"
                            + "student_id INT,"
                            + "course_id INT,"
                            + "attendance_date DATE,"
                            + "status VARCHAR(15),"
                            + "FOREIGN KEY(student_id) REFERENCES students(student_id),"
                            + "FOREIGN KEY(course_id) REFERENCES courses(course_id)"
                            + ")");

           
            st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS marks("
                            + "mark_id INT PRIMARY KEY AUTO_INCREMENT,"
                            + "student_id INT,"
                            + "course_id INT,"
                            + "subject VARCHAR(50),"
                            + "marks INT,"
                            + "FOREIGN KEY(student_id) REFERENCES students(student_id),"
                            + "FOREIGN KEY(course_id) REFERENCES courses(course_id)"
                            + ")");

            System.out.println("Database and Tables Created Successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}