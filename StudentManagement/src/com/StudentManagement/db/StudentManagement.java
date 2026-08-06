package com.StudentManagement.db;


import java.util.Scanner;

public class StudentManagement {

    public static void main(String[] args) throws Exception{

        Scanner sc = new Scanner(System.in);

        DatabaseSetup.setupDatabase();

        StudentDAO student = new StudentDAO();
        CourseDAO course = new CourseDAO();
        EnrollmentDAO enroll = new EnrollmentDAO();
        AttendanceDAO attendance = new AttendanceDAO();
        MarksDAO marks = new MarksDAO();

        int choice;

        do {

            System.out.println("\n====== Student Management System ======");
            System.out.println("1.Student Registration");
            System.out.println("2.Course Management");
            System.out.println("3.Course Enrollment");
            System.out.println("4.Attendance Management");
            System.out.println("5.Marks Entry");
            System.out.println("6.Result Generation");
            System.out.println("7.Exit");

            System.out.print("Enter Choice : ");
            choice = sc.nextInt();

            switch(choice) {

            case 1:
                student.menu();
                break;

            case 2:
                course.menu();
                break;

            case 3:
                enroll.menu();
                break;

            case 4:
                attendance.menu();
                break;

            case 5:
                marks.menu();
                break;

            case 6:
                marks.generateResult();
                break;

            case 7:
                System.out.println("Thank You");
                break;

            default:
                System.out.println("Invalid Choice");

            }

        }while(choice!=7);

        sc.close();

    }

}