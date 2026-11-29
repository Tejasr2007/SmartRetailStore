
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import interfaces.InventoryOperations;
import util.DBConnection;

public class InventoryDAO implements InventoryOperations {

    // Add stock
    @Override
    public void addStock(int productId, int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                String sql = "UPDATE products SET stock_quantity = " +
                             "stock_quantity + ? WHERE product_id = ?";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, quantity);
                ps.setInt(2, productId);

                int result = ps.executeUpdate();

                if (result > 0) {

                    String historySql =
                        "INSERT INTO stock_history " +
                        "(product_id, change_type, quantity) " +
                        "VALUES (?, ?, ?)";

                    PreparedStatement historyPs =
                        con.prepareStatement(historySql);

                    historyPs.setInt(1, productId);
                    historyPs.setString(2, "ADD");
                    historyPs.setInt(3, quantity);

                    historyPs.executeUpdate();

                    con.commit();

                    System.out.println("Stock Added Successfully!");

                } else {
                    con.rollback();
                    System.out.println("Product Not Found!");
                }

            } catch (SQLException e) {
                con.rollback();
                throw e;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Reduce stock
    @Override
    public void reduceStock(int productId, int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                String sql = "UPDATE products SET stock_quantity = " +
                             "stock_quantity - ? " +
                             "WHERE product_id = ? AND stock_quantity >= ?";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setInt(1, quantity);
                ps.setInt(2, productId);
                ps.setInt(3, quantity);

                int result = ps.executeUpdate();

                if (result > 0) {

                    String historySql =
                        "INSERT INTO stock_history " +
                        "(product_id, change_type, quantity) " +
                        "VALUES (?, ?, ?)";

                    PreparedStatement historyPs =
                        con.prepareStatement(historySql);

                    historyPs.setInt(1, productId);
                    historyPs.setString(2, "REDUCE");
                    historyPs.setInt(3, quantity);

                    historyPs.executeUpdate();

                    con.commit();

                    System.out.println("Stock Reduced Successfully!");

                } else {
                    con.rollback();
                    System.out.println(
                        "Product not found or insufficient stock!"
                    );
                }

            } catch (SQLException e) {
                con.rollback();
                throw e;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View low-stock products (10 or fewer)
    @Override
    public void viewLowStock() {

        String sql = "SELECT * FROM products WHERE stock_quantity <= 10";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("----- LOW STOCK PRODUCTS -----");

            while (rs.next()) {

                System.out.println(
                    rs.getInt("product_id") + " - " +
                    rs.getString("product_name") +
                    " | Stock: " +
                    rs.getInt("stock_quantity")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View stock history
    @Override
    public void viewStockHistory() {

        String sql =
            "SELECT sh.history_id, p.product_name, " +
            "sh.change_type, sh.quantity, sh.change_date " +
            "FROM stock_history sh " +
            "JOIN products p ON sh.product_id = p.product_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("----- STOCK HISTORY -----");

            while (rs.next()) {

                System.out.println(
                    "ID: " + rs.getInt("history_id") +
                    " | Product: " + rs.getString("product_name") +
                    " | Type: " + rs.getString("change_type") +
                    " | Quantity: " + rs.getInt("quantity") +
                    " | Date: " + rs.getDate("change_date")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
