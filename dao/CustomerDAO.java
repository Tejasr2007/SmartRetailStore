
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Customer;
import util.DBConnection;

public class CustomerDAO {

    // 1. Add Customer
    public void addCustomer(Customer c) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO customers VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, c.getCustomerId());
            ps.setString(2, c.getCustomerName());
            ps.setString(3, c.getPhone());
            ps.setString(4, c.getEmail());
            ps.setString(5, c.getCity());

            ps.executeUpdate();

            System.out.println("Customer Registered Successfully!");

            con.close();

        } catch (SQLException e) {
            System.out.println("Customer Registration Failed!");
            e.printStackTrace();
        }
    }

    // 2. View All Customers
    public void viewCustomers() {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM customers";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("customer_id"));
                System.out.println("Name: " + rs.getString("customer_name"));
                System.out.println("Phone: " + rs.getString("phone"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("City: " + rs.getString("city"));

                System.out.println("--------------------");
            }

            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 3. Search Customer
    public void searchCustomer(int customerId) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM customers WHERE customer_id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, customerId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Customer Found!");
                System.out.println("Name: " + rs.getString("customer_name"));
                System.out.println("Phone: " + rs.getString("phone"));
                System.out.println("City: " + rs.getString("city"));

            } else {
                System.out.println("Customer Not Found!");
            }

            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
