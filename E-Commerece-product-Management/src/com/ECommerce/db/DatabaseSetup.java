package com.ECommerce.db;



import java.sql.Connection;
import java.sql.Statement;

public class DatabaseSetup {

    public static void setupDatabase() {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            st.executeUpdate("CREATE DATABASE IF NOT EXISTS ecommerce");

            st.execute("USE ecommerce");

            // Products Table

            st.executeUpdate("CREATE TABLE IF NOT EXISTS products("
                    + "product_id INT PRIMARY KEY AUTO_INCREMENT,"
                    + "product_name VARCHAR(50),"
                    + "price DOUBLE,"
                    + "stock INT)");

            // Customers Table

            st.executeUpdate("CREATE TABLE IF NOT EXISTS customers("
                    + "customer_id INT PRIMARY KEY AUTO_INCREMENT,"
                    + "customer_name VARCHAR(50),"
                    + "phone VARCHAR(15),"
                    + "city VARCHAR(30))");

            // Orders Table

            st.executeUpdate("CREATE TABLE IF NOT EXISTS orders("
                    + "order_id INT PRIMARY KEY AUTO_INCREMENT,"
                    + "customer_id INT,"
                    + "order_date DATE,"
                    + "total_amount DOUBLE,"
                    + "FOREIGN KEY(customer_id) REFERENCES customers(customer_id))");

            // Order Items Table

            st.executeUpdate("CREATE TABLE IF NOT EXISTS order_items("
                    + "item_id INT PRIMARY KEY AUTO_INCREMENT,"
                    + "order_id INT,"
                    + "product_id INT,"
                    + "quantity INT,"
                    + "price DOUBLE,"
                    + "FOREIGN KEY(order_id) REFERENCES orders(order_id),"
                    + "FOREIGN KEY(product_id) REFERENCES products(product_id))");

            System.out.println("Database and Tables Created Successfully.");

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}