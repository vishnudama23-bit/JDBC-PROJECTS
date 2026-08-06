package com.HospitalManagementSystem;



import java.util.Scanner;

public class HospitalManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        DatabaseSetup.setupDatabase();

        PatientDAO patient = new PatientDAO();
        DoctorDAO doctor = new DoctorDAO();
        AppointmentDAO appointment = new AppointmentDAO();
        PrescriptionDAO prescription = new PrescriptionDAO();

        int choice;

        do {

            System.out.println("\n========== Hospital Management System ==========");
            System.out.println("1. Patient Registration");
            System.out.println("2. Doctor Management");
            System.out.println("3. Appointment Booking");
            System.out.println("4. Prescription Details");
            System.out.println("5. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch (choice) {

            case 1:
                patient.menu();
                break;

            case 2:
                doctor.menu();
                break;

            case 3:
                appointment.menu();
                break;

            case 4:
                prescription.menu();
                break;

            case 5:
                System.out.println("Thank You");
                break;

            default:
                System.out.println("Invalid Choice");
            }

        } while (choice != 5);

        sc.close();
    }
}