
package com.hexaware.dao;

import com.hexaware.model.Carrier;
import com.hexaware.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CarrierDAO {

    // Insert carrier
    public void addCarrier(Carrier carrier) throws SQLException {

        String sql = "INSERT INTO Carrier " +
                "(carrier_name, contact_number, fragile_certified) " +
                "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, carrier.getCarrierName());
            ps.setString(2, carrier.getContactNumber());
            ps.setBoolean(3, carrier.isFragileCertified());

            ps.executeUpdate();
        }
    }

    // Find carrier by ID
    public Carrier getCarrierById(int carrierId) throws SQLException {

        String sql = "SELECT * FROM Carrier WHERE carrier_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, carrierId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new Carrier(
                            rs.getInt("carrier_id"),
                            rs.getString("carrier_name"),
                            rs.getString("contact_number"),
                            rs.getBoolean("fragile_certified")
                    );
                }
            }
        }

        return null;
    }

    // Get all carriers
    public List<Carrier> getAllCarriers() throws SQLException {

        List<Carrier> carriers = new ArrayList<>();

        String sql = "SELECT * FROM Carrier";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Carrier carrier = new Carrier(
                        rs.getInt("carrier_id"),
                        rs.getString("carrier_name"),
                        rs.getString("contact_number"),
                        rs.getBoolean("fragile_certified")
                );

                carriers.add(carrier);
            }
        }

        return carriers;
    }
}
