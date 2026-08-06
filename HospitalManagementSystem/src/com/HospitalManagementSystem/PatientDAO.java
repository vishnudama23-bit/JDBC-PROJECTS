package com.HospitalManagementSystem;


import java.sql.*;
import java.util.Scanner;

public class PatientDAO {

    Connection con;
    Scanner sc = new Scanner(System.in);

    public PatientDAO() {

        try {

            con = DBConnection.getConnection();

            Statement st = con.createStatement();

            st.execute("USE hospital_management");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // Patient Menu
    public void menu() {

        int choice;

        do {

            System.out.println("\n===== Patient Registration =====");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Back");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch(choice) {

            case 1:
                addPatient();
                break;

            case 2:
                viewPatients();
                break;

            case 3:
                updatePatient();
                break;

            case 4:
                deletePatient();
                break;

            case 5:
                break;

            default:
                System.out.println("Invalid Choice");
            }

        } while(choice != 5);

    }

    // Add Patient
    public void addPatient() {

        try {

            sc.nextLine();

            System.out.print("Enter Patient Name : ");
            String name = sc.nextLine();

            System.out.print("Enter Age : ");
            int age = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Gender : ");
            String gender = sc.nextLine();

            System.out.print("Enter Phone : ");
            String phone = sc.nextLine();

            String sql = "INSERT INTO patients(patient_name,age,gender,phone) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.setString(4, phone);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Patient Added Successfully.");
            else
                System.out.println("Failed.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // View Patients
    public void viewPatients() {

        try {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM patients");

            System.out.println("----------------------------------------------------------");
            System.out.println("ID\tNAME\t\tAGE\tGENDER\tPHONE");
            System.out.println("----------------------------------------------------------");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("patient_id") + "\t"
                        + rs.getString("patient_name") + "\t\t"
                        + rs.getInt("age") + "\t"
                        + rs.getString("gender") + "\t"
                        + rs.getString("phone"));

            }

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // Update Patient
    public void updatePatient() {

        try {

            System.out.print("Enter Patient ID : ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter New Phone : ");
            String phone = sc.nextLine();

            String sql = "UPDATE patients SET phone=? WHERE patient_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, phone);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Patient Updated Successfully.");
            else
                System.out.println("Patient Not Found.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // Delete Patient
    public void deletePatient() {

        try {

            System.out.print("Enter Patient ID : ");
            int id = sc.nextInt();

            String sql = "DELETE FROM patients WHERE patient_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Patient Deleted Successfully.");
            else
                System.out.println("Patient Not Found.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

}