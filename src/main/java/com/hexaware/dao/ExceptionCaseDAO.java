
package com.hexaware.dao;

import com.hexaware.model.ExceptionCase;
import com.hexaware.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class ExceptionCaseDAO {

    // Create a new exception
    public void addException(ExceptionCase exceptionCase)
            throws SQLException {

        String sql = "INSERT INTO Exception_Case " +
                "(shipment_id, exception_type, description, exception_status) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, exceptionCase.getShipmentId());
            ps.setString(2, exceptionCase.getExceptionType());
            ps.setString(3, exceptionCase.getDescription());
            ps.setString(4, exceptionCase.getExceptionStatus());

            ps.executeUpdate();
        }
    }

    // Get exception by ID
    public ExceptionCase getExceptionById(int exceptionId)
            throws SQLException {

        String sql = "SELECT * FROM Exception_Case WHERE exception_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, exceptionId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapException(rs);
                }
            }
        }

        return null;
    }

    // Get all exceptions
    public List<ExceptionCase> getAllExceptions()
            throws SQLException {

        List<ExceptionCase> exceptions = new ArrayList<>();

        String sql = "SELECT * FROM Exception_Case";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                exceptions.add(mapException(rs));
            }
        }

        return exceptions;
    }

    // Resolve an exception
    public void resolveException(int exceptionId)
            throws SQLException {

        String sql = "UPDATE Exception_Case " +
                "SET exception_status = 'RESOLVED', " +
                "resolved_at = CURRENT_TIMESTAMP " +
                "WHERE exception_id = ? AND exception_status = 'OPEN'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, exceptionId);

            int rowsUpdated = ps.executeUpdate();

            if (rowsUpdated == 0) {
                throw new SQLException(
                        "Exception not found or already resolved!");
            }
        }
    }

    // Convert ResultSet into ExceptionCase object
    private ExceptionCase mapException(ResultSet rs)
            throws SQLException {

        Timestamp createdAt = rs.getTimestamp("created_at");
        Timestamp resolvedAt = rs.getTimestamp("resolved_at");

        return new ExceptionCase(
                rs.getInt("exception_id"),
                rs.getInt("shipment_id"),
                rs.getString("exception_type"),
                rs.getString("description"),
                rs.getString("exception_status"),
                createdAt.toLocalDateTime(),
                resolvedAt == null ? null : resolvedAt.toLocalDateTime()
        );
    }
}
