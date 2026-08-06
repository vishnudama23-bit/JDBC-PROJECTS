package com.ECommerce.db;



import java.util.Scanner;

public class ECommerceManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        DatabaseSetup.setupDatabase();

        ProductDAO product = new ProductDAO();

        CustomerDAO customer = new CustomerDAO();

        OrderDAO order = new OrderDAO();

        int choice;

        do {

            System.out.println("\n========== E-Commerce Product Management ==========");
            System.out.println("1. Product Catalog");
            System.out.println("2. Customer Management");
            System.out.println("3. Shopping Cart / Place Order");
            System.out.println("4. Order Tracking");
            System.out.println("5. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch (choice) {

            case 1:

                product.menu();

                break;

            case 2:

                customer.menu();

                break;

            case 3:

                order.placeOrder();

                break;

            case 4:

                order.viewOrders();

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