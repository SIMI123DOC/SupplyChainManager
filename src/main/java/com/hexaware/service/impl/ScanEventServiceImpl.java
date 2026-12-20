
package com.hexaware.service.impl;

import com.hexaware.dao.ScanEventDAO;
import com.hexaware.dao.ShipmentDAO;
import com.hexaware.model.ScanEvent;
import com.hexaware.model.Shipment;
import com.hexaware.service.ScanEventService;

import com.hexaware.exception.RecordNotFoundException;
import com.hexaware.exception.InvalidScanSequenceException;
import com.hexaware.exception.DeliveredShipmentModificationException;

import com.hexaware.util.DBConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class ScanEventServiceImpl implements ScanEventService {

    private final ScanEventDAO scanEventDAO = new ScanEventDAO();
    private final ShipmentDAO shipmentDAO = new ShipmentDAO();

    @Override
    public void recordScan(ScanEvent scanEvent)
            throws SQLException,
            RecordNotFoundException,
            InvalidScanSequenceException,
            DeliveredShipmentModificationException {

        Shipment shipment =
                shipmentDAO.getShipmentById(scanEvent.getShipmentId());

        if (shipment == null) {
            throw new RecordNotFoundException("Shipment not found!");
        }

        String currentStatus = shipment.getShipmentStatus();
        String newStatus = scanEvent.getScanStatus();

        // BR4: Prevent modification after delivery
        if ("Delivered".equals(currentStatus)) {
            throw new DeliveredShipmentModificationException(
                    "Delivered shipment cannot be modified!");
        }

        // BR1: Validate scan sequence
        boolean validSequence =
                ("Created".equals(currentStatus)
                        && "InTransit".equals(newStatus))
                        || ("InTransit".equals(currentStatus)
                        && "OutForDelivery".equals(newStatus))
                        || ("OutForDelivery".equals(currentStatus)
                        && "Delivered".equals(newStatus));

        if (!validSequence) {
            throw new InvalidScanSequenceException(
                    "Invalid shipment status transition: "
                            + currentStatus + " to " + newStatus);
        }

        // Start transaction
        try (Connection connection = DBConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {
                // Insert scan event
                scanEventDAO.addScanEvent(connection, scanEvent);

                // Update shipment status
                shipmentDAO.updateShipmentStatus(
                        connection,
                        scanEvent.getShipmentId(),
                        newStatus);

                // Save both operations
                connection.commit();

                System.out.println("Scan recorded successfully!");
                System.out.println("Shipment status updated to: " + newStatus);

            } catch (SQLException e) {

                connection.rollback();
                throw e;
            }
        }
    }

    @Override
    public List<ScanEvent> getScanEventsByShipmentId(int shipmentId)
            throws SQLException {

        return scanEventDAO.getScanEventsByShipmentId(shipmentId);
    }
}
