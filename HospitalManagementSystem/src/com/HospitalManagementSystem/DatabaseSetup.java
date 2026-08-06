package com.HospitalManagementSystem;



import java.sql.Connection;
import java.sql.Statement;

public class DatabaseSetup {

    public static void setupDatabase() {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            st.executeUpdate("CREATE DATABASE IF NOT EXISTS hospital_management");

            st.execute("USE hospital_management");

            // Patients Table
            st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS patients("
                    + "patient_id INT PRIMARY KEY AUTO_INCREMENT,"
                    + "patient_name VARCHAR(50),"
                    + "age INT,"
                    + "gender VARCHAR(10),"
                    + "phone VARCHAR(15))");

            // Doctors Table
            st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS doctors("
                    + "doctor_id INT PRIMARY KEY AUTO_INCREMENT,"
                    + "doctor_name VARCHAR(50),"
                    + "specialization VARCHAR(50),"
                    + "experience INT)");

            // Appointments Table
            st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS appointments("
                    + "appointment_id INT PRIMARY KEY AUTO_INCREMENT,"
                    + "patient_id INT,"
                    + "doctor_id INT,"
                    + "appointment_date DATE,"
                    + "FOREIGN KEY(patient_id) REFERENCES patients(patient_id),"
                    + "FOREIGN KEY(doctor_id) REFERENCES doctors(doctor_id))");

            // Prescriptions Table
            st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS prescriptions("
                    + "prescription_id INT PRIMARY KEY AUTO_INCREMENT,"
                    + "appointment_id INT,"
                    + "medicine VARCHAR(100),"
                    + "dosage VARCHAR(50),"
                    + "FOREIGN KEY(appointment_id) REFERENCES appointments(appointment_id))");

            System.out.println("Database and Tables Created Successfully.");

        } catch (Exception e) {

            e.printStackTrace();
        }

    }

}