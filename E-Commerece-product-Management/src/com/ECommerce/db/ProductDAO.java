package com.ECommerce.db;



import java.sql.*;
import java.util.Scanner;

public class ProductDAO {

    Connection con;
    Scanner sc = new Scanner(System.in);

    public ProductDAO() {

        try {

            con = DBConnection.getConnection();

            Statement st = con.createStatement();

            st.execute("USE ecommerce");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // Product Menu
    public void menu() {

        int choice;

        do {

            System.out.println("\n===== Product Catalog =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Back");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch(choice) {

            case 1:
                addProduct();
                break;

            case 2:
                viewProducts();
                break;

            case 3:
                updateProduct();
                break;

            case 4:
                deleteProduct();
                break;

            case 5:
                break;

            default:
                System.out.println("Invalid Choice");

            }

        } while(choice != 5);

    }

    // Add Product
    public void addProduct() {

        try {

            sc.nextLine();

            System.out.print("Enter Product Name : ");
            String name = sc.nextLine();

            System.out.print("Enter Price : ");
            double price = sc.nextDouble();

            System.out.print("Enter Stock : ");
            int stock = sc.nextInt();

            String sql = "INSERT INTO products(product_name,price,stock) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.setInt(3, stock);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Product Added Successfully.");
            else
                System.out.println("Failed.");

        } catch(Exception e) {

            e.printStackTrace();

        }

    }

    // View Products
    public void viewProducts() {

        try {

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM products");

            System.out.println("----------------------------------------------");
            System.out.println("ID\tNAME\t\tPRICE\tSTOCK");
            System.out.println("----------------------------------------------");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("product_id") + "\t"
                        + rs.getString("product_name") + "\t\t"
                        + rs.getDouble("price") + "\t"
                        + rs.getInt("stock"));

            }

        } catch(Exception e) {

            e.printStackTrace();

        }

    }

    // Update Product
    public void updateProduct() {

        try {

            System.out.print("Enter Product ID : ");
            int id = sc.nextInt();

            System.out.print("Enter New Stock : ");
            int stock = sc.nextInt();

            String sql = "UPDATE products SET stock=? WHERE product_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, stock);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Product Updated Successfully.");
            else
                System.out.println("Product Not Found.");

        } catch(Exception e) {

            e.printStackTrace();

        }

    }

    // Delete Product
    public void deleteProduct() {

        try {

            System.out.print("Enter Product ID : ");
            int id = sc.nextInt();

            String sql = "DELETE FROM products WHERE product_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
                System.out.println("Product Deleted Successfully.");
            else
                System.out.println("Product Not Found.");

        } catch(Exception e) {

            e.printStackTrace();

        }

    }

}