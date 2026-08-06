package com.ECommerce.db;



import java.sql.*;
import java.util.Scanner;

public class CustomerDAO {

    Connection con;
    Scanner sc = new Scanner(System.in);

    public CustomerDAO() {

        try {

            con = DBConnection.getConnection();

            Statement st = con.createStatement();

            st.execute("USE ecommerce");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // Customer Menu
    public void menu() {

        int choice;

        do {

            System.out.println("\n===== Customer Management =====");
            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Update Customer");
            System.out.println("4. Delete Customer");
            System.out.println("5. Back");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch(choice) {

            case 1:
                addCustomer();
                break;

            case 2:
                viewCustomers();
                break;

            case 3:
                updateCustomer();
                break;

            case 4:
                deleteCustomer();
                break;

            case 5:
                break;

            default:
                System.out.println("Invalid Choice");

            }

        } while(choice != 5);

    }

    // Add Customer
    public void addCustomer() {

        try {

            sc.nextLine();

            System.out.print("Enter Customer Name : ");
            String name = sc.nextLine();

            System.out.print("Enter Phone : ");
            String phone = sc.nextLine();

            System.out.print("Enter City : ");
            String city = sc.nextLine();

            String sql = "INSERT INTO customers(customer_name,phone,city) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, city);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Customer Added Successfully.");
            else
                System.out.println("Failed.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // View Customers
    public void viewCustomers() {

        try {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM customers");

            System.out.println("---------------------------------------------------");
            System.out.println("ID\tNAME\t\tPHONE\t\tCITY");
            System.out.println("---------------------------------------------------");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("customer_id") + "\t"
                        + rs.getString("customer_name") + "\t\t"
                        + rs.getString("phone") + "\t"
                        + rs.getString("city"));

            }

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // Update Customer
    public void updateCustomer() {

        try {

            System.out.print("Enter Customer ID : ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter New City : ");
            String city = sc.nextLine();

            String sql = "UPDATE customers SET city=? WHERE customer_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, city);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Customer Updated Successfully.");
            else
                System.out.println("Customer Not Found.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

    // Delete Customer
    public void deleteCustomer() {

        try {

            System.out.print("Enter Customer ID : ");
            int id = sc.nextInt();

            String sql = "DELETE FROM customers WHERE customer_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Customer Deleted Successfully.");
            else
                System.out.println("Customer Not Found.");

        } catch(Exception e) {
            e.printStackTrace();
        }

    }

}