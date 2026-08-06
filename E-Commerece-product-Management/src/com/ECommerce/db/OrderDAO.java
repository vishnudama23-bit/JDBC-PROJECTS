package com.ECommerce.db;


import java.sql.*;
import java.util.Scanner;

public class OrderDAO {

    Connection con;
    Scanner sc = new Scanner(System.in);

    public OrderDAO() {

        try {

            con = DBConnection.getConnection();

            Statement st = con.createStatement();

            st.execute("USE ecommerce");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // Place Order (Transaction + Batch Insert)
    public void placeOrder() {

        try {

            System.out.print("Enter Customer ID : ");
            int customerId = sc.nextInt();

            System.out.print("Enter Number of Products : ");
            int count = sc.nextInt();

            con.setAutoCommit(false);

            String orderSql = "INSERT INTO orders(customer_id,order_date,total_amount) VALUES(?,?,?)";

            PreparedStatement orderPs = con.prepareStatement(orderSql, Statement.RETURN_GENERATED_KEYS);

            orderPs.setInt(1, customerId);
            orderPs.setDate(2, new java.sql.Date(System.currentTimeMillis()));
            orderPs.setDouble(3, 0);

            orderPs.executeUpdate();

            ResultSet rs = orderPs.getGeneratedKeys();

            int orderId = 0;

            if(rs.next()) {

                orderId = rs.getInt(1);

            }

            String itemSql = "INSERT INTO order_items(order_id,product_id,quantity,price) VALUES(?,?,?,?)";

            PreparedStatement itemPs = con.prepareStatement(itemSql);

            double total = 0;

            for(int i=1;i<=count;i++) {

                System.out.println("\nProduct " + i);

                System.out.print("Product ID : ");
                int productId = sc.nextInt();

                System.out.print("Quantity : ");
                int qty = sc.nextInt();

                System.out.print("Price : ");
                double price = sc.nextDouble();

                itemPs.setInt(1, orderId);
                itemPs.setInt(2, productId);
                itemPs.setInt(3, qty);
                itemPs.setDouble(4, price);

                itemPs.addBatch();

                total += qty * price;

            }

            itemPs.executeBatch();

            PreparedStatement updateOrder = con.prepareStatement(
                    "UPDATE orders SET total_amount=? WHERE order_id=?");

            updateOrder.setDouble(1, total);
            updateOrder.setInt(2, orderId);

            updateOrder.executeUpdate();

            con.commit();

            System.out.println("Order Placed Successfully.");

            con.setAutoCommit(true);

        } catch(Exception e) {

            try {

                con.rollback();

            } catch(Exception ex) {}

            e.printStackTrace();
        }

    }

    // Order Tracking (JOIN)
    public void viewOrders() {

        try {

            String sql =
            "SELECT o.order_id,c.customer_name,p.product_name,"
            + "oi.quantity,oi.price,o.total_amount,o.order_date "
            + "FROM orders o "
            + "INNER JOIN customers c "
            + "ON o.customer_id=c.customer_id "
            + "INNER JOIN order_items oi "
            + "ON o.order_id=oi.order_id "
            + "INNER JOIN products p "
            + "ON oi.product_id=p.product_id";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("----------------------------------------------------------------------------");
            System.out.println("Order\tCustomer\tProduct\tQty\tPrice\tTotal\tDate");
            System.out.println("----------------------------------------------------------------------------");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("order_id") + "\t"
                        + rs.getString("customer_name") + "\t\t"
                        + rs.getString("product_name") + "\t"
                        + rs.getInt("quantity") + "\t"
                        + rs.getDouble("price") + "\t"
                        + rs.getDouble("total_amount") + "\t"
                        + rs.getDate("order_date"));

            }

        } catch(Exception e) {

            e.printStackTrace();

        }

    }

}