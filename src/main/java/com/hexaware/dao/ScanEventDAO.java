
package com.hexaware.dao;

import com.hexaware.model.ScanEvent;
import com.hexaware.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class ScanEventDAO {

    // Record scan using an existing transaction connection
    public void addScanEvent(Connection con, ScanEvent scanEvent)
            throws SQLException {

        String sql = "INSERT INTO Scan_Event " +
                "(shipment_id, hub_id, scan_status, remarks) " +
                "VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, scanEvent.getShipmentId());
            ps.setInt(2, scanEvent.getHubId());
            ps.setString(3, scanEvent.getScanStatus());
            ps.setString(4, scanEvent.getRemarks());

            ps.executeUpdate();
        }
    }

    // Record a new scan using a separate connection
    public void addScanEvent(ScanEvent scanEvent) throws SQLException {

        try (Connection con = DBConnection.getConnection()) {
            addScanEvent(con, scanEvent);
        }
    }

    // Get all scan events for a shipment
    public List<ScanEvent> getScanEventsByShipmentId(int shipmentId)
            throws SQLException {

        List<ScanEvent> scanEvents = new ArrayList<>();

        String sql = "SELECT * FROM Scan_Event " +
                "WHERE shipment_id = ? ORDER BY scan_time";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, shipmentId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Timestamp scanTime = rs.getTimestamp("scan_time");

                    ScanEvent scanEvent = new ScanEvent(
                            rs.getInt("scan_id"),
                            rs.getInt("shipment_id"),
                            rs.getInt("hub_id"),
                            rs.getString("scan_status"),
                            scanTime.toLocalDateTime(),
                            rs.getString("remarks")
                    );

                    scanEvents.add(scanEvent);
                }
            }
        }

        return scanEvents;
    }
}
