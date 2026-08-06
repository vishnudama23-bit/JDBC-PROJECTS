package com.OnlineExam.db;

import java.util.Scanner;

public class OnlineExam {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        DatabaseSetup.setupDatabase();

        StudentDAO student = new StudentDAO();
        ExamDAO exam = new ExamDAO();
        QuestionDAO question = new QuestionDAO();
        ResultDAO result = new ResultDAO();

        int choice;

        do {

            System.out.println("\n========= ONLINE EXAMINATION SYSTEM =========");
            System.out.println("1. Student Login");
            System.out.println("2. Exam Creation");
            System.out.println("3. Question Management");
            System.out.println("4. Start Exam");
            System.out.println("5. View Results");
            System.out.println("6. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch(choice) {

            case 1:
                student.menu();
                break;

            case 2:
                exam.menu();
                break;

            case 3:
                question.menu();
                break;

            case 4:
                result.startExam();
                break;

            case 5:
                result.menu();
                break;

            case 6:
                System.out.println("Thank You");
                break;

            default:
                System.out.println("Invalid Choice");

            }

        } while(choice != 6);

        sc.close();

    }

}