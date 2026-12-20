
package com.hexaware.dao;

import com.hexaware.model.Hub;
import com.hexaware.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class HubDAO {

    // Insert hub
    public void addHub(Hub hub) throws SQLException {

        String sql = "INSERT INTO Hub (hub_name, location) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, hub.getHubName());
            ps.setString(2, hub.getLocation());

            ps.executeUpdate();
        }
    }

    // Find hub by ID
    public Hub getHubById(int hubId) throws SQLException {

        String sql = "SELECT * FROM Hub WHERE hub_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, hubId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new Hub(
                            rs.getInt("hub_id"),
                            rs.getString("hub_name"),
                            rs.getString("location")
                    );
                }
            }
        }

        return null;
    }

    // Get all hubs
    public List<Hub> getAllHubs() throws SQLException {

        List<Hub> hubs = new ArrayList<>();

        String sql = "SELECT * FROM Hub";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Hub hub = new Hub(
                        rs.getInt("hub_id"),
                        rs.getString("hub_name"),
                        rs.getString("location")
                );

                hubs.add(hub);
            }
        }

        return hubs;
    }
}
