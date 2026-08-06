package com.HospitalManagementSystem;



import java.sql.*;
import java.util.Scanner;

public class PrescriptionDAO {

    Connection con;
    Scanner sc = new Scanner(System.in);

    public PrescriptionDAO() {

        try {

            con = DBConnection.getConnection();

            Statement st = con.createStatement();

            st.execute("USE hospital_management");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Prescription Menu
    public void menu() {

        int choice;

        do {

            System.out.println("\n===== Prescription Details =====");
            System.out.println("1. Add Prescription");
            System.out.println("2. View Prescriptions");
            System.out.println("3. Update Prescription");
            System.out.println("4. Delete Prescription");
            System.out.println("5. Back");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch(choice) {

            case 1:
                addPrescription();
                break;

            case 2:
                viewPrescriptions();
                break;

            case 3:
                updatePrescription();
                break;

            case 4:
                deletePrescription();
                break;

            case 5:
                break;

            default:
                System.out.println("Invalid Choice");

            }

        } while(choice != 5);

    }

    // Add Prescription
    public void addPrescription() {

        try {

            System.out.print("Enter Appointment ID : ");
            int appointmentId = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Medicine : ");
            String medicine = sc.nextLine();

            System.out.print("Enter Dosage : ");
            String dosage = sc.nextLine();

            String sql = "INSERT INTO prescriptions(appointment_id,medicine,dosage) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, appointmentId);
            ps.setString(2, medicine);
            ps.setString(3, dosage);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Prescription Added Successfully.");
            else
                System.out.println("Failed.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // View Prescriptions (JOIN)
    public void viewPrescriptions() {

        try {

            String sql =
                    "SELECT pr.prescription_id, p.patient_name, d.doctor_name, "
                  + "pr.medicine, pr.dosage "
                  + "FROM prescriptions pr "
                  + "INNER JOIN appointments a "
                  + "ON pr.appointment_id=a.appointment_id "
                  + "INNER JOIN patients p "
                  + "ON a.patient_id=p.patient_id "
                  + "INNER JOIN doctors d "
                  + "ON a.doctor_id=d.doctor_id";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("--------------------------------------------------------------------------");
            System.out.println("ID\tPatient\t\tDoctor\t\tMedicine\tDosage");
            System.out.println("--------------------------------------------------------------------------");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("prescription_id") + "\t"
                        + rs.getString("patient_name") + "\t\t"
                        + rs.getString("doctor_name") + "\t\t"
                        + rs.getString("medicine") + "\t\t"
                        + rs.getString("dosage"));

            }

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // Update Prescription
    public void updatePrescription() {

        try {

            System.out.print("Enter Prescription ID : ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter New Dosage : ");
            String dosage = sc.nextLine();

            String sql = "UPDATE prescriptions SET dosage=? WHERE prescription_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, dosage);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Prescription Updated Successfully.");
            else
                System.out.println("Prescription Not Found.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // Delete Prescription
    public void deletePrescription() {

        try {

            System.out.print("Enter Prescription ID : ");
            int id = sc.nextInt();

            String sql = "DELETE FROM prescriptions WHERE prescription_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Prescription Deleted Successfully.");
            else
                System.out.println("Prescription Not Found.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

}