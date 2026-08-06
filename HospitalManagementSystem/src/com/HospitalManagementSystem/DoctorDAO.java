package com.HospitalManagementSystem;



import java.sql.*;
import java.util.Scanner;

public class DoctorDAO {

    Connection con;
    Scanner sc = new Scanner(System.in);

    public DoctorDAO() {

        try {

            con = DBConnection.getConnection();

            Statement st = con.createStatement();

            st.execute("USE hospital_management");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // Doctor Menu
    public void menu() {

        int choice;

        do {

            System.out.println("\n===== Doctor Management =====");
            System.out.println("1. Add Doctor");
            System.out.println("2. View Doctors");
            System.out.println("3. Update Doctor");
            System.out.println("4. Delete Doctor");
            System.out.println("5. Back");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch(choice) {

            case 1:
                addDoctor();
                break;

            case 2:
                viewDoctors();
                break;

            case 3:
                updateDoctor();
                break;

            case 4:
                deleteDoctor();
                break;

            case 5:
                break;

            default:
                System.out.println("Invalid Choice");

            }

        } while(choice != 5);

    }

    // Add Doctor
    public void addDoctor() {

        try {

            sc.nextLine();

            System.out.print("Enter Doctor Name : ");
            String name = sc.nextLine();

            System.out.print("Enter Specialization : ");
            String specialization = sc.nextLine();

            System.out.print("Enter Experience (Years) : ");
            int experience = sc.nextInt();

            String sql = "INSERT INTO doctors(doctor_name,specialization,experience) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, specialization);
            ps.setInt(3, experience);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Doctor Added Successfully.");
            else
                System.out.println("Failed.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // View Doctors
    public void viewDoctors() {

        try {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM doctors");

            System.out.println("-------------------------------------------------------------");
            System.out.println("ID\tNAME\t\tSPECIALIZATION\t\tEXPERIENCE");
            System.out.println("-------------------------------------------------------------");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("doctor_id") + "\t"
                        + rs.getString("doctor_name") + "\t\t"
                        + rs.getString("specialization") + "\t\t"
                        + rs.getInt("experience"));

            }

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // Update Doctor
    public void updateDoctor() {

        try {

            System.out.print("Enter Doctor ID : ");
            int id = sc.nextInt();

            System.out.print("Enter New Experience : ");
            int experience = sc.nextInt();

            String sql = "UPDATE doctors SET experience=? WHERE doctor_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, experience);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Doctor Updated Successfully.");
            else
                System.out.println("Doctor Not Found.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // Delete Doctor
    public void deleteDoctor() {

        try {

            System.out.print("Enter Doctor ID : ");
            int id = sc.nextInt();

            String sql = "DELETE FROM doctors WHERE doctor_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Doctor Deleted Successfully.");
            else
                System.out.println("Doctor Not Found.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

}