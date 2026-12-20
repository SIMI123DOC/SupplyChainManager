
package com.hexaware.dao;

import com.hexaware.model.Shipment;
import com.hexaware.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ShipmentDAO {

    // Add shipment using an existing connection
    public void addShipment(Connection connection, Shipment shipment)
            throws SQLException {

        String sql = "INSERT INTO Shipment " +
                "(carrier_id, origin_hub_id, destination_hub_id, " +
                "shipment_status, estimated_delivery) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setInt(1, shipment.getCarrierId());
            statement.setInt(2, shipment.getOriginHubId());
            statement.setInt(3, shipment.getDestinationHubId());
            statement.setString(4, shipment.getShipmentStatus());
            statement.setTimestamp(5,
                    Timestamp.valueOf(shipment.getEstimatedDelivery()));

            statement.executeUpdate();

            try (ResultSet rs = statement.getGeneratedKeys()) {
                if (rs.next()) {
                    shipment.setShipmentId(rs.getInt(1));
                }
            }
        }
    }

    // Add shipment using a new connection
    public void addShipment(Shipment shipment) throws SQLException {

        try (Connection connection = DBConnection.getConnection()) {
            addShipment(connection, shipment);
        }
    }

    // Get shipment by ID
    public Shipment getShipmentById(int shipmentId) throws SQLException {

        String sql = "SELECT * FROM Shipment WHERE shipment_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, shipmentId);

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return mapShipment(rs);
                }
            }
        }

        return null;
    }

    // Get all shipments
    public List<Shipment> getAllShipments() throws SQLException {

        List<Shipment> shipments = new ArrayList<>();

        String sql = "SELECT * FROM Shipment";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {

            while (rs.next()) {
                shipments.add(mapShipment(rs));
            }
        }

        return shipments;
    }

    // Update shipment status using an existing connection
    public void updateShipmentStatus(
            Connection connection, int shipmentId, String status)
            throws SQLException {

        String sql = "UPDATE Shipment SET shipment_status = ?, " +
                "actual_delivery = CASE WHEN ? = 'Delivered' " +
                "THEN CURRENT_TIMESTAMP ELSE actual_delivery END " +
                "WHERE shipment_id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, status);
            statement.setString(2, status);
            statement.setInt(3, shipmentId);

            int rowsUpdated = statement.executeUpdate();

            if (rowsUpdated == 0) {
                throw new SQLException("Shipment not found!");
            }
        }
    }

    // Update shipment status using a new connection
    public void updateShipmentStatus(int shipmentId, String status)
            throws SQLException {

        try (Connection connection = DBConnection.getConnection()) {
            updateShipmentStatus(connection, shipmentId, status);
        }
    }

    // Convert ResultSet into Shipment object
    private Shipment mapShipment(ResultSet rs) throws SQLException {

        Shipment shipment = new Shipment();

        shipment.setShipmentId(rs.getInt("shipment_id"));
        shipment.setCarrierId(rs.getInt("carrier_id"));
        shipment.setOriginHubId(rs.getInt("origin_hub_id"));
        shipment.setDestinationHubId(rs.getInt("destination_hub_id"));
        shipment.setShipmentStatus(rs.getString("shipment_status"));

        Timestamp createdAt = rs.getTimestamp("created_at");
        if (createdAt != null) {
            shipment.setCreatedAt(createdAt.toLocalDateTime());
        }

        Timestamp estimatedDelivery = rs.getTimestamp("estimated_delivery");
        if (estimatedDelivery != null) {
            shipment.setEstimatedDelivery(
                    estimatedDelivery.toLocalDateTime());
        }

        Timestamp actualDelivery = rs.getTimestamp("actual_delivery");
        if (actualDelivery != null) {
            shipment.setActualDelivery(actualDelivery.toLocalDateTime());
        }

        return shipment;
    }
}
