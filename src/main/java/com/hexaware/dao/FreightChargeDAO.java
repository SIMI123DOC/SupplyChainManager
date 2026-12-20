
package com.hexaware.dao;
import java.sql.CallableStatement;
import com.hexaware.model.FreightCharge;
import com.hexaware.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class FreightChargeDAO {

    // Insert freight charge
    public void addFreightCharge(FreightCharge charge)
            throws SQLException {

        String sql = "INSERT INTO Freight_Charge " +
                "(shipment_id, total_weight, charge_amount) " +
                "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, charge.getShipmentId());
            ps.setDouble(2, charge.getTotalWeight());
            ps.setDouble(3, charge.getChargeAmount());

            ps.executeUpdate();
        }
    }

    // Find freight charge by shipment ID
    public FreightCharge getFreightChargeByShipmentId(int shipmentId)
            throws SQLException {

        String sql = "SELECT * FROM Freight_Charge WHERE shipment_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, shipmentId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new FreightCharge(
                            rs.getInt("charge_id"),
                            rs.getInt("shipment_id"),
                            rs.getDouble("total_weight"),
                            rs.getDouble("charge_amount"),
                            rs.getTimestamp("calculated_at").toLocalDateTime()
                    );
                }
            }
        }

        return null;
    }

    // Get all freight charges
    public List<FreightCharge> getAllFreightCharges()
            throws SQLException {

        List<FreightCharge> charges = new ArrayList<>();

        String sql = "SELECT * FROM Freight_Charge";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                FreightCharge charge = new FreightCharge(
                        rs.getInt("charge_id"),
                        rs.getInt("shipment_id"),
                        rs.getDouble("total_weight"),
                        rs.getDouble("charge_amount"),
                        rs.getTimestamp("calculated_at").toLocalDateTime()
                );

                charges.add(charge);
            }
        }

        return charges;
    }
    // Get all freight charges using stored procedure
    public List<FreightCharge> getAllFreightChargesUsingProcedure()
            throws SQLException {

        List<FreightCharge> charges = new ArrayList<>();

        String sql = "{CALL GetFreightCharges()}";

        try (Connection con = DBConnection.getConnection();
             CallableStatement cs = con.prepareCall(sql);
             ResultSet rs = cs.executeQuery()) {

            while (rs.next()) {

                FreightCharge charge = new FreightCharge(
                        rs.getInt("charge_id"),
                        rs.getInt("shipment_id"),
                        rs.getDouble("total_weight"),
                        rs.getDouble("charge_amount"),
                        rs.getTimestamp("calculated_at").toLocalDateTime()
                );

                charges.add(charge);
            }
        }

        return charges;
    }
}
