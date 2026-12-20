
package com.hexaware.service.impl;

import com.hexaware.dao.ShipmentDAO;
import com.hexaware.dao.OrderShipmentDAO;
import com.hexaware.dao.CarrierDAO;
import com.hexaware.dao.OrderDAO;

import com.hexaware.model.Shipment;
import com.hexaware.model.Carrier;
import com.hexaware.model.Order;
import com.hexaware.model.OrderShipment;

import com.hexaware.service.ShipmentService;
import com.hexaware.exception.RecordNotFoundException;
import com.hexaware.exception.FragileCarrierException;
import com.hexaware.util.DBConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class ShipmentServiceImpl implements ShipmentService {

    private final ShipmentDAO shipmentDAO = new ShipmentDAO();
    private final OrderShipmentDAO orderShipmentDAO = new OrderShipmentDAO();
    private final CarrierDAO carrierDAO = new CarrierDAO();
    private final OrderDAO orderDAO = new OrderDAO();

    @Override
    public void createShipment(Shipment shipment, List<Integer> orderIds)
            throws SQLException, RecordNotFoundException, FragileCarrierException {

        if (shipment == null) {
            throw new IllegalArgumentException("Shipment cannot be null!");
        }

        if (orderIds == null || orderIds.isEmpty()) {
            throw new IllegalArgumentException("At least one order is required!");
        }

        Carrier carrier = carrierDAO.getCarrierById(shipment.getCarrierId());

        if (carrier == null) {
            throw new RecordNotFoundException("Carrier not found!");
        }

        // Validate all orders before creating the shipment
        for (int orderId : orderIds) {

            Order order = orderDAO.getOrderById(orderId);

            if (order == null) {
                throw new RecordNotFoundException("Order not found: " + orderId);
            }

            // BR3: Fragile orders require certified carriers
            if (order.isFragile() && !carrier.isFragileCertified()) {
                throw new FragileCarrierException(
                        "Fragile orders require a fragile-certified carrier!");
            }
        }

        // Start transaction
        try (Connection connection = DBConnection.getConnection()) {

            connection.setAutoCommit(false);

            try {
                // Insert shipment
                shipmentDAO.addShipment(connection, shipment);

                // Link all orders to the generated shipment ID
                for (int orderId : orderIds) {

                    OrderShipment orderShipment =
                            new OrderShipment(orderId, shipment.getShipmentId());

                    orderShipmentDAO.addOrderShipment(
                            connection, orderShipment);
                }

                // Save all changes
                connection.commit();

                System.out.println("Shipment created successfully!");
                System.out.println("Shipment ID: " + shipment.getShipmentId());

            } catch (SQLException e) {

                connection.rollback();
                throw e;
            }
        }
    }

    @Override
    public Shipment getShipmentById(int shipmentId) throws SQLException {
        return shipmentDAO.getShipmentById(shipmentId);
    }



    @Override
    public List<Shipment> getAllShipments() throws SQLException {
        return shipmentDAO.getAllShipments();
    }
    @Override
    public List<Shipment> getAllShipmentsUsingProcedure() throws SQLException {
        return shipmentDAO.getAllShipments();
    }
}
