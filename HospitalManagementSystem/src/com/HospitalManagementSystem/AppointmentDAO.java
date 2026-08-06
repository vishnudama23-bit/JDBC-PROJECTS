package com.HospitalManagementSystem;



import java.sql.*;
import java.util.Scanner;

public class AppointmentDAO {

    Connection con;
    Scanner sc = new Scanner(System.in);

    public AppointmentDAO() {

        try {

            con = DBConnection.getConnection();

            Statement st = con.createStatement();

            st.execute("USE hospital_management");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // Appointment Menu
    public void menu() {

        int choice;

        do {

            System.out.println("\n===== Appointment Booking =====");
            System.out.println("1. Book Appointment");
            System.out.println("2. View Appointments");
            System.out.println("3. Delete Appointment");
            System.out.println("4. Back");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch(choice) {

            case 1:
                bookAppointment();
                break;

            case 2:
                viewAppointments();
                break;

            case 3:
                deleteAppointment();
                break;

            case 4:
                break;

            default:
                System.out.println("Invalid Choice");
            }

        } while(choice != 4);

    }

    // Book Appointment
    public void bookAppointment() {

        try {

            System.out.print("Enter Patient ID : ");
            int patientId = sc.nextInt();

            System.out.print("Enter Doctor ID : ");
            int doctorId = sc.nextInt();

            System.out.print("Enter Appointment Date (YYYY-MM-DD) : ");
            String date = sc.next();

            String sql = "INSERT INTO appointments(patient_id,doctor_id,appointment_date) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, patientId);
            ps.setInt(2, doctorId);
            ps.setDate(3, Date.valueOf(date));

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Appointment Booked Successfully.");
            else
                System.out.println("Booking Failed.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // View Appointments (INNER JOIN)
    public void viewAppointments() {

        try {

            String sql =
                    "SELECT a.appointment_id, p.patient_name, d.doctor_name, a.appointment_date "
                  + "FROM appointments a "
                  + "INNER JOIN patients p ON a.patient_id = p.patient_id "
                  + "INNER JOIN doctors d ON a.doctor_id = d.doctor_id";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("---------------------------------------------------------------------");
            System.out.println("ID\tPatient\t\tDoctor\t\tDate");
            System.out.println("---------------------------------------------------------------------");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("appointment_id") + "\t"
                        + rs.getString("patient_name") + "\t\t"
                        + rs.getString("doctor_name") + "\t\t"
                        + rs.getDate("appointment_date"));

            }

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // Delete Appointment
    public void deleteAppointment() {

        try {

            System.out.print("Enter Appointment ID : ");
            int id = sc.nextInt();

            String sql = "DELETE FROM appointments WHERE appointment_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Appointment Deleted Successfully.");
            else
                System.out.println("Appointment Not Found.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

}