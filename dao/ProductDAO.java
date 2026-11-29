
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Product;
import util.DBConnection;

public class ProductDAO {

    // 1. Add Product
    public void addProduct(Product p) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO products VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, p.getProductId());
            ps.setString(2, p.getProductName());
            ps.setString(3, p.getCategory());
            ps.setDouble(4, p.getPrice());
            ps.setInt(5, p.getStockQuantity());
            ps.setString(6, p.getSupplier());

            ps.executeUpdate();

            System.out.println("Product Added Successfully!");

            con.close();

        } catch (SQLException e) {
            System.out.println("Error adding product!");
            e.printStackTrace();
        }
    }

    // 2. View All Products
    public void viewProducts() {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM products";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("product_id"));
                System.out.println("Name: " + rs.getString("product_name"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Price: " + rs.getDouble("price"));
                System.out.println("Stock: " + rs.getInt("stock_quantity"));
                System.out.println("--------------------");
            }

            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
