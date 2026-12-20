
package com.hexaware.dao;

import com.hexaware.model.Order;
import com.hexaware.util.DBConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrderDAO {

    // Insert order
    public void addOrder(Order order) throws SQLException {

        String sql = "INSERT INTO Orders " +
                "(customer_id, order_date, weight, fragile) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, order.getCustomerId());
            ps.setDate(2, Date.valueOf(order.getOrderDate()));
            ps.setDouble(3, order.getWeight());
            ps.setBoolean(4, order.isFragile());

            ps.executeUpdate();
        }
    }

    // Find order by ID
    public Order getOrderById(int orderId) throws SQLException {

        String sql = "SELECT * FROM Orders WHERE order_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new Order(
                            rs.getInt("order_id"),
                            rs.getInt("customer_id"),
                            rs.getDate("order_date").toLocalDate(),
                            rs.getDouble("weight"),
                            rs.getBoolean("fragile")
                    );
                }
            }
        }

        return null;
    }

    // Get all orders
    public List<Order> getAllOrders() throws SQLException {

        List<Order> orders = new ArrayList<>();

        String sql = "SELECT * FROM Orders";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Order order = new Order(
                        rs.getInt("order_id"),
                        rs.getInt("customer_id"),
                        rs.getDate("order_date").toLocalDate(),
                        rs.getDouble("weight"),
                        rs.getBoolean("fragile")
                );

                orders.add(order);
            }
        }

        return orders;
    }
}
