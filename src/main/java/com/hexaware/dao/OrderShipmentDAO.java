
package com.hexaware.dao;

import com.hexaware.model.OrderShipment;
import com.hexaware.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrderShipmentDAO {

    // Insert using an existing transaction connection
    public void addOrderShipment(
            Connection connection,
            OrderShipment orderShipment) throws SQLException {

        String sql = "INSERT INTO Order_Shipment (order_id, shipment_id) VALUES (?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, orderShipment.getOrderId());
            statement.setInt(2, orderShipment.getShipmentId());

            statement.executeUpdate();
        }
    }

    // Insert using a new connection
    public void addOrderShipment(OrderShipment orderShipment)
            throws SQLException {

        try (Connection connection = DBConnection.getConnection()) {
            addOrderShipment(connection, orderShipment);
        }
    }

    // Get orders linked to a shipment
    public List<OrderShipment> getOrdersByShipmentId(int shipmentId)
            throws SQLException {

        List<OrderShipment> orderShipments = new ArrayList<>();

        String sql = "SELECT * FROM Order_Shipment WHERE shipment_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, shipmentId);

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {

                    OrderShipment orderShipment = new OrderShipment(
                            resultSet.getInt("order_id"),
                            resultSet.getInt("shipment_id")
                    );

                    orderShipments.add(orderShipment);
                }
            }
        }

        return orderShipments;
    }
}
